package com.javaProject;
import java.util.*;

public class RailwayReservationSystem {

    static Scanner sc = new Scanner(System.in);

    static HashMap<String, User> users =
            new HashMap<>();

    static ArrayList<Reservation> reservations =
            new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== RAILWAY RESERVATION SYSTEM =====");

            System.out.println("1. User Registration");
            System.out.println("2. User Login");
            System.out.println("3. Add Records");
            System.out.println("4. Update Records");
            System.out.println("5. View Reports");
            System.out.println("6. Admin Operations");
            System.out.println("7. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerUser();
                    break;

                case 2:
                    loginUser();
                    break;

                case 3:
                    addRecord();
                    break;

                case 4:
                    updateRecord();
                    break;

                case 5:
                    viewReports();
                    break;

                case 6:
                    adminOperations();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }



    static void registerUser() {

        sc.nextLine();

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        users.put(username,
                new User(username, password));

        System.out.println("Registration Successful!");
    }

   

    static void loginUser() {

        sc.nextLine();

        System.out.print("Enter Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Password : ");
        String password = sc.nextLine();

        if (users.containsKey(username)
                && users.get(username)
                .password.equals(password)) {

            System.out.println("Login Successful!");

        } else {

            System.out.println("Invalid Credentials!");
        }
    }



    static void addRecord() {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Passenger Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Contact Number : ");
        String contact = sc.nextLine();

        System.out.print("Enter Train Name : ");
        String train = sc.nextLine();

        System.out.print("Enter Source : ");
        String source = sc.nextLine();

        System.out.print("Enter Destination : ");
        String destination = sc.nextLine();

        Reservation r = new Reservation(
                id,
                name,
                contact,
                train,
                source,
                destination,
                "Confirmed"
        );

        reservations.add(r);

        System.out.println("Record Added Successfully!");
    }


    static void updateRecord() {

        System.out.print("Enter Reservation ID : ");

        int id = sc.nextInt();

        sc.nextLine();

        for (Reservation r : reservations) {

            if (r.id == id) {

                System.out.print("Enter New Name : ");
                r.passengerName = sc.nextLine();

                System.out.print("Enter New Contact : ");
                r.contactNumber = sc.nextLine();

                System.out.println("Record Updated!");

                return;
            }
        }

        System.out.println("Record Not Found!");
    }

  

    static void viewReports() {

        if (reservations.isEmpty()) {

            System.out.println("No Records Found!");
            return;
        }

        for (Reservation r : reservations) {

            System.out.println(r);

            System.out.println("----------------------");
        }
    }



    static void adminOperations() {

        sc.nextLine();

        System.out.print("Enter Admin Username : ");
        String username = sc.nextLine();

        System.out.print("Enter Admin Password : ");
        String password = sc.nextLine();

        if (username.equals("admin")
                && password.equals("admin123")) {

            System.out.println("\n===== ADMIN PANEL =====");

            System.out.println("Total Users : "
                    + users.size());

            System.out.println("Total Records : "
                    + reservations.size());

        } else {

            System.out.println("Invalid Admin Credentials!");
        }
    }
}
