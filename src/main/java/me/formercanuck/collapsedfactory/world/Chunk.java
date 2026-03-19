package me.formercanuck.collapsedfactory.world;

import me.formercanuck.collapsedfactory.block.BlockRegistry;
import me.formercanuck.collapsedfactory.block.BlockType;
import me.formercanuck.engine.ObjectLoader;
import me.formercanuck.engine.render.Camera;
import me.formercanuck.engine.render.RenderManager;
import me.formercanuck.engine.render.mesh.CubeMeshBuilder;
import me.formercanuck.engine.utils.Log;
import me.formercanuck.engine.utils.TextureAtlas;
import org.joml.Matrix4f;
import org.joml.Vector3i;

import java.util.ArrayList;
import java.util.List;

import static me.formercanuck.collapsedfactory.world.World.CHUNK_HEIGHT;
import static me.formercanuck.collapsedfactory.world.World.CHUNK_SIZE;

public class Chunk {

    private byte[] blocks = new byte[CHUNK_SIZE * CHUNK_SIZE * CHUNK_HEIGHT];

    private int vaoId;
    private int vertexCount;
    private Vector3i position;

    public Chunk() {
        position = new Vector3i();
        Log.WORLD.info("CHUNK CREATED");
        generate();
    }

    public Vector3i getPosition() {return position;}

    public void setPosition(Vector3i position) {this.position = position;}

    public void setBlock(int x, int y, int z, byte blockID) {
        Log.WORLD.info("Setting block at: (X: {}, Y: {}, Z: {}) to {}", x, y, z, blockID);
        int index = x + (z * CHUNK_SIZE) + (y * CHUNK_SIZE * CHUNK_SIZE);
        blocks[index] = blockID;
    }

    public byte getBlock(int x, int y, int z) {
        if (x < 0 || x >= CHUNK_SIZE || y < 0 || y >= CHUNK_HEIGHT || z < 0 || z >= CHUNK_SIZE)
            return 0;
        int index = x + (z * CHUNK_SIZE) + (y * CHUNK_SIZE * CHUNK_SIZE);
        return blocks[index];
    }

    private void generate() {
        // Simple example: fill a vertical stripe with block id 1
        for (int y = 0; y < CHUNK_HEIGHT; y++)
            for (int x = 0; x < CHUNK_SIZE; x++)
                for (int z = 0; z < CHUNK_SIZE; z++) {
                    setBlock(x, y, z, (x % 10 == 0) ? (byte) 1 : (byte) 0);
                }
    }

    public void buildMesh(TextureAtlas atlas, ObjectLoader loader) {
        List<Float> vertices = new ArrayList<>();
        List<Float> uvs = new ArrayList<>();
        List<Integer> indices = new ArrayList<>();
        int indexOffset = 0;

        for (int x = 0; x < CHUNK_SIZE; x++) {
            for (int y = 0; y < CHUNK_HEIGHT; y++) {
                for (int z = 0; z < CHUNK_SIZE; z++) {
                    int index = x + (z * CHUNK_SIZE) + (y * CHUNK_SIZE * CHUNK_SIZE);
                    byte id = blocks[index];
                    if (id == 0) continue; // Air
                    BlockType block = BlockRegistry.get().getBlock(id);

                    boolean north = !isSolid(x, y, z - 1);
                    boolean south = !isSolid(x, y, z + 1);
                    boolean east = !isSolid(x + 1, y, z);
                    boolean west = !isSolid(x - 1, y, z);
                    boolean top = !isSolid(x, y + 1, z);
                    boolean bottom = !isSolid(x, y - 1, z);

                    CubeMeshBuilder.addCube(vertices, uvs, indices, indexOffset, x, y, z, block, atlas,
                            top, bottom, north, south, east, west);

                    indexOffset += 24; // 4 vertices per face * 6 faces
                }
            }
        }

        this.vaoId = loader.createVAO();
        loader.storeDataInAttribList(0, 3, toFloatArray(vertices));
        loader.storeDataInAttribList(1, 2, toFloatArray(uvs));
        loader.bindIndicesBuffer(toIntArray(indices));
        loader.unbind();

        this.vertexCount = indices.size();
    }

    // Helper
    private boolean isSolid(int x, int y, int z) {
        if (x < 0 || x >= CHUNK_SIZE || y < 0 || y >= CHUNK_HEIGHT || z < 0 || z >= CHUNK_SIZE)
            return false;
        return blocks[x + z * CHUNK_SIZE + y * CHUNK_SIZE * CHUNK_SIZE] != 0;
    }

    public void render(RenderManager renderManager, int textureId, Camera camera) {
        Matrix4f transform = new Matrix4f().translate(
                position.x * CHUNK_SIZE,
                position.y,
                position.z * CHUNK_SIZE
        );
        renderManager.renderChunk(vaoId, vertexCount, textureId, transform, camera);
    }

    private float[] toFloatArray(List<Float> list) {
        float[] array = new float[list.size()];
        for (int i = 0; i < list.size(); i++) array[i] = list.get(i);
        return array;
    }

    private int[] toIntArray(List<Integer> list) {
        int[] array = new int[list.size()];
        for (int i = 0; i < list.size(); i++) array[i] = list.get(i);
        return array;
    }
}