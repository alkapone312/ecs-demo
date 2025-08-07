package pl.jkdev.ecs.system;

import pl.jkdev.ecs.Scene;
import pl.jkdev.ecs.component.ComponentInterface;
import pl.jkdev.ecs.component.VelocityComponent;
import pl.jkdev.ecs.entity.Entity;

import java.util.ArrayList;
import java.util.Set;

public class TourqueSystem implements SystemInterface {

    @Override
    public Set<Class<? extends ComponentInterface>> getRequiredComponents() {
        return Set.of(VelocityComponent.class);
    }

    @Override
    public void execute(Scene scene, ArrayList<Entity> relevantEntities) {
        final float damping = 0.995f;

        for (Entity e : relevantEntities) {
            VelocityComponent vel = e.getComponent(VelocityComponent.class);
            vel.vx *= damping;
            vel.vy *= damping;

            if (Math.abs(vel.vx) < 0.01f) vel.vx = 0;
            if (Math.abs(vel.vy) < 0.01f) vel.vy = 0;
        }
    }
}
