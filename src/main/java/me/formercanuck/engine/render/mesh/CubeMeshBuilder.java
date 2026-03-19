package me.formercanuck.engine.render.mesh;

import me.formercanuck.collapsedfactory.block.BlockType;
import me.formercanuck.engine.utils.TextureAtlas;

import java.util.List;

public class CubeMeshBuilder {

    /**
     * Adds a cube to the mesh data lists.
     *
     * @param vertices    Vertex positions
     * @param uvs         Texture coordinates
     * @param indices     Indices
     * @param indexOffset Current vertex offset
     * @param x           Cube world X
     * @param y           Cube world Y
     * @param z           Cube world Z
     * @param block       Block type
     * @param atlas       Texture atlas
     * @param showTop     Show top face
     * @param showBottom  Show bottom face
     * @param showNorth   Show north face
     * @param showSouth   Show south face
     * @param showEast    Show east face
     * @param showWest    Show west face
     */
    public static void addCube(
            List<Float> vertices,
            List<Float> uvs,
            List<Integer> indices,
            int indexOffset,
            float x, float y, float z,
            BlockType block,
            TextureAtlas atlas,
            boolean showTop, boolean showBottom,
            boolean showNorth, boolean showSouth,
            boolean showEast, boolean showWest
    ) {
        if (showNorth)
            addFace(vertices, uvs, indices, indexOffset, x, y, z, atlas.getUVs(block.north), FaceDirection.NORTH);
        if (showSouth)
            addFace(vertices, uvs, indices, indexOffset, x, y, z, atlas.getUVs(block.south), FaceDirection.SOUTH);
        if (showEast)
            addFace(vertices, uvs, indices, indexOffset, x, y, z, atlas.getUVs(block.east), FaceDirection.EAST);
        if (showWest)
            addFace(vertices, uvs, indices, indexOffset, x, y, z, atlas.getUVs(block.west), FaceDirection.WEST);
        if (showTop) addFace(vertices, uvs, indices, indexOffset, x, y, z, atlas.getUVs(block.top), FaceDirection.UP);
        if (showBottom)
            addFace(vertices, uvs, indices, indexOffset, x, y, z, atlas.getUVs(block.bottom), FaceDirection.DOWN);
    }

    private static void addFace(List<Float> vertices, List<Float> uvs, List<Integer> indices,
                                int indexOffset, float x, float y, float z, float[] uv, FaceDirection dir) {

        // Cube size 1x1x1, centered at (x, y, z) if you want
        float x0 = x, y0 = y, z0 = z;
        float x1 = x + 1, y1 = y + 1, z1 = z + 1;

        int startIndex = vertices.size() / 3;

        switch (dir) {
            case NORTH: // front
                vertices.add(x0);
                vertices.add(y1);
                vertices.add(z1);
                vertices.add(x0);
                vertices.add(y0);
                vertices.add(z1);
                vertices.add(x1);
                vertices.add(y0);
                vertices.add(z1);
                vertices.add(x1);
                vertices.add(y1);
                vertices.add(z1);
                break;
            case SOUTH: // back
                vertices.add(x1);
                vertices.add(y1);
                vertices.add(z0);
                vertices.add(x1);
                vertices.add(y0);
                vertices.add(z0);
                vertices.add(x0);
                vertices.add(y0);
                vertices.add(z0);
                vertices.add(x0);
                vertices.add(y1);
                vertices.add(z0);
                break;
            case EAST: // right
                vertices.add(x1);
                vertices.add(y1);
                vertices.add(z1);
                vertices.add(x1);
                vertices.add(y0);
                vertices.add(z1);
                vertices.add(x1);
                vertices.add(y0);
                vertices.add(z0);
                vertices.add(x1);
                vertices.add(y1);
                vertices.add(z0);
                break;
            case WEST: // left
                vertices.add(x0);
                vertices.add(y1);
                vertices.add(z0);
                vertices.add(x0);
                vertices.add(y0);
                vertices.add(z0);
                vertices.add(x0);
                vertices.add(y0);
                vertices.add(z1);
                vertices.add(x0);
                vertices.add(y1);
                vertices.add(z1);
                break;
            case UP: // top
                vertices.add(x0);
                vertices.add(y1);
                vertices.add(z0);
                vertices.add(x0);
                vertices.add(y1);
                vertices.add(z1);
                vertices.add(x1);
                vertices.add(y1);
                vertices.add(z1);
                vertices.add(x1);
                vertices.add(y1);
                vertices.add(z0);
                break;
            case DOWN: // bottom
                vertices.add(x0);
                vertices.add(y0);
                vertices.add(z1);
                vertices.add(x0);
                vertices.add(y0);
                vertices.add(z0);
                vertices.add(x1);
                vertices.add(y0);
                vertices.add(z0);
                vertices.add(x1);
                vertices.add(y0);
                vertices.add(z1);
                break;
        }

        addFaceUVs(uvs, uv);

        indices.add(startIndex);
        indices.add(startIndex + 1);
        indices.add(startIndex + 2);
        indices.add(startIndex);
        indices.add(startIndex + 2);
        indices.add(startIndex + 3);
    }

    private static void addFaceUVs(List<Float> list, float[] faceUVs) {
        for (float f : faceUVs) list.add(f);
    }

    private enum FaceDirection {
        NORTH, SOUTH, EAST, WEST, UP, DOWN
    }
}