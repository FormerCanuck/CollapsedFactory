package me.formercanuck.engine.utils;

public class TextureAtlas {

    private final int size;

    public TextureAtlas(int size) {
        this.size = size;
    }

    public float[] getUVs(int tileIndex) {
        int tileX = tileIndex % size;
        int tileY = tileIndex / size;

        float tileSize = 1.0f / size;
        float u = tileX * tileSize;
        float v = tileY * tileSize;

        return new float[]{
                u, v,
                u, v + tileSize,
                u + tileSize, v + tileSize,
                u + tileSize, v
        };
    }
}
