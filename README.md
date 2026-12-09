# NoteSync – TCP-Based Client-Server Notes Management System

A Java-based client-server notes management application developed using TCP socket programming. The project demonstrates communication between two independent Java programs, where the client sends requests and the server processes and manages notes through a centralized storage system.

---

## 1. Project Overview

NoteSync is a client-server application designed to demonstrate the practical implementation of Computer Networks concepts using Java Socket Programming.

The application allows users to create, view, read, update and delete notes through a client-side menu. The client communicates with the server using TCP sockets, while the server handles the requested operations and maintains the notes.

The system uses a text file (`notes.txt`) for persistent storage, ensuring that saved notes remain available even after the server is restarted.

## 2. Project Objectives

- To understand the implementation of client-server architecture.
- To establish communication between two Java applications using TCP sockets.
- To understand the use of IP addresses and port numbers.
- To implement reliable data exchange using Java input and output streams.
- To perform CRUD operations through client-server communication.
- To implement file-based persistent storage.
- To understand request-response communication in network applications.

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Socket Programming | Client-server communication |
| TCP Protocol | Reliable data transmission |
| ServerSocket | Accepting client connections |
| Socket | Establishing client connection |
| DataInputStream | Receiving data |
| DataOutputStream | Sending data |
| LinkedHashMap | Maintaining note records |
| File Handling | Persistent storage using notes.txt |
| Eclipse IDE | Development environment |

## 4. System Architecture

NoteSync follows a two-tier client-server architecture.

**Client Side:** The client handles user interaction, displays the menu, accepts user input and sends commands to the server.

**Server Side:** The server listens on port 5000, accepts client connections, processes commands and manages the note records.

**Storage:** The server maintains notes in memory using a LinkedHashMap and saves changes to `notes.txt`.

The client does not directly access the storage file. All storage operations are handled by the server.

## 5. Features

### Create Note
Allows users to create a new note by entering a title and content. Each note is assigned a unique ID.

### View All Notes
Displays the list of saved notes along with their IDs and details.

### Read Note
Allows users to retrieve a particular note using its unique ID.

### Update Note
Allows users to modify the title and content of an existing note.

### Delete Note
Removes a selected note from the server's records.

### Persistent Storage
Notes are saved in `notes.txt`. The server loads previously saved notes when it starts, allowing data to remain available across restarts.

## 6. Working Process

1. The server starts and loads previously saved notes from `notes.txt`.
2. The server creates a ServerSocket on port 5000.
3. The client connects to the server using `localhost` and port 5000.
4. The server accepts the incoming connection using `accept()`.
5. Input and output streams are established for communication.
6. The client displays the menu and accepts the user's choice.
7. The client sends the selected command and required data to the server.
8. The server processes the request and performs the required operation.
9. For create, update and delete operations, the server saves the changes to `notes.txt`.
10. The server sends a response to the client, and the client displays the result.

## 7. Communication Mechanism

The project uses TCP (Transmission Control Protocol) for communication between the client and server.

The following Java classes and methods are used:

- `ServerSocket()` – Creates a server socket on port 5000.
- `accept()` – Waits for and accepts an incoming client connection.
- `Socket()` – Establishes a connection between the client and server.
- `writeUTF()` – Sends string data through the output stream.
- `readUTF()` – Receives string data through the input stream.
- `writeInt()` – Sends integer values.
- `readInt()` – Receives integer values.
- `close()` – Closes the socket connection.

The client and server exchange commands and responses using DataInputStream and DataOutputStream.

## 8. Project Structure

```text
NoteSync/
│
├── NoteSyncClient.java
│
├── NoteSyncServer.java
│
├── README.md
│
└── notes.txt
```

**Note:** `notes.txt` is generated and maintained by the server when notes are saved. It may not exist before the first save operation.

## 9. How to Run the Project

### Prerequisites

- Java Development Kit (JDK 11 or later)
- Eclipse IDE or any Java-compatible IDE
- Two terminal windows or separate Eclipse run consoles

### Step 1: Clone the Repository

```bash
git clone https://github.com/nidhis-cloud/NoteSync.git
```

### Step 2: Navigate to the Project Folder

```bash
cd NoteSync
```

### Step 3: Compile the Java Files

```bash
javac NoteSyncServer.java NoteSyncClient.java
```

### Step 4: Start the Server

Open the first terminal and execute:

```bash
java NoteSyncServer
```

The server starts listening on port 5000.

### Step 5: Start the Client

Open a second terminal in the same project directory and execute:

```bash
java NoteSyncClient
```

The client connects to the server using `localhost:5000`.

### Step 6: Perform Note Operations

Use the displayed menu to create, view, read, update or delete notes.

## 10. Sample Menu

```text
========== NoteSync ==========
1. Create Note
2. View All Notes
3. Read Note
4. Update Note
5. Delete Note
6. Exit
==============================
Enter your choice:
```

## 11. Data Persistence

The project uses file handling to maintain notes even after the application is restarted.

The server stores note IDs, titles and content in `notes.txt`. Title and content values are Base64-encoded before being written to the file and decoded when notes are loaded.

This allows the application to restore previously saved notes when the server starts again.

## 12. Limitations

- The current implementation handles one client connection at a time.
- The application uses localhost for its current demonstration.
- Data is stored in a text file rather than a database.
- User authentication and authorization are not implemented.
- Base64 encoding is used for data representation and is not encryption.

## 13. Future Enhancements

- Implement multithreading to support multiple simultaneous clients.
- Integrate a database such as MySQL for structured storage.
- Introduce user authentication and access control.
- Develop a graphical user interface for improved usability.
- Enable communication between computers over a network.
- Introduce secure communication mechanisms.

## 14. Learning Outcomes

Through this project, we gained practical experience in:

- Understanding TCP client-server communication.
- Implementing Java socket programming.
- Working with ServerSocket and Socket classes.
- Using input and output streams for data transmission.
- Understanding port numbers and connection establishment.
- Implementing CRUD operations over a network connection.
- Managing persistent data using file handling.

## 15. Conclusion

NoteSync demonstrates the practical application of Computer Networks concepts through a Java-based client-server architecture. It provides a simple notes management system while demonstrating TCP communication, socket programming, stream-based data exchange and persistent file storage.

The project helped us understand how independent applications communicate over a network and how a centralized server can process client requests and manage application data.

---

**Developed as an academic project to demonstrate Computer Networks and Java Socket Programming.**
