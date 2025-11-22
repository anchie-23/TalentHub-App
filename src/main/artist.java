package main;

import config.config;
import java.util.*;

public class artist {

    config con = new config();
    Scanner sc = new Scanner(System.in);

    public void artistMenu(int artistID) {
        boolean loop = true;

        while (loop) {
            System.out.println("\n=== ARTIST DASHBOARD ===");
            System.out.println("1. View Available Talents");
            System.out.println("2. Send an Offer");
            System.out.println("3. Check My Offers");
            System.out.println("4. Update Portfolio");
            System.out.println("5. View Status of My Jobs");
            System.out.println("6. Logout");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewAvailableTalents();
                    break;

                case 2:
                    sendOffer(artistID);
                    break;

                case 3:
                    viewIncomingOffers(artistID);
                    break;

                case 4:
                    updatePortfolio(artistID);
                    break;

                case 5:
                    viewMyAcceptedJobs(artistID);
                    break;

                case 6:
                    loop = false;
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid input.");
            }
        }
    }

    // 1. View Talents
    public void viewAvailableTalents() {
        System.out.println("\n=== AVAILABLE TALENTS ===");
        String q = "SELECT * FROM Talents WHERE status = 'Pending'";
        String[] headers = {"Talent ID", "Recruiter ID", "Job", "Description", "Price", "Date", "Status"};
        String[] columns = {"talentID", "recruiterID", "job", "description", "price", "date", "status"};
        con.viewRecords(q, headers, columns);
    }

    // 2. Send Offer
    public void sendOffer(int artistID) {
        System.out.print("Enter Talent ID: ");
        int talentID = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Your Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        String sql = "INSERT INTO Offers (talentID, artistID, price, status) VALUES (?, ?, ?, 'Pending')";
        con.addRecord(sql, talentID, artistID, price);

        System.out.println("Offer submitted successfully!");
    }

    // 3. View Offers Received
    public void viewIncomingOffers(int artistID) {
        System.out.println("\n=== MY OFFERS ===");
        String q = "SELECT * FROM Offers WHERE artistID = " + artistID;
        String[] headers = {"Offer ID", "Talent ID", "Artist ID", "Price", "Status"};
        String[] columns = {"offerID", "talentID", "artistID", "price", "status"};
        con.viewRecords(q, headers, columns);
    }

    // 4. Update Portfolio
    public void updatePortfolio(int artistID) {
        System.out.print("Enter new portfolio link: ");
        String link = sc.nextLine();

        String sql = "UPDATE Users SET portfolio = ? WHERE userID = ?";
        con.updateRecord(sql, link, artistID);

        System.out.println("Portfolio updated!");
    }

    // 5. View Jobs that were accepted
    public void viewMyAcceptedJobs(int artistID) {
        System.out.println("\n=== ACCEPTED JOBS ===");

        String q = "SELECT j.jobID, j.title, j.description, j.price, o.status " +
                   "FROM Job j JOIN Offers o ON j.talentID = o.talentID " +
                   "WHERE o.artistID = " + artistID + " AND o.status = 'Accepted'";

        String[] headers = {"Job ID", "Title", "Description", "Price", "Status"};
        String[] columns = {"jobID", "title", "description", "price", "status"};

        con.viewRecords(q, headers, columns);
    }
}