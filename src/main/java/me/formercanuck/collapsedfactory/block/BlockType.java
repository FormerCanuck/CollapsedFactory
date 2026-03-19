package me.formercanuck.collapsedfactory.block;

public class BlockType {

    public final int top;
    public final int bottom;
    public final int north;
    public final int south;
    public final int east;
    public final int west;

    public BlockType(int top, int bottom, int north, int south, int east, int west) {
        this.top = top;
        this.bottom = bottom;
        this.north = north;
        this.south = south;
        this.east = east;
        this.west = west;
    }

    public BlockType(int top, int bottom, int sides) {
        this.top = top;
        this.bottom = bottom;
        this.north = sides;
        this.south = sides;
        this.east = sides;
        this.west = sides;
    }

    public BlockType(int top, int bottom, int north, int sides) {
        this.top = top;
        this.bottom = bottom;
        this.north = north;
        this.south = sides;
        this.east = sides;
        this.west = sides;
    }

    public BlockType(int allOver) {
        this.top = allOver;
        this.bottom = allOver;
        this.north = allOver;
        this.south = allOver;
        this.east = allOver;
        this.west = allOver;
    }
}
