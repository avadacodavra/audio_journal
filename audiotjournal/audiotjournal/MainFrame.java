package com.audiotjournal;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.sql.SQLException;

public class MainFrame extends JFrame {
    private JTextField topicField;
    private JTextArea descriptionArea;
    private JButton createButton;
    private JButton playButton;
    
    // Reference to DatabaseManager
    private DatabaseManager dbManager;

    // Define the directory to save audio files
    private final String audioDirectory = "C:\\Users\\warri\\OneDrive\\Desktop\\audio_files"; // Change this to your actual path

    public MainFrame() {
        setTitle("Audio Journal");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Database connection parameters
        String url = "jdbc:mysql://localhost:3306/audio_journal";
        String user = "root";
        String password = "seq@2005#Akri";
        
        // Initialize DatabaseManager
        try {
            dbManager = new DatabaseManager(url, user, password);
            System.out.println("Connected to the database successfully!");
        } catch (SQLException e) {
            System.out.println("Failed to connect to the database: " + e.getMessage());
        }

        topicField = new JTextField(20);
        descriptionArea = new JTextArea(5, 20);
        createButton = new JButton("Create Entry");
        playButton = new JButton("Play Audio");

        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get user input and create audio entry
                String topic = topicField.getText();
                String description = descriptionArea.getText();
                String audioFilePath = audioDirectory + topic + ".wav"; // Adjust as necessary

                AudioEntry entry = new AudioEntry(topic, description, audioFilePath);
                entry.recordAudio();

                // Save entry to the database
                try {
                    dbManager.insertAudioEntry(entry);
                    System.out.println("Entry saved to database!");
                } catch (SQLException ex) {
                    System.out.println("Error saving entry: " + ex.getMessage());
                }
            }
        });

        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Play audio entry
                String audioFilePath = audioDirectory + topicField.getText() + ".wav"; // Adjust as necessary
                File audioFile = new File(audioFilePath);
                
                if (audioFile.exists()) {
                    AudioPlayer player = new AudioPlayer();
                    player.playAudio(audioFilePath);
                } else {
                    System.out.println("Audio file not found: " + audioFilePath);
                }
            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Topic:"));
        panel.add(topicField);
        panel.add(new JLabel("Description:"));
        panel.add(descriptionArea);
        panel.add(createButton);
        panel.add(playButton);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
