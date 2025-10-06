package com.audiotjournal;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class AudioEntry {
    private String topic;
    private String description;
    private String audioFilePath;

    // Constructor
    public AudioEntry(String topic, String description, String audioFilePath) {
        this.topic = topic;
        this.description = description;
        this.audioFilePath = audioFilePath;
    }

    // Getters for topic, description, and audioFilePath
    public String getTopic() {
        return topic;
    }

    public String getDescription() {
        return description;
    }

    public String getAudioFilePath() {
        return audioFilePath;
    }

    // Method to record audio
    public void recordAudio() {
        AudioFormat format = new AudioFormat(44100, 16, 2, true, false);
        try {
            DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
            TargetDataLine line = (TargetDataLine) AudioSystem.getLine(info);
            line.open(format);
            line.start();

            File audioFile = new File(audioFilePath);
            AudioInputStream audioInputStream = new AudioInputStream(line);
            System.out.println("Recording... Press Enter to stop.");
            
            Thread recordingThread = new Thread(() -> {
                try {
                    line.start();
                    AudioSystem.write(audioInputStream, AudioFileFormat.Type.WAVE, audioFile);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            recordingThread.start();
            
            // Wait for user input to stop recording
            new Scanner(System.in).nextLine();
            line.stop();
            line.close();
            System.out.println("Recording stopped. Audio saved to " + audioFilePath);
        } catch (LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}
