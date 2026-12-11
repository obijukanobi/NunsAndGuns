package org.academiadecodigo.notsosimplegraphics.keyboard;

import org.academiadecodigo.notsosimplegraphics.graphics.Canvas;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Keyboard implements KeyListener {

    private final KeyboardHandler handler;
    private final List<KeyboardEvent> keyboardEventArrayList = new CopyOnWriteArrayList<>();

    public Keyboard(KeyboardHandler handler) {
        Canvas.getInstance().addKeyListener(this);
        this.handler = handler;
    }

    public void addEventListener(KeyboardEvent event) {
        keyboardEventArrayList.add(event);
    }

    public void removeEventListener(KeyboardEvent event) {
        keyboardEventArrayList.remove(event);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        dispatch(e, KeyboardEventType.KEY_PRESSED);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        dispatch(e, KeyboardEventType.KEY_RELEASED);
    }

    private void dispatch(KeyEvent e, KeyboardEventType type) {
        if (handler == null) {
            return;
        }
        for (KeyboardEvent event : keyboardEventArrayList) {
            if (event.getKeyboardEventType() == type && event.getKey() == e.getKeyCode()) {
                if (type == KeyboardEventType.KEY_PRESSED) {
                    handler.keyPressed(event);
                } else {
                    handler.keyReleased(event);
                }
            }
        }
    }
}
