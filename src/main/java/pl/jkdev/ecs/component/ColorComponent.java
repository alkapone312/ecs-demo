package pl.jkdev.ecs.component;

public class ColorComponent implements ComponentInterface {
    public int r;
    public int g;
    public int b;
    public int a;

    public ColorComponent(int r, int g, int b, int a) {
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
    }
}
