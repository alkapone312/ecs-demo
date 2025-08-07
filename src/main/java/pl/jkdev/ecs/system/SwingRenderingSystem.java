package pl.jkdev.ecs.system;

import pl.jkdev.ecs.Scene;
import pl.jkdev.ecs.component.ColorComponent;
import pl.jkdev.ecs.component.ComponentInterface;
import pl.jkdev.ecs.component.PositionComponent;
import pl.jkdev.ecs.entity.Entity;

import java.awt.*;
import java.util.ArrayList;
import java.util.Set;

public class SwingRenderingSystem implements SystemInterface {
    private Graphics2D g;

    @Override
    public Set<Class<? extends ComponentInterface>> getRequiredComponents() {
        return Set.of(PositionComponent.class); // Only position is required
    }

    @Override
    public void execute(Scene scene, ArrayList<Entity> relevantEntities) {
        if (g == null) return;

        for(Entity e : relevantEntities) {
            PositionComponent pos = e.getComponent(PositionComponent.class);
            g.setColor(Color.GREEN); // default color

            if (e.hasComponent(ColorComponent.class)) {
                ColorComponent color = e.getComponent(ColorComponent.class);
                g.setColor(new Color(color.r, color.g, color.b, color.a));
            }

            g.fillOval((int) pos.x - 10, (int) pos.y - 10, 20, 20); // visible size
        }

        g = null; // Clear reference after frame
    }

    public void setGraphics(Graphics g) {
        this.g = (Graphics2D) g;
    }
}
