package pl.jkdev.ecs.component;

public class VelocityComponent implements ComponentInterface {
    public float vx;
    public float vy;

    public VelocityComponent(float vx, float vy) {
        this.vx = vx;
        this.vy = vy;
    }
}
