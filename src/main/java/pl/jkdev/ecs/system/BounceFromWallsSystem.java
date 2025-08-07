package pl.jkdev.ecs.system;

import pl.jkdev.ecs.Scene;
import pl.jkdev.ecs.component.ComponentInterface;
import pl.jkdev.ecs.component.PositionComponent;
import pl.jkdev.ecs.component.VelocityComponent;
import pl.jkdev.ecs.entity.Entity;

import java.util.ArrayList;
import java.util.Set;

public class BounceFromWallsSystem implements SystemInterface {
    private int width;
    private int height;

    public BounceFromWallsSystem(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public Set<Class<? extends ComponentInterface>> getRequiredComponents() {
        return Set.of(PositionComponent.class, VelocityComponent.class);
    }

    @Override
    public void execute(Scene scene, ArrayList<Entity> relevantEntities) {
        for(Entity e : relevantEntities) {
            PositionComponent position = e.getComponent(PositionComponent.class);
            VelocityComponent velocity = e.getComponent(VelocityComponent.class);
            if (position.x + velocity.vx + 10 >= this.width || position.x + velocity.vx <= 0) {
                velocity.vx = -velocity.vx;
            }
            if (position.y + velocity.vy + 10 >= this.height || position.y + velocity.vy <= 0) {
                velocity.vy = -velocity.vy;
            }
        }
    }
}
