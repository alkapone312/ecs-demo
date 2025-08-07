package pl.jkdev.ecs.component;

public class PositionComponent implements ComponentInterface {
    public float x;
    public float y;

    public PositionComponent(float x, float y) {
        this.x = x;
        this.y = y;
    }
}
