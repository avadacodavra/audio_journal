package com.audiotjournal;

import java.sql.*;

public class DatabaseManager {
    private Connection connection;

    public DatabaseManager(String url, String user, String password) throws SQLException {
        this.connection = DriverManager.getConnection(url, user, password);
    }

    public void insertAudioEntry(AudioEntry entry) throws SQLException {
        String query = "INSERT INTO audio_entries (topic, description, audio_file) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setString(1, entry.getTopic());
            pstmt.setString(2, entry.getDescription());
            pstmt.setString(3, entry.getAudioFilePath());
            pstmt.executeUpdate();
        }
    }

    // Additional methods for updating, deleting, and retrieving entries...
}
