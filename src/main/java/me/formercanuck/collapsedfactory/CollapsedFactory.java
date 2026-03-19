package me.formercanuck.collapsedfactory;

import me.formercanuck.collapsedfactory.world.World;
import me.formercanuck.collapsedfactory.world.position.Direction;
import me.formercanuck.engine.ILogic;
import me.formercanuck.engine.ObjectLoader;
import me.formercanuck.engine.WindowManager;
import me.formercanuck.engine.render.Color;
import me.formercanuck.engine.render.RenderManager;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector4f;

public class CollapsedFactory implements ILogic {

    private Direction direction = Direction.UP;
    private Vector4f color = Color.GREEN.get();

    private final RenderManager renderer;
    private final ObjectLoader loader;
    private final WindowManager window;

    private World world;

    public CollapsedFactory(WindowManager window) {
        this.renderer = new RenderManager(window);
        this.window = window;

        this.loader = new ObjectLoader();

        world = new World();
    }

    @Override
    public void init() throws Exception {
        renderer.init();
    }

    @Override
    public void input() {

    }

    @Override
    public void update() {
        Vector3i dir = direction.get();
        Vector3f normalized = new Vector3f(dir.x, dir.y, dir.z).normalize();
        color.add(new Vector4f(normalized, 1.0f));
    }

    @Override
    public void render() {
        window.setClearColor(color);
//        renderer.render();
        world.render(renderer);
    }

    @Override
    public void cleanup() {
        renderer.cleanup();
        loader.cleanup();
    }
}
