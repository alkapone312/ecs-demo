package pl.jkdev.ecs.system;

import pl.jkdev.ecs.Scene;
import pl.jkdev.ecs.component.ComponentInterface;
import pl.jkdev.ecs.entity.Entity;

import java.util.ArrayList;
import java.util.Set;

public interface SystemInterface {
    Set<Class<? extends ComponentInterface>> getRequiredComponents();

    void execute(Scene scene, ArrayList<Entity> relevantEntities);
}

