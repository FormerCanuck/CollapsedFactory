package me.formercanuck.engine.render.mesh;

import me.formercanuck.collapsedfactory.block.BlockType;
import me.formercanuck.engine.utils.TextureAtlas;

import java.util.List;

public class CubeMeshBuilder {

    public static void addCube(
            List<Float> vertices,
            List<Float> uvs,
            List<Integer> indices,
            int indexOffset,
            float x, float y, float z,
            BlockType block,
            TextureAtlas atlas
    ) {
        // Add vertices (same as you have, but offset by x,y,z)

        // Add UVs per face:
        addFaceUVs(uvs, atlas.getUVs(block.north));   // front
        addFaceUVs(uvs, atlas.getUVs(block.west));   // right
        addFaceUVs(uvs, atlas.getUVs(block.south));   // back
        addFaceUVs(uvs, atlas.getUVs(block.east));   // left
        addFaceUVs(uvs, atlas.getUVs(block.top));    // top
        addFaceUVs(uvs, atlas.getUVs(block.bottom)); // bottom

        // Add indices (offset properly)
    }

    private static void addFaceUVs(List<Float> list, float[] faceUVs) {
        for (float f : faceUVs) list.add(f);
    }
}
