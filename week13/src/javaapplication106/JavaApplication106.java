package javaapplication106;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class JavaApplication106 extends JPanel {
    static int ballx;
    static int bally;
    static int targetx;
    static int targety;
    static int dx = 0;
    static int dy = 0;
    static boolean clicked = false;
    static boolean started = false;

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        JavaApplication106 panel = new JavaApplication106();
        frame.add(panel);
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        Timer timer = new Timer(20, e -> {
            if (clicked) {
                if (Math.abs(targetx - ballx) > 4) {
                    ballx += dx;
                } else {
                    ballx = targetx;
                }
                if (Math.abs(targety - bally) > 4) {
                    bally += dy;
                } else {
                    bally = targety;
                }
                if (ballx == targetx && bally == targety) {
                    clicked = false;
                }
                panel.repaint();
            }
        });
        timer.start();
    }

    public JavaApplication106() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!started) {
                    ballx = (getWidth() - 40) / 2;
                    bally = (getHeight() - 40) / 2;
                    started = true;
                }
                targetx = e.getX() - 20;
                targety = e.getY() - 20;
                dx = targetx > ballx ? 4 : -4;
                dy = targety > bally ? 4 : -4;
                clicked = true;
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!started) {
            ballx = (getWidth() - 40) / 2;
            bally = (getHeight() - 40) / 2;
        }
        g.setColor(Color.BLUE);
        g.fillOval(ballx, bally, 40, 40);
    }
}
