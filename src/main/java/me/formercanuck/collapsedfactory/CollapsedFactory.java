package me.formercanuck.collapsedfactory;

import me.formercanuck.collapsedfactory.world.position.Direction;
import me.formercanuck.engine.ILogic;
import me.formercanuck.engine.ObjectLoader;
import me.formercanuck.engine.WindowManager;
import me.formercanuck.engine.ecs.Entity;
import me.formercanuck.engine.ecs.Model;
import me.formercanuck.engine.ecs.components.TextureComponent;
import me.formercanuck.engine.render.Color;
import me.formercanuck.engine.render.RenderManager;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

public class CollapsedFactory implements ILogic {

    private Direction direction = Direction.UP;
    private Vector4f color = Color.GREEN.get();

    private final RenderManager renderer;
    private final ObjectLoader loader;
    private final WindowManager window;

    private List<Entity> entities = new ArrayList<>();

    private Entity entity;
    private Entity entity1;

    public CollapsedFactory(WindowManager window) {
        this.renderer = new RenderManager(window);
        this.window = window;

        this.loader = new ObjectLoader();
    }

    @Override
    public void init() throws Exception {
        renderer.init();

        float[] vertices = {
                // Front
                -0.5f, 0.5f, 0.5f,
                -0.5f, -0.5f, 0.5f,
                0.5f, -0.5f, 0.5f,
                0.5f, 0.5f, 0.5f,

                // Right
                0.5f, 0.5f, 0.5f,
                0.5f, -0.5f, 0.5f,
                0.5f, -0.5f, -0.5f,
                0.5f, 0.5f, -0.5f,

                // Back
                0.5f, 0.5f, -0.5f,
                0.5f, -0.5f, -0.5f,
                -0.5f, -0.5f, -0.5f,
                -0.5f, 0.5f, -0.5f,

                // Left
                -0.5f, 0.5f, -0.5f,
                -0.5f, -0.5f, -0.5f,
                -0.5f, -0.5f, 0.5f,
                -0.5f, 0.5f, 0.5f,

                // Top
                -0.5f, 0.5f, -0.5f,
                -0.5f, 0.5f, 0.5f,
                0.5f, 0.5f, 0.5f,
                0.5f, 0.5f, -0.5f,

                // Bottom
                -0.5f, -0.5f, 0.5f,
                -0.5f, -0.5f, -0.5f,
                0.5f, -0.5f, -0.5f,
                0.5f, -0.5f, 0.5f
        };

        int[] indices = {
                0, 1, 2, 0, 2, 3,       // Front
                4, 5, 6, 4, 6, 7,       // Right
                8, 9, 10, 8, 10, 11,    // Back
                12, 13, 14, 12, 14, 15, // Left
                16, 17, 18, 16, 18, 19, // Top
                20, 21, 22, 20, 22, 23  // Bottom
        };

        float ts = 1.0f / 16.0f;

        // Example tile positions in atlas
        Vector2f grassTop = getUV(0, 0);
        Vector2f dirt = getUV(1, 0);
        Vector2f grassSide = getUV(2, 0);

        float[] textureCoords = {
                // Front (grass side)
                grassSide.x, grassSide.y,
                grassSide.x, grassSide.y + ts,
                grassSide.x + ts, grassSide.y + ts,
                grassSide.x + ts, grassSide.y,

                // Right (grass side)
                grassSide.x, grassSide.y,
                grassSide.x, grassSide.y + ts,
                grassSide.x + ts, grassSide.y + ts,
                grassSide.x + ts, grassSide.y,

                // Back (grass side)
                grassSide.x, grassSide.y,
                grassSide.x, grassSide.y + ts,
                grassSide.x + ts, grassSide.y + ts,
                grassSide.x + ts, grassSide.y,

                // Left (grass side)
                grassSide.x, grassSide.y,
                grassSide.x, grassSide.y + ts,
                grassSide.x + ts, grassSide.y + ts,
                grassSide.x + ts, grassSide.y,

                // Top (grass top)
                grassTop.x, grassTop.y,
                grassTop.x, grassTop.y + ts,
                grassTop.x + ts, grassTop.y + ts,
                grassTop.x + ts, grassTop.y,

                // Bottom (dirt)
                dirt.x, dirt.y,
                dirt.x, dirt.y + ts,
                dirt.x + ts, dirt.y + ts,
                dirt.x + ts, dirt.y
        };

        Model model = loader.loadModel(vertices, textureCoords, indices);
        model.setTexture(new TextureComponent(loader.loadTexture("blocks/blocks")));

        entity = new Entity(model);
        entity1 = new Entity(model);

        entity1.transform.setPosition(0, 1, 0);

        entities.add(entity);
        entities.add(entity1);
    }

    @Override
    public void input() {
        if (window.isKeyPressed(GLFW.GLFW_KEY_W)) entity.transform.translate(0, 0, 1);
        if (window.isKeyPressed(GLFW.GLFW_KEY_S)) entity.transform.translate(0, 0, -1);
        if (window.isKeyPressed(GLFW.GLFW_KEY_A)) entity.transform.translate(-1, 0, 0);
        if (window.isKeyPressed(GLFW.GLFW_KEY_D)) entity.transform.translate(1, 0, 0);

        if (window.isKeyPressed(GLFW.GLFW_KEY_UP)) direction = Direction.NORTH;
        if (window.isKeyPressed(GLFW.GLFW_KEY_DOWN)) direction = Direction.SOUTH;
        if (window.isKeyPressed(GLFW.GLFW_KEY_LEFT)) direction = Direction.EAST;
        if (window.isKeyPressed(GLFW.GLFW_KEY_RIGHT)) direction = Direction.WEST;
        if (window.isKeyPressed(GLFW.GLFW_KEY_SPACE)) direction = Direction.UP;
        if (window.isKeyPressed(GLFW.GLFW_KEY_LEFT_SHIFT)) direction = Direction.DOWN;
    }

    @Override
    public void update() {
        Vector3i dir = direction.get();
        Vector3f normalized = new Vector3f(dir.x, dir.y, dir.z).normalize();
        color.add(new Vector4f(normalized, 1.0f));

        entity.transform.rotateY(1f);
    }

    @Override
    public void render() {
        window.setClearColor(color);
        renderer.render(entities);
    }

    @Override
    public void cleanup() {
        renderer.cleanup();
        loader.cleanup();
    }
}
