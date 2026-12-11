package org.academiadecodigo.notsosimplegraphics.mouse;

import org.academiadecodigo.notsosimplegraphics.graphics.Canvas;

import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Converte as coordenadas do rato no ecrã real para o espaço virtual
 * de 1920x1080 em que o jogo trabalha.
 */
public class Mouse implements MouseListener, MouseMotionListener {

    private final MouseHandler handler;
    private final List<MouseEventType> mouseEventArrayList = new CopyOnWriteArrayList<>();

    public Mouse(MouseHandler handler) {
        Canvas.getInstance().addMouseListener(this);
        Canvas.getInstance().addMouseMotionListener(this);
        this.handler = handler;
    }

    public void addEventListener(MouseEventType type) {
        mouseEventArrayList.add(type);
    }

    public void removeEventListener(MouseEventType type) {
        mouseEventArrayList.remove(type);
    }

    private void dispatch(java.awt.event.MouseEvent e, MouseEventType type) {
        if (handler == null || !mouseEventArrayList.contains(type)) {
            return;
        }
        double[] pos = Canvas.getInstance().toVirtual(e.getX(), e.getY());
        MouseEvent event = new MouseEvent(pos[0], pos[1], type);
        switch (type) {
            case MOUSE_CLICKED:
                handler.mouseClicked(event);
                break;
            case MOUSE_MOVED:
                handler.mouseMoved(event);
                break;
            case MOUSE_PRESSED:
                handler.mousePressed(event);
                break;
            case MOUSE_RELEASED:
                handler.mouseReleased(event);
                break;
            case MOUSE_DRAGGED:
                handler.mouseDragged(event);
                break;
        }
    }

    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        dispatch(e, MouseEventType.MOUSE_CLICKED);
    }

    @Override
    public void mouseMoved(java.awt.event.MouseEvent e) {
        dispatch(e, MouseEventType.MOUSE_MOVED);
    }

    @Override
    public void mousePressed(java.awt.event.MouseEvent e) {
        dispatch(e, MouseEventType.MOUSE_PRESSED);
    }

    @Override
    public void mouseReleased(java.awt.event.MouseEvent e) {
        dispatch(e, MouseEventType.MOUSE_RELEASED);
    }

    @Override
    public void mouseDragged(java.awt.event.MouseEvent e) {
        dispatch(e, MouseEventType.MOUSE_DRAGGED);
    }

    @Override
    public void mouseEntered(java.awt.event.MouseEvent e) {
    }

    @Override
    public void mouseExited(java.awt.event.MouseEvent e) {
    }
}
