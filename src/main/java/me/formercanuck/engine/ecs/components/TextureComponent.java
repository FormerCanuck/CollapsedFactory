package me.formercanuck.engine.ecs.components;

public class TextureComponent {

    private final int id;

    public TextureComponent(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}
