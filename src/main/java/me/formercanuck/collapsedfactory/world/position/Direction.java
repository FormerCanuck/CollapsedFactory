package me.formercanuck.collapsedfactory.world.position;

import org.joml.Vector3i;

public enum Direction {

    UP(new Vector3i(0, 1, 0)),
    DOWN(new Vector3i(0, -1, 0)),
    NORTH(new Vector3i(0, 0, 1)),
    SOUTH(new Vector3i(0, 0, -1)),
    EAST(new Vector3i(-1, 0, 0)),
    WEST(new Vector3i(1, 0, 0));

    private Vector3i direction;

    Direction(Vector3i direction) {
        this.direction = direction;
    }

    public Vector3i get() {
        return this.direction;
    }
}
