package org.academiadecodigo.notsosimplegraphics.graphics;

import javax.imageio.ImageIO;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Janela do jogo.
 *
 * O jogo foi desenhado para um ecrã de 1920x1080. Em vez de mexer em todas
 * as coordenadas do jogo, ele continua a desenhar num espaço virtual de
 * 1920x1080 e esta classe escala esse espaço para o tamanho real da janela,
 * mantendo as proporções (com barras pretas se o ecrã não for 16:9).
 */
public class Canvas {

    public static final int VIRTUAL_WIDTH = 1920;
    public static final int VIRTUAL_HEIGHT = 1080;

    private static final Canvas canvas = new Canvas();

    private final ArrayList<Shape> shapes = new ArrayList<>();
    private BufferedImage background;
    private final JFrame frame;
    private final CanvasComponent component;

    // Transformação atual do espaço virtual para o ecrã real.
    private volatile double scale = 1;
    private volatile double offsetX = 0;
    private volatile double offsetY = 0;

    private Canvas() {
        component = new CanvasComponent();
        component.setFocusable(false);

        frame = new JFrame("Nuns'n Guns");
        frame.add(component);
        frame.setUndecorated(true);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.requestFocus();
    }

    /**
     * Devolve sempre o tamanho virtual (1920x1080), qualquer que seja o ecrã.
     */
    public double[] getScreenDimentions() {
        return new double[]{VIRTUAL_WIDTH, VIRTUAL_HEIGHT};
    }

    public static Canvas getInstance() {
        return canvas;
    }

    /**
     * Converte coordenadas da janela real para o espaço virtual de 1920x1080.
     */
    public double[] toVirtual(double screenX, double screenY) {
        return new double[]{(screenX - offsetX) / scale, (screenY - offsetY) / scale};
    }

    public static void pause() {
        JOptionPane.showMessageDialog(getInstance().frame, "Click Ok to continue");
    }

    public static void snapshot() {
        // Mantido por compatibilidade com a biblioteca original.
    }

    public static void setBackground(String source) {
        // Mantido por compatibilidade com a biblioteca original.
    }

    public ArrayList<Shape> getShapes() {
        synchronized (shapes) {
            return new ArrayList<>(shapes);
        }
    }

    public ArrayList<Shape> getShapesInArea(int minX, int minY, int maxX, int maxY) {
        ArrayList<Shape> result = new ArrayList<>();
        for (Shape shape : getShapes()) {
            if (shape.getX() >= minX && shape.getX() <= maxX
                    && shape.getY() >= minY && shape.getY() <= maxY) {
                result.add(shape);
            }
        }
        return result;
    }

    public void show(Shape shape) {
        synchronized (shapes) {
            if (!shapes.contains(shape)) {
                shapes.add(shape);
            }
        }
    }

    public void hide(Shape shape) {
        synchronized (shapes) {
            shapes.remove(shape);
        }
    }

    public void repaint() {
        component.repaint();
    }

    public void saveToDisk(String fileName) {
        BufferedImage image = new BufferedImage(VIRTUAL_WIDTH, VIRTUAL_HEIGHT, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        paintVirtual(g);
        g.dispose();
        String extension = fileName.substring(fileName.lastIndexOf('.') + 1);
        try {
            ImageIO.write(image, extension, new File(fileName));
        } catch (IOException e) {
            System.err.println("Was unable to save the image to " + fileName);
        }
    }

    public void addKeyListener(KeyListener listener) {
        frame.addKeyListener(listener);
    }

    public void addMouseListener(MouseListener listener) {
        component.addMouseListener(listener);
    }

    public void addMouseMotionListener(MouseMotionListener listener) {
        component.addMouseMotionListener(listener);
    }

    /**
     * Desenha o jogo no espaço virtual (fundo branco + todas as formas).
     */
    private void paintVirtual(Graphics2D g) {
        g.setColor(java.awt.Color.WHITE);
        g.fillRect(0, 0, VIRTUAL_WIDTH, VIRTUAL_HEIGHT);
        g.setColor(java.awt.Color.BLACK);

        if (background != null) {
            g.drawImage(background, 0, 0, null);
        }

        for (Shape shape : getShapes()) {
            Graphics2D shapeGraphics = (Graphics2D) g.create();
            shape.paintShape(shapeGraphics);
            shapeGraphics.dispose();
        }
    }

    private class CanvasComponent extends JComponent {

        @Override
        public void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();

            int width = getWidth();
            int height = getHeight();

            // Barras pretas à volta, se o ecrã não for 16:9.
            g.setColor(java.awt.Color.BLACK);
            g.fillRect(0, 0, width, height);

            double newScale = Math.min((double) width / VIRTUAL_WIDTH, (double) height / VIRTUAL_HEIGHT);
            if (newScale <= 0) {
                g.dispose();
                return;
            }
            scale = newScale;
            offsetX = (width - VIRTUAL_WIDTH * newScale) / 2;
            offsetY = (height - VIRTUAL_HEIGHT * newScale) / 2;

            g.translate(offsetX, offsetY);
            g.scale(newScale, newScale);
            g.clipRect(0, 0, VIRTUAL_WIDTH, VIRTUAL_HEIGHT);
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            paintVirtual(g);
            g.dispose();

            // Em Linux evita que a imagem fique atrasada/aos solavancos.
            Toolkit.getDefaultToolkit().sync();
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(VIRTUAL_WIDTH / 2, VIRTUAL_HEIGHT / 2);
        }
    }
}
