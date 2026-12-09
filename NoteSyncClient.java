
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class NoteSyncClient {

    private static final String SERVER_IP = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {

        try (
            Socket socket = new Socket(SERVER_IP, PORT);

            DataInputStream input = new DataInputStream(
                    socket.getInputStream());

            DataOutputStream output = new DataOutputStream(
                    socket.getOutputStream());

            Scanner scanner = new Scanner(System.in)
        ) {

            System.out.println("==============================");
            System.out.println("       Welcome to NoteSync");
            System.out.println("==============================");

            boolean running = true;

            while (running) {

                System.out.println("\n========== NOTESYNC MENU ==========");
                System.out.println("1. Create Note");
                System.out.println("2. View All Notes");
                System.out.println("3. Read Note");
                System.out.println("4. Update Note");
                System.out.println("5. Delete Note");
                System.out.println("6. Exit");
                System.out.println("===================================");

                System.out.print("Enter your choice: ");

                String choice = scanner.nextLine();

                switch (choice) {

                    case "1": {

                        System.out.print("Enter note title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter note content: ");
                        String content = scanner.nextLine();

                        output.writeUTF("CREATE");
                        output.writeUTF(title);
                        output.writeUTF(content);
                        output.flush();

                        System.out.println(input.readUTF());
                        break;
                    }

                    case "2": {

                        output.writeUTF("VIEW");
                        output.flush();

                        int count = input.readInt();

                        if (count == 0) {
                            System.out.println("No notes available.");
                        } else {

                            System.out.println("\n------ SAVED NOTES ------");

                            for (int i = 0; i < count; i++) {

                                int id = input.readInt();
                                String title = input.readUTF();
                                String content = input.readUTF();

                                System.out.println("\nNote ID: " + id);
                                System.out.println("Title: " + title);
                                System.out.println("Content: " + content);
                                System.out.println("-------------------------");
                            }
                        }
                        break;
                    }

                    case "3": {

                        System.out.print("Enter note ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        output.writeUTF("READ");
                        output.writeInt(id);
                        output.flush();

                        String response = input.readUTF();

                        if (response.equals("SUCCESS")) {
                            System.out.println("Title: " + input.readUTF());
                            System.out.println("Content: " + input.readUTF());
                        } else {
                            System.out.println(response);
                        }
                        break;
                    }

                    case "4": {

                        System.out.print("Enter note ID to update: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter new title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter new content: ");
                        String content = scanner.nextLine();

                        output.writeUTF("UPDATE");
                        output.writeInt(id);
                        output.writeUTF(title);
                        output.writeUTF(content);
                        output.flush();

                        System.out.println(input.readUTF());
                        break;
                    }

                    case "5": {

                        System.out.print("Enter note ID to delete: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        output.writeUTF("DELETE");
                        output.writeInt(id);
                        output.flush();

                        System.out.println(input.readUTF());
                        break;
                    }

                    case "6": {

                        output.writeUTF("EXIT");
                        output.flush();

                        System.out.println(input.readUTF());
                        running = false;
                        break;
                    }

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid numeric ID.");
        } catch (IOException e) {
            System.out.println(
                    "Could not connect to NoteSync Server: "
                            + e.getMessage());
        }
    }
}
