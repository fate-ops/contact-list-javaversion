import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    private int id;
    private String name;
    private String phone;
    private String email;

    public Contact(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    int getId() {
        return id;
    }

    void setName(String name) {
        this.name = name;
    }

    void setPhone(String phone) {
        this.phone = phone;
    }

    void setEmail(String email) {
        this.email = email;
    }

    String getName() {
        return name;
    }
    String getPhone() {
        return phone;
    }
    String getEmail() {
        return email;
    }


    void printContact() {
        System.out.println(id + " - " + name + " - " + phone + " - " + email);
    }
}


class ContactManager {
    private ArrayList<Contact> contacts = new ArrayList<>();
    private int nextId = 1;
    private Scanner sc = new Scanner(System.in);

    void addContact() {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Telefon: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        contacts.add(new Contact(nextId, name, phone, email));
        nextId++;

        System.out.println("Kontakt hinzugefügt.\n");
    }

    void listContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Keine Kontakte vorhanden.\n");
            return;
        }

        for (Contact c : contacts) {
            c.printContact();
        }
        System.out.println();
    }

    void editContact() {
        if (contacts.isEmpty()) {
            System.out.println("Keine Kontakte vorhanden.\n");
            return;
        }

        for (Contact c : contacts) {
            c.printContact();
        }

        System.out.print("Welche ID bearbeiten? ");
        int idChoice = sc.nextInt();
        sc.nextLine();

        for (Contact c : contacts) {
            if (c.getId() == idChoice) {

                System.out.print("Was bearbeiten? (n/p/e): ");
                char choice = sc.nextLine().charAt(0);

                if (choice == 'n') {
                    System.out.print("Neuer Name: ");
                    c.setName(sc.nextLine());
                } else if (choice == 'p') {
                    System.out.print("Neue Nummer: ");
                    c.setPhone(sc.nextLine());
                } else if (choice == 'e') {
                    System.out.print("Neue Email: ");
                    c.setEmail(sc.nextLine());
                } else {
                    System.out.println("Ungueltige Auswahl.");
                }

                System.out.println("Kontakt aktualisiert.\n");
                return;
            }
        }

        System.out.println("ID nicht gefunden.\n");
    }

    void deleteContact() {
        if (contacts.isEmpty()) {
            System.out.println("Keine Kontakte vorhanden.\n");
        }

        for (Contact c : contacts) {
            c.printContact();
        }

        System.out.println("Welche ID möchtest du löschen?");
        int idChoice = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getId() == idChoice) {
                contacts.remove(i);
                System.out.println("Kontakt gelöscht.\n");
                return;
            }
        }
        System.out.println("ID nicht gefunden.\n");
    }

    void searchContact() {
        if (contacts.isEmpty()) {
            System.out.println("Keine Kontakte vorhanden.\n");
            return;
        }

        System.out.print("Suche nach (n/p/e): ");
        char choice = sc.nextLine().charAt(0);

        System.out.print("Suchbegriff: ");
        String query = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Contact c : contacts) {
            if (choice == 'n' && c.getName().toLowerCase().contains(query)) {
                c.printContact();
                found = true;
            } else if (choice == 'p' && c.getPhone().contains(query)) {
                c.printContact();
                found = true;
            } else if (choice == 'e' && c.getEmail().toLowerCase().contains(query)) {
                c.printContact();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Kein Treffer gefunden.");
        }

        System.out.println();
    }
}


    public class Main {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();
        Scanner sc = new Scanner(System.in);
        char choice = 'x';

        while (choice != 'q') {
            System.out.println("(o) Kontakte anzeigen");
            System.out.println("(a) Kontakt hinzufügen");
            System.out.println("(e) Kontakte bearbeiten");
            System.out.println("(d) Kontakt löschen");
            System.out.println("(s) Kontakte suchen");
            System.out.println("(q) Beenden");
            System.out.println("Auswahl: ");

            choice = sc.nextLine().charAt(0);

            if (choice == 'o') {
                manager.listContacts();
                choice = 'x';
            } else if (choice == 'a') {
                manager.addContact();
                choice = 'x';
            } else if (choice == 'e') {
                manager.editContact();
                choice = 'x';
            } else if (choice == 'd') {
                manager.deleteContact();
                choice = 'x';
            } else if (choice == 's') {
                manager.searchContact();
                choice = 'x';
            }
        }
    }
}
