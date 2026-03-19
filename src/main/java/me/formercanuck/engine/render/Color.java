package me.formercanuck.engine.render;

import org.joml.Vector4f;

public enum Color {
    RED(new Vector4f(1f, 0f, 0f, 1f)),
    GREEN(new Vector4f(0f, 1f, 0f, 1f)),
    BLUE(new Vector4f(0f, 0f, 1f, 1f)),
    WHITE(new Vector4f(1f, 1f, 1f, 1f)),
    BLACK(new Vector4f(0f, 0f, 0f, 1f));

    private final Vector4f value;

    Color(Vector4f value) {
        this.value = value;
    }

    public Vector4f get() {
        return value;
    }
}
