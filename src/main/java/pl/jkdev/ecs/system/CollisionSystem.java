package pl.jkdev.ecs.system;

import pl.jkdev.ecs.Scene;
import pl.jkdev.ecs.component.ColliderComponent;
import pl.jkdev.ecs.component.ComponentInterface;
import pl.jkdev.ecs.component.PositionComponent;
import pl.jkdev.ecs.component.VelocityComponent;
import pl.jkdev.ecs.entity.Entity;

import java.util.ArrayList;
import java.util.Set;

public class CollisionSystem implements SystemInterface {

    @Override
    public Set<Class<? extends ComponentInterface>> getRequiredComponents() {
        return Set.of(PositionComponent.class, ColliderComponent.class, VelocityComponent.class);
    }

    @Override
    public void execute(Scene scene, ArrayList<Entity> relevantEntities) {
        for (int i = 0; i < relevantEntities.size(); i++) {
            Entity a = relevantEntities.get(i);
            PositionComponent posA = a.getComponent(PositionComponent.class);
            ColliderComponent colA = a.getComponent(ColliderComponent.class);
            VelocityComponent velA = a.getComponent(VelocityComponent.class);

            for (int j = i + 1; j < relevantEntities.size(); j++) {
                Entity b = relevantEntities.get(j);
                PositionComponent posB = b.getComponent(PositionComponent.class);
                ColliderComponent colB = b.getComponent(ColliderComponent.class);
                VelocityComponent velB = b.getComponent(VelocityComponent.class);

                float dx = posA.x - posB.x;
                float dy = posA.y - posB.y;
                float distanceSquared = dx * dx + dy * dy;
                float radiusSum = colA.radius + colB.radius;

                if (distanceSquared <= radiusSum * radiusSum) {
                    float restitution = 0.8f;

                    float ax = velA.vx;
                    float ay = velA.vy;
                    float bx = velB.vx;
                    float by = velB.vy;

                    // Velocity difference and direction
                    float nx = posA.x - posB.x;
                    float ny = posA.y - posB.y;
                    float dist = (float) Math.sqrt(nx * nx + ny * ny);
                    if (dist == 0) dist = 0.001f; // avoid division by zero

                    nx /= dist;
                    ny /= dist;

                    // Project relative velocity onto collision normal
                    float relVelX = ax - bx;
                    float relVelY = ay - by;
                    float dot = relVelX * nx + relVelY * ny;

                    // If moving apart, skip
                    if (dot > 0) continue;

                    // Apply impulse (equal mass, simple elastic collision)
                    float impulse = -(1 + restitution) * dot / 2;

                    velA.vx += impulse * nx;
                    velA.vy += impulse * ny;
                    velB.vx -= impulse * nx;
                    velB.vy -= impulse * ny;
                }
            }
        }
    }
}
