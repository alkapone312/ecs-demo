package pl.jkdev.ecs.system;

import pl.jkdev.ecs.Scene;
import pl.jkdev.ecs.component.ComponentInterface;
import pl.jkdev.ecs.component.PositionComponent;
import pl.jkdev.ecs.component.VelocityComponent;
import pl.jkdev.ecs.entity.Entity;

import java.util.ArrayList;
import java.util.Set;

public class GrabSystem implements SystemInterface {
    private boolean isGrabbing = false;

    private Entity grabbed;

    private int x;
    private int y;

    private int lastX;
    private int lastY;

    @Override
    public Set<Class<? extends ComponentInterface>> getRequiredComponents() {
        return Set.of(PositionComponent.class, VelocityComponent.class);
    }

    @Override
    public void execute(Scene scene, ArrayList<Entity> relevantEntities) {
        if (grabbed != null && !isGrabbing) {
            grabbed = null;
        }

        if (grabbed != null) {
            PositionComponent pos = grabbed.getComponent(PositionComponent.class);
            VelocityComponent vel = grabbed.getComponent(VelocityComponent.class);
            pos.x = x;
            pos.y = y;
            vel.vx = (float) (x - this.lastX) / 5;
            vel.vy = (float) (y - this.lastY) / 5;
        }

        if (grabbed == null && isGrabbing) {
            for(Entity e : relevantEntities) {
                PositionComponent pos = e.getComponent(PositionComponent.class);
                if(Math.abs(x - pos.x) < 20 && Math.abs(y - pos.y) < 20) {
                    grabbed = e;
                }
            }
        }
    }

    public void setGrabbingPoint(int x, int y) {
        this.lastX = this.x;
        this.lastY = this.y;
        this.x = x;
        this.y = y;
    }

    public void grab() {
        this.isGrabbing = true;
    }

    public void release() {
        this.isGrabbing = false;
    }
}
