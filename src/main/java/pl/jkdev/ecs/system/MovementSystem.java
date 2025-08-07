package pl.jkdev.ecs.system;

import pl.jkdev.ecs.Scene;
import pl.jkdev.ecs.component.ComponentInterface;
import pl.jkdev.ecs.component.PositionComponent;
import pl.jkdev.ecs.component.VelocityComponent;
import pl.jkdev.ecs.entity.Entity;

import java.util.ArrayList;
import java.util.Set;

public class MovementSystem implements SystemInterface {
    @Override
    public Set<Class<? extends ComponentInterface>> getRequiredComponents() {
        return Set.of(PositionComponent.class, VelocityComponent.class);
    }

    @Override
    public void execute(Scene scene, ArrayList<Entity> relevantEntities) {
        for(Entity entity : relevantEntities) {
            PositionComponent pos = entity.getComponent(PositionComponent.class);
            VelocityComponent vel = entity.getComponent(VelocityComponent.class);
            pos.x += vel.vx;
            pos.y += vel.vy;

            if (Math.abs(vel.vx) < 0.05) {
                vel.vx = 0;
            }

            if (Math.abs(vel.vy) < 0.05) {
                vel.vy = 0;
            }
        }
    }
}
