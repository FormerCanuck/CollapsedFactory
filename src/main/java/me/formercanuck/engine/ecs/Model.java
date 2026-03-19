package me.formercanuck.engine.ecs;

import me.formercanuck.engine.ecs.components.TextureComponent;

public class Model extends Entity {

    public int indexCount;
    private TextureComponent texture;

    public Model(int id, int indexCount) {
        super(id);
        this.indexCount = indexCount;
    }

    public Model(int id, int indexCount, TextureComponent texture) {
        super(id);
        this.indexCount = indexCount;
        this.texture = texture;
    }

    public Model(Model model, TextureComponent texture) {
        super(model.getId());
        this.indexCount = model.getIndexCount();
        this.texture = texture;
    }

    public int getIndexCount() {
        return indexCount;
    }

    public TextureComponent getTexture() {
        return texture;
    }

    public void setTexture(TextureComponent texture) {
        this.texture = texture;
    }
}
