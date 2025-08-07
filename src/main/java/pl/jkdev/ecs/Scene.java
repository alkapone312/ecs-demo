package pl.jkdev.ecs;

import pl.jkdev.ecs.component.ComponentInterface;
import pl.jkdev.ecs.entity.Entity;
import pl.jkdev.ecs.system.SystemInterface;

import java.util.ArrayList;
import java.util.Set;

public class Scene {
    private ArrayList<Entity> entities;
    private ArrayList<SystemInterface> systems;

    public Scene(ArrayList<Entity> entities, ArrayList<SystemInterface> systems) {
        this.entities = entities;
        this.systems = systems;
    }

    public ArrayList<Entity> getEntities() {
        return entities;
    }

    public ArrayList<Entity> getEntitiesHavingComponent(Class<? extends ComponentInterface> c) {
        ArrayList<Entity> entitiesWithComponent = new ArrayList<>();
        for(Entity e : entities) {
            if(!e.hasComponent(c)) continue;
            entitiesWithComponent.add(e);
        }

        return entitiesWithComponent;
    }

    public void update() {
        for(SystemInterface system : systems) {
            Set<Class<? extends ComponentInterface>> required = system.getRequiredComponents();
            ArrayList<Entity> relevantEntities = new ArrayList<>();
            for (Entity e : entities) {
                boolean hasAll = true;
                for (Class<? extends ComponentInterface> c : required) {
                    if (!e.hasComponent(c)) {
                        hasAll = false;
                        break;
                    }
                }
                if (hasAll) relevantEntities.add(e);
            }
            system.execute(this, relevantEntities);
        }
    }
}
