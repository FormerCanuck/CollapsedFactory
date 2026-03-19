package me.formercanuck.collapsedfactory.world;

import me.formercanuck.engine.render.RenderManager;
import me.formercanuck.engine.utils.Log;
import me.formercanuck.collapsedfactory.world.position.BlockPos;
import me.formercanuck.collapsedfactory.world.position.Direction;
import org.joml.Vector3i;

public class Chunk {

    private byte[] blocks = new byte[World.CHUNK_SIZE * World.CHUNK_SIZE * World.CHUNK_HEIGHT];

    private Vector3i position;

    public Chunk(Vector3i position) {
        this.position = position;

        this.generate();
    }

    public Vector3i getPosition() {
        return this.position;
    }

    public void setPosition(Vector3i position) {
        this.position = position;
    }

    public void setBlock(int x, int y, int z, byte blockID) {
        int index = x + (z * World.CHUNK_SIZE) + (y * World.CHUNK_HEIGHT * World.CHUNK_SIZE);
        blocks[index] = blockID;
    }

    public byte getBlock(int x, int y, int z) {
        if (x < 0 || x >= World.CHUNK_SIZE || y < 0 || y >= World.CHUNK_HEIGHT || z < 0 || z >= World.CHUNK_SIZE)
            return 0;
        int index = x + (z * World.CHUNK_SIZE) + (y * World.CHUNK_SIZE * World.CHUNK_SIZE);
        return blocks[index];
    }

    public byte getBlock(BlockPos blockPos) {
        if (blockPos.getX() < 0 || blockPos.getX() >= World.CHUNK_SIZE || blockPos.getY() < 0 || blockPos.getY() >= World.CHUNK_HEIGHT || blockPos.getZ() < 0 || blockPos.getZ() >= World.CHUNK_SIZE)
            return 0;
        int index = blockPos.getX() + (blockPos.getZ() * World.CHUNK_SIZE) + (blockPos.getY() * World.CHUNK_SIZE * World.CHUNK_SIZE);
        return blocks[index];
    }

    public boolean hasNeighbor(BlockPos blockPos, Direction direction) {
        return getBlock(blockPos.getNeighbor(direction)) != (byte) 0;
    }

    private void generate() {
        for (int y = 0; y < World.CHUNK_HEIGHT; y++)
            for (int x = 0; x < World.CHUNK_SIZE; x++)
                for (int z = 0; z < World.CHUNK_SIZE; z++) {
                    if (x % 10 == 0)
                        setBlock(x, y, z, (byte) 1);
                    else
                        setBlock(x, y, z, (byte) 0);

                    Log.WORLD.info("---===   BLOCK   ===---");
                    Log.WORLD.info("Block at {}{}{} is {}", x, y, z, getBlock(x, y, z));
                    Log.WORLD.info("Block has neighbor UP: {}", hasNeighbor(new BlockPos(x, y, z), Direction.UP));
                    Log.WORLD.info("Block has neighbor DOWN: {}", hasNeighbor(new BlockPos(x, y, z), Direction.DOWN));
                    Log.WORLD.info("Block has neighbor EAST: {}", hasNeighbor(new BlockPos(x, y, z), Direction.EAST));
                    Log.WORLD.info("Block has neighbor WEST: {}", hasNeighbor(new BlockPos(x, y, z), Direction.WEST));
                    Log.WORLD.info("Block has neighbor NORTH: {}", hasNeighbor(new BlockPos(x, y, z), Direction.NORTH));
                    Log.WORLD.info("Block has neighbor SOUTH: {}", hasNeighbor(new BlockPos(x, y, z), Direction.SOUTH));
                    Log.WORLD.info("---===   END BLOCK   ===---");
                }
    }

    public void render(RenderManager renderManager) {
        renderManager.render(this.mesh);
    }
}
