package me.formercanuck.collapsedfactory.world;

import me.formercanuck.engine.ObjectLoader;
import me.formercanuck.engine.render.Camera;
import me.formercanuck.engine.render.RenderManager;
import me.formercanuck.engine.utils.TextureAtlas;
import org.joml.Vector2i;

import java.util.HashMap;
import java.util.Map;

public class World {

    public static final int CHUNK_SIZE = 16;
    public static final int CHUNK_HEIGHT = 256;

    private Map<Vector2i, Chunk> loadedChunks = new HashMap<>();

    public World() {
        loadedChunks.put(new Vector2i(0,1), new Chunk());
    }

    public void render(RenderManager renderManager, TextureAtlas textureAtlas, ObjectLoader loader, Camera camera) {
        for (Chunk chunk : loadedChunks.values()) {
            chunk.render(renderManager, 0, camera);
        }
    }
}
