package pl.jkdev.ecs.entity;

import pl.jkdev.ecs.component.ColliderComponent;
import pl.jkdev.ecs.component.ColorComponent;
import pl.jkdev.ecs.component.PositionComponent;
import pl.jkdev.ecs.component.VelocityComponent;

import java.util.Random;

public class Ball extends Entity {
    public Ball(int width, int height) {
        Random r = new Random();
        registerComponent(new PositionComponent(r.nextInt(width), r.nextInt(height)));
        registerComponent(new VelocityComponent(r.nextInt(5), r.nextInt(10)));
        registerComponent(new ColliderComponent(10));
        registerComponent(new ColorComponent(r.nextInt(255), r.nextInt(255), r.nextInt(255), 255));
    }
}
