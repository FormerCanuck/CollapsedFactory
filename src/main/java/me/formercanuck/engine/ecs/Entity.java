package me.formercanuck.engine.ecs;

import me.formercanuck.engine.ecs.components.TransformComponent;

public class Entity {

    private final int id;
    public final TransformComponent transform = new TransformComponent();
    private Model model;

    public Entity(int id) {
        this.id = id;
    }

    public Entity(Model model) {
        this.id = model.getId();
        this.model = model;
    }

    public int getId() {
        return id;
    }

    public Model getModel() {
        return model;
    }
}
