package me.formercanuck.collapsedfactory;

import me.formercanuck.collapsedfactory.world.World;
import me.formercanuck.collapsedfactory.world.position.Direction;
import me.formercanuck.engine.ILogic;
import me.formercanuck.engine.ObjectLoader;
import me.formercanuck.engine.WindowManager;
import me.formercanuck.engine.render.Camera;
import me.formercanuck.engine.render.Color;
import me.formercanuck.engine.render.RenderManager;
import me.formercanuck.engine.utils.Log;
import me.formercanuck.engine.utils.TextureAtlas;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;

public class CollapsedFactory implements ILogic {

    private Direction direction = Direction.UP;
    private Vector4f color = Color.GREEN.get();

    private final RenderManager renderer;
    private final ObjectLoader loader;
    private final WindowManager window;

    private Camera camera;
    private Vector3f camInc = new Vector3f();
    public static final float CAMERA_MOVE_SPEED = 0.05f;
    private World world;

    public CollapsedFactory(WindowManager window) {
        this.renderer = new RenderManager(window);
        this.window = window;

        this.loader = new ObjectLoader();

        camera = new Camera();
        world = new World();
    }

    @Override
    public void init() throws Exception {
        renderer.init();
    }

    @Override
    public void input() {
        camInc.set(0, 0, 0);
        if (window.isKeyPressed(GLFW.GLFW_KEY_W))
            camInc.z = -1;
        if (window.isKeyPressed(GLFW.GLFW_KEY_S))
            camInc.z = 1;
        if (window.isKeyPressed(GLFW.GLFW_KEY_A))
            camInc.x = -1;
        if (window.isKeyPressed(GLFW.GLFW_KEY_D))
            camInc.x = 1;
        if (window.isKeyPressed(GLFW.GLFW_KEY_SPACE))
            camInc.y = 1;
        if (window.isKeyPressed(GLFW.GLFW_KEY_LEFT_SHIFT))
            camInc.y = -1;
    }

    @Override
    public void update() {
        camera.translate(camInc.x * CAMERA_MOVE_SPEED, camInc.y * CAMERA_MOVE_SPEED, camInc.z * CAMERA_MOVE_SPEED);
        Log.INPUT.info("Camera Pos: (X: {}, Y: {}, Z: {})", camera.getPosition().x, camera.getPosition().y, camera.getPosition().z);
    }

    @Override
    public void render() {
        window.setClearColor(color);
//        renderer.render();
        world.render(renderer, new TextureAtlas(16), loader, camera);
    }

    @Override
    public void cleanup() {
        renderer.cleanup();
        loader.cleanup();
    }
}
