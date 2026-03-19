package me.formercanuck.collapsedfactory.block;

import java.util.HashMap;
import java.util.Map;

public class BlockRegistry {

    private static final BlockRegistry INSTANCE = new BlockRegistry();

    private final Map<Byte, BlockType> idToBlock = new HashMap<>();
    private final Map<BlockType, Byte> blockToId = new HashMap<>();
    private byte nextId = 1; // start at 1; 0 = air

    public BlockType grass = new BlockType(0, 1, 2);
    public BlockType stone = new BlockType(3);
    public BlockType sand = new BlockType(4);

    private BlockRegistry() {
        registerBlock(grass);
    }

    public static BlockRegistry get() {
        return INSTANCE;
    }

    public byte registerBlock(BlockType block) {
        byte id = nextId++;
        idToBlock.put(id, block);
        blockToId.put(block, id);
        return id;
    }

    public BlockType getBlock(byte id) {
        return idToBlock.get(id);
    }

    public byte getId(BlockType block) {
        return blockToId.get(block);
    }
}