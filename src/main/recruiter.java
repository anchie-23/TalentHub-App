package main;

import config.config;
import java.util.*;

public class recruiter {

    config con = new config();
    Scanner sc = new Scanner(System.in);

    public void recruiterMenu(int recruiterID) {
        boolean loop = true;

        while (loop) {
            System.out.println("\n=== RECRUITER DASHBOARD ===");
            System.out.println("1. Post a Talent");
            System.out.println("2. View My Talent Posts");
            System.out.println("3. Edit a Talent Post");
            System.out.println("4. Delete a Talent Post");
            System.out.println("5. View Offers From Artists");
            System.out.println("6. Approve/Reject Offer");
            System.out.println("7. Logout");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    postTalent(recruiterID);
                    break;

                case 2:
                    viewMyTalents(recruiterID);
                    break;

                case 3:
                    editTalent(recruiterID);
                    break;

                case 4:
                    deleteTalent(recruiterID);
                    break;

                case 5:
                    viewOffersForMyTalents(recruiterID);
                    break;

                case 6:
                    approveOrRejectOffer();
                    break;

                case 7:
                    loop = false;
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    // 1. Post Talent
    public void postTalent(int recruiterID) {
        System.out.print("Enter Job Title: ");
        String job = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        String sql = "INSERT INTO Talents (recruiterID, job, description, price, date, status) VALUES (?, ?, ?, ?, ?, 'Pending')";
        con.addRecord(sql, recruiterID, job, description, price, date);

        System.out.println("Talent posted!");
    }

    // 2. View Talents
    public void viewMyTalents(int recruiterID) {
        System.out.println("\n=== MY TALENT POSTS ===");

        String q = "SELECT * FROM Talents WHERE recruiterID = " + recruiterID;

        String[] headers = {"Talent ID", "Job", "Description", "Price", "Date", "Status"};
        String[] columns = {"talentID", "job", "description", "price", "date", "status"};

        con.viewRecords(q, headers, columns);
    }

    // 3. Edit Talent
    public void editTalent(int recruiterID) {
        System.out.print("Enter Talent ID to Edit: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Insert New Description: ");
        String desc = sc.nextLine();

        String sql = "UPDATE Talents SET description = ? WHERE talentID = ? AND recruiterID = ?";
        con.updateRecord(sql, desc, id, recruiterID);

        System.out.println("Talent updated!");
    }

    // 4. Delete Talent
    public void deleteTalent(int recruiterID) {
        System.out.print("Enter Talent ID to Delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM Talents WHERE talentID = ? AND recruiterID = ?";
        con.updateRecord(sql, id, recruiterID);

        System.out.println("Talent deleted.");
    }

    // 5. View Offers
    public void viewOffersForMyTalents(int recruiterID) {
        System.out.println("\n=== OFFERS FOR MY TALENT POSTS ===");

        String q = "SELECT o.offerID, o.talentID, o.artistID, o.price, o.status " +
                   "FROM Offers o JOIN Talents t ON o.talentID = t.talentID " +
                   "WHERE t.recruiterID = " + recruiterID;

        String[] headers = {"Offer ID", "Talent ID", "Artist ID", "Price", "Status"};
        String[] columns = {"offerID", "talentID", "artistID", "price", "status"};

        con.viewRecords(q, headers, columns);
    }

    // 6. Approve/Reject Offers
    public void approveOrRejectOffer() {
        System.out.print("Enter Offer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Approve (1) / Reject (2): ");
        int opt = sc.nextInt();
        sc.nextLine();

        String status = (opt == 1) ? "Accepted" : "Rejected";

        String sql = "UPDATE Offers SET status = ? WHERE offerID = ?";
        con.updateRecord(sql, status, id);

        System.out.println("Offer updated!");
    }
}
