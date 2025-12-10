import entity.Contact;
import service.ContactManager;

import java.util.Scanner;

public class Menu {
    ContactManager contactManager = new ContactManager();

    Scanner inI = new Scanner(System.in);
    Scanner inS = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("""
                    Choose your access level: 
                    1. In-Memory
                    2. Data Base
                    3. Exit                
                    """);
            int choice = inI.nextInt();
//            true value =  data base access
//            false value = memory access
            boolean flag = false;
            String mode = "";
            if (choice == 1) {
                mode = "In-Memory";
            } else if (choice == 2) {
                mode = "Data Base";
                flag = true;
            } else if (choice == 3) {
                return;
            } else {
                System.out.println("Invalid input!!");
                continue;
            }

            System.out.println("You are in " + mode + " mode.");
            while (true) {
                int back = 0;
                System.out.println("""
                        Choose action:
                        1.Add contact 
                        2.Back               
                        """);
                switch (inI.nextInt()) {
                    case 1 -> handleAddContact(flag);
                    case 2 -> back = 1;
                    default -> System.out.println("Invalid input");
                }
                if (back == 1) {
                    break;
                }
            }
        }
    }

    private void handleAddContact(boolean flag) {
        System.out.println("Enter the name your contact: ");
        String name = inS.nextLine();
        System.out.println("Enter the number of your contact: ");
        String number = inS.nextLine();
        try {
            if (number.length() != 11) {
                throw new Exception();
            }
        } catch (Exception e) {
            System.err.println("Your contact number should have the exact length of 11.");
            return;
        }
        try {
            Integer.parseInt(number);
        } catch (NumberFormatException e) {
            System.err.println("Your contact number should contain just numbers.");
            return;
        }
        Contact contact = new Contact(name, number);
        if (contactManager.addContact(contact, flag)) {
            System.out.println("Added successfully");
        } else {
            System.out.println("Some thing went wrong.");
        }
    }
}
