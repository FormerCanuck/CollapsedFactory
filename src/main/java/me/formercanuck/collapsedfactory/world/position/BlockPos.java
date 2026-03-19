package me.formercanuck.collapsedfactory.world.position;

import org.joml.Vector3i;

public class BlockPos {

    private Vector3i position;

    public BlockPos() {
        position = new Vector3i();
    }

    public BlockPos(int x, int y, int z) {position = new Vector3i(x, y, z);}

    public BlockPos(Vector3i position) {
        this.position = position;
    }

    public Vector3i getPosition() {
        return position;
    }

    public void setPosition(Vector3i position) {
        this.position = position;
    }

    public BlockPos getNeighbor(Direction direction) {
        return new BlockPos(this.clone().position.add(direction.get()));
    }

    public void setX(int x) {this.position.x = x;}

    public void setY(int y) {this.position.y = y;}

    public void setZ(int z) {this.position.z = z;}

    public int getX() {return this.position.x;}

    public int getY() {return this.position.y;}

    public int getZ() {return this.position.z;}

    public BlockPos clone() {
        return new BlockPos(this.position);
    }
}
