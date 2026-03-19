package me.formercanuck.collapsedfactory.world;

import me.formercanuck.engine.render.RenderManager;
import org.joml.Vector2i;

import java.util.HashMap;
import java.util.Map;

public class World {

    public static final int CHUNK_SIZE = 16;
    public static final int CHUNK_HEIGHT = 256;

    private Map<Vector2i, Chunk> loadedChunks = new HashMap<>();

    public void render(RenderManager renderManager) {
        for (Chunk chunk : loadedChunks.values()) {
            chunk.render(renderManager);
        }
    }
}
