package me.formercanuck.engine;

import me.formercanuck.engine.render.Color;
import me.formercanuck.engine.utils.Log;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.opengl.GL11;

public class EngineManager {

    public static final long NANO_SECOND = 1000000000L;
    public static final float FRAME_RATE = 60;

    private static int fps;
    private static float frameTime = 1.0f / FRAME_RATE;

    private boolean isRunning;

    private WindowManager window;
    private GLFWErrorCallback errorCallback;

    private ILogic gameLogic;

    public EngineManager(WindowManager window, ILogic gameLogic) {
        this.window = window;
        this.gameLogic = gameLogic;
    }

    private void init() throws Exception {
        errorCallback = GLFWErrorCallback.create((error, description) -> {
            Log.ENGINE.error("GLFW Error [{}]: {}", error, GLFWErrorCallback.getDescription(description));
        });

        errorCallback.set();

        window.init();
        window.setClearColor(Color.BLACK);
    }

    public void start() throws Exception {
        init();
        gameLogic.init();
        if (isRunning) return;
        run();
    }

    public void run() {
        isRunning = true;

        int frames = 0;
        long frameCounter = 0;
        long lastTime = System.nanoTime();
        double unprocessedTime = 0;

        while (isRunning) {
            long startTime = System.nanoTime();
            long passedTime = startTime - lastTime;
            lastTime = startTime;

            unprocessedTime += passedTime / (double) NANO_SECOND;
            frameCounter += passedTime;

            input();
            window.pollEvents();

            if (window.windowShouldClose()) stop();

            // 🔹 Fixed update loop
            while (unprocessedTime >= frameTime) {
                update();
                unprocessedTime -= frameTime;
            }

            // 🔹 ALWAYS render
            render();
            frames++;

            // 🔹 FPS counter
            if (frameCounter >= NANO_SECOND) {
                setFps(frames);
                window.setTitle("FPS: " + getFps());
                frames = 0;
                frameCounter = 0;
            }
        }

        cleanup();
    }

    private void stop() {
        if (!isRunning) return;
        isRunning = false;
    }

    private void input() {
        gameLogic.input();
    }

    private void render() {
        if (window.isResize()) {
            GL11.glViewport(0, 0, window.getWidth(), window.getHeight());
            window.updateProjectionMatrix();
            window.setResize(false);
        }
        gameLogic.render();
        window.update();
    }

    private void update() {
        gameLogic.update();
    }

    private void cleanup() {
        window.cleanup();
        gameLogic.cleanup();
        errorCallback.free();
        GLFW.glfwTerminate();
    }

    public static int getFps() {
        return fps;
    }

    public static void setFps(int fps) {
        EngineManager.fps = fps;
    }
}
