package pl.jkdev.ecs.window;

import pl.jkdev.ecs.Scene;
import pl.jkdev.ecs.system.GrabSystem;
import pl.jkdev.ecs.system.SwingRenderingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class Window extends JFrame {

    public static int WIDTH = 800;
    public static int HEIGHT = 600;

    public class GamePanel extends JPanel {
        private final SwingRenderingSystem renderingSystem;
        private final Scene scene;
        private final GrabSystem grabSystem;

        public GamePanel(Scene scene, SwingRenderingSystem renderingSystem, GrabSystem grabSystem) {
            this.scene = scene;
            this.renderingSystem = renderingSystem;
            this.grabSystem = grabSystem;
            setBackground(Color.BLACK);

            addMouseListener(new MouseListener() {
                @Override
                public void mouseClicked(MouseEvent e) {

                }

                @Override
                public void mousePressed(MouseEvent e) {
                    grabSystem.setGrabbingPoint(e.getX(), e.getY());
                    grabSystem.grab();
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    grabSystem.release();
                }

                @Override
                public void mouseEntered(MouseEvent e) {

                }

                @Override
                public void mouseExited(MouseEvent e) {

                }
            });

            addMouseMotionListener(new MouseMotionListener() {
                @Override
                public void mouseDragged(MouseEvent e) {
                    grabSystem.setGrabbingPoint(e.getX(), e.getY());
                }

                @Override
                public void mouseMoved(MouseEvent e) {

                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            renderingSystem.setGraphics(g);
            g.fillRect(0, 0, 10, 10);
            scene.update(); // Trigger ECS update during repaint
        }
    }

    public Window(Scene scene, SwingRenderingSystem system, GrabSystem grabSystem) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.setSize(Window.WIDTH, Window.HEIGHT + this.getInsets().top);
        this.add(new GamePanel(scene, system, grabSystem));
    }
}
