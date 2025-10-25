package main;

import config.config;
import java.util.*;

public class users {
    
   public void admin() {
    Scanner sc = new Scanner(System.in);
    admin ad = new admin();

    boolean stayLoggedIn = true;

    while (stayLoggedIn) {
        System.out.println("\n=== ADMIN DASHBOARD ===");
        System.out.println("1. Manage Admin and Users");
        System.out.println("2. View Offers");
        System.out.println("3. Check Commissions");
        System.out.println("4. Log Out");
        System.out.print("Pick an option: ");

        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number (1–4).");
            sc.next();
            System.out.print("Pick an option: ");
        }

        int opt = sc.nextInt();

        switch (opt) {
            case 1:
                System.out.println("\n--- Manage Admin and Users ---");
                System.out.println("1. Register an Admin");
                System.out.println("2. Update User Status");
                System.out.println("3. Delete an Account");
                System.out.println("4. View Users");
                System.out.print("Select an option: ");

                while (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number (1–4).");
                    sc.next();
                    System.out.print("Select an option: ");
                }

                int option = sc.nextInt();

                switch (option) {
                    case 1:
                        ad.addAdmin();
                        break;
                    case 2:
                        ad.updateUser();
                        break;
                    case 3:
                        ad.deleteUser();
                        break;
                    case 4:
                        ad.viewUser();
                        break;
                    default:
                        System.out.println("Invalid option, try again.");
                }
                break;

            case 2:
                ad.viewOffers();
                break;

            case 3:
                ad.checkJobs();
                break;

            case 4:
                System.out.println("Logging out...");
                stayLoggedIn = false;
                break;

            default:
                System.out.println("Invalid option, please try again.");
                break;
        }
    }
}
}
