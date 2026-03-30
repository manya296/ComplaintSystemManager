package main;

import java.util.Scanner;
import service.UserService;
import service.ComplaintService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        ComplaintService complaintService = new ComplaintService();

        int currentUserId = -1;

        while (true) {

            // LOGIN / REGISTER MENU
            if (currentUserId == -1) {
                System.out.println("\n===== Complaint Management System =====");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Username: ");
                        String username = sc.nextLine();
                        System.out.print("Enter Password: ");
                        String password = sc.nextLine();
                        userService.registerUser(username, password);
                        break;

                    case 2:
                        System.out.print("Enter Username: ");
                        String user = sc.nextLine();
                        System.out.print("Enter Password: ");
                        String pass = sc.nextLine();

                        int loginId = userService.loginUser(user, pass);
                        if (loginId != -1) {
                            currentUserId = loginId;
                        }
                        break;

                    case 3:
                        System.exit(0);
                }
            }

            // AFTER LOGIN MENU
            else {
                System.out.println("\n===== Complaint Menu =====");
                System.out.println("1. Add Complaint");
                System.out.println("2. View My Complaints");
                System.out.println("3. Search Complaint");
                System.out.println("4. Delete Complaint");
                System.out.println("5. Update Complaint Status");
                System.out.println("6. View All Complaints");
                System.out.println("7. Logout");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Complaint Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Description: ");
                        String desc = sc.nextLine();
                        complaintService.addComplaint(currentUserId, title, desc);
                        break;

                    case 2:
                        complaintService.viewUserComplaints(currentUserId);
                        break;

                    case 3:
                        System.out.print("Enter Complaint ID: ");
                        int searchId = sc.nextInt();
                        complaintService.searchComplaint(searchId);
                        break;

                    case 4:
                        System.out.print("Enter Complaint ID to delete: ");
                        int deleteId = sc.nextInt();
                        complaintService.deleteComplaint(deleteId);
                        break;

                    case 5:
                        System.out.print("Enter Complaint ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter New Status: ");
                        String status = sc.nextLine();
                        complaintService.updateStatus(updateId, status);
                        break;

                    case 6:
                        complaintService.viewComplaints();
                        break;

                    case 7:
                        currentUserId = -1;
                        System.out.println("Logged out successfully.");
                        break;
                }
            }
        }
    }
}