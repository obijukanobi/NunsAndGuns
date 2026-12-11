package org.academiadecodigo.notsosimplegraphics.pictures;

import org.academiadecodigo.notsosimplegraphics.graphics.Canvas;
import org.academiadecodigo.notsosimplegraphics.graphics.Color;
import org.academiadecodigo.notsosimplegraphics.graphics.Movable;
import org.academiadecodigo.notsosimplegraphics.graphics.Shape;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.net.URL;

/**
 * Imagem desenhada no ecrã. Reimplementação com o mesmo comportamento da
 * biblioteca notSoSimpleGraphics original.
 */
public class Picture implements Shape, Movable {

    private BufferedImage image;
    private String source;
    private double x;
    private double y;
    private double xGrow;
    private double yGrow;
    private double rotation;

    public Picture() {
    }

    public Picture(double x, double y, BufferedImage image) {
        this.x = x;
        this.y = y;
        this.image = image;
    }

    public Picture(double width, double height) {
        image = new BufferedImage((int) Math.round(width), (int) Math.round(height), BufferedImage.TYPE_INT_RGB);
    }

    public Picture(double x, double y, String source) {
        this.x = x;
        this.y = y;
        load(source);
    }

    public Picture(int[][] grayLevels) {
        image = new BufferedImage(grayLevels[0].length, grayLevels.length, BufferedImage.TYPE_INT_RGB);
        for (int i = 0; i < image.getWidth(); i++) {
            for (int j = 0; j < image.getHeight(); j++) {
                int gray = Math.max(0, Math.min(255, grayLevels[j][i]));
                image.setRGB(i, j, gray * 65793);
            }
        }
    }

    public BufferedImage getImage() {
        return image;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
    }

    public void load(String source) {
        this.source = source;
        try {
            if (source.startsWith("http://") || source.startsWith("https://")) {
                try (InputStream in = new URL(source).openStream()) {
                    image = ImageIO.read(in);
                }
                return;
            }
            URL url = getClass().getResource(source.startsWith("/") ? source : "/" + source);
            if (url != null) {
                try (InputStream in = url.openStream()) {
                    image = ImageIO.read(in);
                }
            } else {
                image = ImageIO.read(new File(source));
            }
        } catch (Exception e) {
            image = null;
            e.printStackTrace();
        }
    }

    @Override
    public int getX() {
        return (int) Math.round(x - xGrow);
    }

    @Override
    public int getY() {
        return (int) Math.round(y - yGrow);
    }

    public int getMaxX() {
        return getX() + getWidth();
    }

    public int getMaxY() {
        return getY() + getHeight();
    }

    @Override
    public int getWidth() {
        return (int) Math.round((image == null ? 0 : image.getWidth()) + 2 * xGrow);
    }

    @Override
    public int getHeight() {
        return (int) Math.round((image == null ? 0 : image.getHeight()) + 2 * yGrow);
    }

    public int pixels() {
        return image == null ? 0 : image.getWidth() * image.getHeight();
    }

    public int[][] getGrayLevels() {
        if (image == null) {
            return new int[0][0];
        }
        int[][] result = new int[image.getHeight()][image.getWidth()];
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                int rgb = image.getRGB(j, i);
                result[i][j] = (int) (0.2989 * ((rgb >> 16) & 255) + 0.5866 * ((rgb >> 8) & 255) + 0.1144 * (rgb & 255));
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "Picture[x=" + getX() + ",y=" + getY() + ",width=" + getWidth()
                + ",height=" + getHeight() + ",source=" + source + "]";
    }

    public Color getColorAt(int index) {
        if (image == null || index < 0 || index >= pixels()) {
            throw new IndexOutOfBoundsException("" + index);
        }
        return getColorAt(index % image.getWidth(), index / image.getWidth());
    }

    public void setColorAt(int index, Color color) {
        if (image == null || index < 0 || index >= pixels()) {
            throw new IndexOutOfBoundsException("" + index);
        }
        setColorAt(index % image.getWidth(), index / image.getWidth(), color);
    }

    public Color getColorAt(int px, int py) {
        checkBounds(px, py);
        int rgb = image.getRGB(px, py) & 0xFFFFFF;
        return new Color((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255);
    }

    public void setColorAt(int px, int py, Color color) {
        checkBounds(px, py);
        image.setRGB(px, py, (color.getRed() << 16) | (color.getGreen() << 8) | color.getBlue());
    }

    private void checkBounds(int px, int py) {
        if (image == null || px < 0 || px >= image.getWidth() || py < 0 || py >= image.getHeight()) {
            throw new IndexOutOfBoundsException("(" + px + "," + py + ")");
        }
    }

    @Override
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    /**
     * Define a rotação (em radianos) em torno do centro da imagem.
     */
    public void rotate(double angle) {
        rotation = angle;
    }

    @Override
    public void grow(double dx, double dy) {
        xGrow += dx;
        yGrow += dy;
    }

    public void scaleToFit(double width, double height) {
        xGrow = (width - image.getWidth()) / 2;
        yGrow = (height - image.getHeight()) / 2;
        x += xGrow;
        y += yGrow;
    }

    @Override
    public void draw() {
        Canvas.getInstance().show(this);
    }

    @Override
    public void delete() {
        Canvas.getInstance().hide(this);
    }

    @Override
    public void paintShape(Graphics2D g) {
        BufferedImage img = image;
        if (img == null || img.getWidth() <= 0 || img.getHeight() <= 0) {
            return;
        }
        // Mesma ordem de transformações da biblioteca original.
        g.scale((img.getWidth() + 2 * xGrow) / img.getWidth(), (img.getHeight() + 2 * yGrow) / img.getHeight());
        g.translate(getX(), getY());
        g.rotate(rotation, img.getWidth() / 2, img.getHeight() / 2);
        g.drawImage(img, 0, 0, null);
    }
}
