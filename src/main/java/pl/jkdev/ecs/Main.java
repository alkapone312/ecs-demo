package pl.jkdev.ecs;

import pl.jkdev.ecs.entity.Entity;
import pl.jkdev.ecs.entity.Ball;
import pl.jkdev.ecs.system.*;
import pl.jkdev.ecs.window.Window;

import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        SwingRenderingSystem renderingSystem = new SwingRenderingSystem();
        GrabSystem grabSystem = new GrabSystem();

        ArrayList<SystemInterface> systems = new ArrayList<>();
        systems.add(grabSystem);
        systems.add(new TourqueSystem());
        systems.add(new CollisionSystem());
        systems.add(new MovementSystem());
        systems.add(new BounceFromWallsSystem(Window.WIDTH, Window.HEIGHT));
        systems.add(renderingSystem);
        ArrayList<Entity> entities = new ArrayList<>();
        for (int i = 0 ; i < 100; i++) {
            entities.add(new Ball(Window.WIDTH, Window.HEIGHT));
        }
        Scene scene = new Scene(entities, systems);

        Window window = new Window(scene, renderingSystem, grabSystem);
        // 60 FPS repaint loop
        new Timer(16, e -> window.repaint()).start();
    }
}
