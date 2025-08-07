package pl.jkdev.ecs.component;

public class ColliderComponent implements ComponentInterface {
    public int radius;

    public ColliderComponent(int radius) {
        this.radius = radius;
    }
}
