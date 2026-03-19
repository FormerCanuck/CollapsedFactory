package me.formercanuck.engine.ecs.components;

import org.joml.Matrix4f;
import org.joml.Vector3f;

public class TransformComponent {

    public final Vector3f position;
    public final Vector3f rotation;
    public final Vector3f scale;

    private final Matrix4f transformMatrix = new Matrix4f();
    private boolean dirty = true;

    public TransformComponent() {
        this.position = new Vector3f();
        this.rotation = new Vector3f();
        this.scale = new Vector3f(1, 1, 1);
    }

    public TransformComponent(Vector3f position, Vector3f rotation) {
        this.position = position;
        this.rotation = rotation;
        this.scale = new Vector3f(1, 1, 1);
    }

    public void translate(Vector3f offset) {
        position.add(offset);
        markDirty();
    }

    public void translate(float x, float y, float z) {
        position.add(x, y, z);
        markDirty();
    }

    public void setPosition(float x, float y, float z) {
        position.set(x, y, z);
        markDirty();
    }

    public void setPosition(Vector3f newPosition) {
        position.set(newPosition);
        markDirty();
    }

    public void rotate(Vector3f rotationAxis) {
        rotation.x += Math.toRadians(rotationAxis.x);
        rotation.y += Math.toRadians(rotationAxis.y);
        rotation.z += Math.toRadians(rotationAxis.z);
        markDirty();
    }

    public void rotateX(float xRotation) {
        rotation.x += Math.toRadians(xRotation);
        markDirty();
    }

    public void rotateY(float yRotation) {
        rotation.y += Math.toRadians(yRotation);
        markDirty();
    }

    public void rotateZ(float zRotation) {
        rotation.z += Math.toRadians(zRotation);
        markDirty();
    }

    public void setScale(float x, float y, float z) {
        scale.set(x, y, z);
        markDirty();
    }

    public void scale(float factor) {
        scale.mul(factor);
        markDirty();
    }

    public Matrix4f getMatrix() {
        if (dirty) {
            transformMatrix.identity()
                    .translate(position)
                    .rotateXYZ(rotation.x, rotation.y, rotation.z)
                    .scale(scale);
            dirty = false;
        }
        return transformMatrix;
    }

    public void markDirty() {
        dirty = true;
    }
}
