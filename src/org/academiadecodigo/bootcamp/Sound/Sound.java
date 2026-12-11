package org.academiadecodigo.bootcamp.Sound;


import java.io.*;
import java.net.URL;

import javax.sound.sampled.*;

public class Sound {


    Clip clip;

    public Sound(String filePath) {


        URL soundURL = Sound.class.getResource("/" + filePath);

        try {
            if (soundURL == null) {
                File file = new File(filePath);
                soundURL = file.toURI().toURL();
            }

            // BufferedInputStream permite ao Java detetar o formato do ficheiro
            // também quando o som vem de dentro do .jar.
            AudioInputStream inputStream = AudioSystem.getAudioInputStream(
                    new BufferedInputStream(soundURL.openStream()));

            clip = AudioSystem.getClip();
            clip.open(inputStream);


        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException
                 | IllegalArgumentException e) {
            // Sem placa de som (ou ficheiro inválido) o jogo continua, só sem este som.
            System.err.println("Som indisponível: " + filePath + " (" + e.getMessage() + ")");
            clip = null;
        }
    }

    public void play() {
        if (clip == null) {
            return;
        }
        clip.stop();
        clip.flush();
        clip.setFramePosition(0);
        clip.start();
    }

    public void loop() {
        if (clip == null) {
            return;
        }
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop() {
        if (clip == null) {
            return;
        }
        clip.stop();
    }
}
