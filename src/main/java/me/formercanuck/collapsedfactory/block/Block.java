package me.formercanuck.collapsedfactory.block;

import me.formercanuck.collapsedfactory.entity.Player;
import me.formercanuck.collapsedfactory.world.position.BlockPos;

public class Block {

    private byte id;
    private String name;
    private String texture;
    private float hardness;
    private float lightLevel;

    public Block(byte id, String name, String texture, float hardness, float lightLevel) {
        this.id = id;
        this.name = name;
        this.texture = texture;
        this.hardness = hardness;
        this.lightLevel = lightLevel;
    }

    public void onBlockPlaced(Player player) {}

    public void onBlockBreak(Player player) {}

    public void onNeighborUpdate(BlockPos blockPos) {

    }

    public byte getId() {
        return id;
    }

    public void setId(byte id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTexture() {
        return texture;
    }

    public void setTexture(String texture) {
        this.texture = texture;
    }

    public float getHardness() {
        return hardness;
    }

    public void setHardness(float hardness) {
        this.hardness = hardness;
    }

    public float getLightLevel() {
        return lightLevel;
    }

    public void setLightLevel(float lightLevel) {
        this.lightLevel = lightLevel;
    }
}
