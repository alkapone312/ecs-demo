package pl.jkdev.ecs.entity;

import pl.jkdev.ecs.component.ComponentInterface;

import java.util.HashMap;

public abstract class Entity {
    private final HashMap<Class<? extends ComponentInterface>, ComponentInterface> components;

    protected Entity() {
        this.components = new HashMap<>();
    }

    public boolean hasComponent(Class<? extends ComponentInterface> c) {
        return components.containsKey(c);
    }

    @SuppressWarnings("unchecked")
    public <T extends ComponentInterface> T getComponent(Class<T> c) {
        return (T) components.get(c);
    }


    public HashMap<Class<? extends ComponentInterface>, ComponentInterface> getComponents() {
        return this.components;
    }

    public void registerComponent(ComponentInterface component) {
        this.components.put(component.getClass(), component);
    }
}
