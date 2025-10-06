# 🎙️ Audio Journal System

The **Audio Journal System** is a Java-based desktop application that allows users to record, store, and manage personal audio notes. Built with **Java Swing**, **Java Sound API**, and **MySQL**, it offers an intuitive interface for creating, playing, updating, and deleting audio entries.

---

## Features

- 🎧 **Create Audio Entry**  
  Record new audio entries with a topic and description.

- ▶️ **Play Audio Entry**  
  View and play stored recordings with play, pause, and stop controls.

- ✏️ **Update Audio Entry**  
  Modify the topic, description, or re-record the audio file.

- 🗑️ **Delete Audio Entry**  
  Remove unwanted entries with confirmation prompts.

- 💾 **Database Integration**  
  Stores entry details and audio file paths in a MySQL database.

---

## Tech Stack

- **Language:** Java  
- **GUI Framework:** Java Swing  
- **Audio Handling:** Java Sound API  
- **Database:** MySQL  
- **IDE:** Eclipse

---

## 🧩 Project Structure
```
AudioJournal/
│
├── src/
│ ├── AudioEntry.java # Model class for entries
│ ├── DatabaseManager.java # Manages DB connections & queries
│ ├── AudioRecorder.java # Handles recording functionality
│ ├── AudioPlayer.java # Handles playback functionality
│ └── AudioJournalUI.java # Main Swing UI
│
├── resources/
│ └── audio/ # Folder where .wav files are stored
│
└── README.md
```

---

## ⚙️ Setup Instructions

### 1. Clone the Repository
```bash
git clone https://github.com/avadacodavra/audio_journal.git
cd AudioJournal
```

### 2. Database Setup

Open MySQL and create the database:
```
CREATE DATABASE audio_journal;
USE audio_journal;

CREATE TABLE entries (
    id INT AUTO_INCREMENT PRIMARY KEY,
    topic VARCHAR(255),
    description TEXT,
    audio_file VARCHAR(500)
);
```

### 3. Configure Database Connection

In DatabaseManager.java, update your credentials:
```
private static final String JDBC_URL = "jdbc:mysql://localhost:3306/audio_journal";
private static final String USER = "root";
private static final String PASSWORD = "your-password";
```
### 4. Add MySQL Connector

Download the MySQL Connector/J (mysql-connector-j-x.x.x.jar)

Add it to your Eclipse project via
Right Click Project → Build Path → Configure Build Path → Add External JARs

### 5. Run the Project

Run AudioJournalUI.java and start recording your first entry!


