
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class NoteSyncServer {

    private static final int PORT = 5000;
    private static final Path FILE = Path.of("notes.txt");

    private static final Map<Integer, Note> notes =
            new LinkedHashMap<>();

    private static int nextId = 1;

    // Simple Note class inside the server
    static class Note {
        int id;
        String title;
        String content;

        Note(int id, String title, String content) {
            this.id = id;
            this.title = title;
            this.content = content;
        }
    }

    // Load notes when the server starts
    private static void loadNotes() {

        if (!Files.exists(FILE)) {
            return;
        }

        try {
            List<String> lines =
                    Files.readAllLines(FILE, StandardCharsets.UTF_8);

            for (String line : lines) {

                String[] parts = line.split("\t", -1);

                if (parts.length != 3) {
                    continue;
                }

                int id = Integer.parseInt(parts[0]);

                String title = new String(
                        Base64.getDecoder().decode(parts[1]),
                        StandardCharsets.UTF_8
                );

                String content = new String(
                        Base64.getDecoder().decode(parts[2]),
                        StandardCharsets.UTF_8
                );

                notes.put(id, new Note(id, title, content));

                nextId = Math.max(nextId, id + 1);
            }

            System.out.println("Loaded " + notes.size() + " saved notes.");

        } catch (Exception e) {
            System.out.println("Error loading notes: " + e.getMessage());
        }
    }

    // Save notes to a text file
    private static void saveNotes() throws IOException {

        List<String> lines = new ArrayList<>();

        for (Note note : notes.values()) {

            String title = Base64.getEncoder().encodeToString(
                    note.title.getBytes(StandardCharsets.UTF_8)
            );

            String content = Base64.getEncoder().encodeToString(
                    note.content.getBytes(StandardCharsets.UTF_8)
            );

            lines.add(note.id + "\t" + title + "\t" + content);
        }

        Files.write(FILE, lines, StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {

        loadNotes();

        System.out.println("==============================");
        System.out.println("       NoteSync Server");
        System.out.println("==============================");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server started successfully!");
            System.out.println("Listening on port: " + PORT);

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("Client connected: "
                        + socket.getInetAddress());

                try (
                    DataInputStream input = new DataInputStream(
                            socket.getInputStream());

                    DataOutputStream output = new DataOutputStream(
                            socket.getOutputStream())
                ) {

                    boolean running = true;

                    while (running) {

                        String command = input.readUTF();

                        switch (command) {

                            case "CREATE": {

                                String title = input.readUTF();
                                String content = input.readUTF();

                                Note note = new Note(
                                        nextId++, title, content);

                                notes.put(note.id, note);
                                saveNotes();

                                output.writeUTF(
                                        "SUCCESS: Note created! ID = "
                                                + note.id);
                                break;
                            }

                            case "VIEW": {

                                output.writeInt(notes.size());

                                for (Note note : notes.values()) {
                                    output.writeInt(note.id);
                                    output.writeUTF(note.title);
                                    output.writeUTF(note.content);
                                }
                                break;
                            }

                            case "READ": {

                                int id = input.readInt();
                                Note note = notes.get(id);

                                if (note == null) {
                                    output.writeUTF("ERROR: Note not found.");
                                } else {
                                    output.writeUTF("SUCCESS");
                                    output.writeUTF(note.title);
                                    output.writeUTF(note.content);
                                }
                                break;
                            }

                            case "UPDATE": {

                                int id = input.readInt();
                                String title = input.readUTF();
                                String content = input.readUTF();

                                Note note = notes.get(id);

                                if (note == null) {
                                    output.writeUTF("ERROR: Note not found.");
                                } else {
                                    note.title = title;
                                    note.content = content;

                                    saveNotes();

                                    output.writeUTF(
                                            "SUCCESS: Note updated.");
                                }
                                break;
                            }

                            case "DELETE": {

                                int id = input.readInt();

                                if (notes.remove(id) == null) {
                                    output.writeUTF("ERROR: Note not found.");
                                } else {
                                    saveNotes();
                                    output.writeUTF(
                                            "SUCCESS: Note deleted.");
                                }
                                break;
                            }

                            case "EXIT": {

                                output.writeUTF("Disconnected from server.");
                                running = false;
                                break;
                            }

                            default:
                                output.writeUTF("ERROR: Invalid command.");
                        }

                        output.flush();
                    }

                } catch (EOFException e) {
                    System.out.println("Client disconnected.");
                } catch (IOException e) {
                    System.out.println("Client connection error: "
                            + e.getMessage());
                }

                socket.close();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
