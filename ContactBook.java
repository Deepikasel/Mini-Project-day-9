import java.io.*;
import java.util.*;

public class ContactBook {
    private static final String FILE_NAME = "contacts.txt";

    // Add a new contact
    public static void addContact(String name, String phone, String email) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(name + "," + phone + "," + email);
            bw.newLine();
            System.out.println("✅ Contact saved successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error saving contact: " + e.getMessage());
        }
    }

    // View all contacts
    public static void viewContacts() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n📖 Contact List:");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Name: " + data[0] + " | Phone: " + data[1] + " | Email: " + data[2]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("⚠ No contacts found. Add some first!");
        } catch (IOException e) {
            System.out.println("❌ Error reading contacts: " + e.getMessage());
        }
    }

    // Search a contact by name
    public static void searchContact(String name) {
        boolean found = false;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equalsIgnoreCase(name)) {
                    System.out.println("🔎 Found Contact → Name: " + data[0] + ", Phone: " + data[1] + ", Email: " + data[2]);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("⚠ Contact not found!");
            }
        } catch (FileNotFoundException e) {
            System.out.println("⚠ No contacts found. Add some first!");
        } catch (IOException e) {
            System.out.println("❌ Error searching contact: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n📌 Contact Book Menu");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Exit");
            System.out.print("👉 Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    addContact(name, phone, email);
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    System.out.print("Enter Name to Search: ");
                    String searchName = sc.nextLine();
                    searchContact(searchName);
                    break;

                case 4:
                    System.out.println("👋 Exiting Contact Book...");
                    break;

                default:
                    System.out.println("⚠ Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
