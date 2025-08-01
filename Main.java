import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n== Emergency Alert System ==");
            System.out.println("1. Send Emergency Alert");
            System.out.println("2. Add Emergency Contact");
            System.out.println("3. View Contacts");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Location: ");
                    String location = sc.nextLine();
                    System.out.print("Enter Message: ");
                    String message = sc.nextLine();
                    Alert.sendAlert(location, message);
                    break;
                case 2:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Relation: ");
                    String relation = sc.nextLine();
                    Contact.addContact(name, phone, relation);
                    break;
                case 3:
                    Contact.viewContacts();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid input.");
            }

        } while (choice != 0);
        sc.close();
    }
}