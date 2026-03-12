import java.util.*;

class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

class Review {
    String city;
    String places;
    String hotel;
    String food;
    String experience;

    Review(String city, String places, String hotel, String food, String experience) {
        this.city = city;
        this.places = places;
        this.hotel = hotel;
        this.food = food;
        this.experience = experience;
    }

    void displayReview() {
        System.out.println("\n---------------------------------");
        System.out.println("City: " + city);
        System.out.println("Tourist Places: " + places);
        System.out.println("Hotel Stayed: " + hotel);
        System.out.println("Food Tried: " + food);
        System.out.println("Experience: " + experience);
        System.out.println("---------------------------------");
    }
}

public class TravelReviewSystem {

    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Review> reviews = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static boolean isLoggedIn = false;

    public static void main(String[] args) {

        while (true) {

            if (!isLoggedIn) {
                System.out.println("\n==== Travel Review System ====");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");

                String input = sc.nextLine();
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        register();
                        break;
                    case 2:
                        login();
                        break;
                    case 3:
                        System.out.println("Thank you for using the system!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            } else {
                userMenu();
            }
        }
    }

    static void register() {
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        // Prevent duplicate usernames
        for (User u : users) {
            if (u.username.equals(username)) {
                System.out.println("Username already exists! Please login.");
                return;
            }
        }

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        users.add(new User(username, password));
        System.out.println("Registration Successful! Please login now.");
    }

    static void login() {
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        for (User u : users) {
            if (u.username.equals(username) && u.password.equals(password)) {
                System.out.println("Login Successful!");
                isLoggedIn = true;
                return;
            }
        }

        System.out.println("Invalid Credentials!");
    }

    static void userMenu() {
        System.out.println("\n1. Give Review");
        System.out.println("2. View Reviews");
        System.out.println("3. Logout");
        System.out.print("Enter choice: ");

        String input = sc.nextLine();
        int choice = Integer.parseInt(input);

        switch (choice) {
            case 1:
                giveReview();
                break;
            case 2:
                viewReviews();
                break;
            case 3:
                System.out.println("Logged out successfully!");
                isLoggedIn = false;
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    static void giveReview() {
        System.out.println("\n--- Add a Review ---");

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        System.out.print("Tourist Places Visited: ");
        String places = sc.nextLine();

        System.out.print("Hotel Stayed: ");
        String hotel = sc.nextLine();

        System.out.print("Food Tried: ");
        String food = sc.nextLine();

        System.out.print("Your Experience: ");
        String experience = sc.nextLine();

        reviews.add(new Review(city, places, hotel, food, experience));

        System.out.println("Review Submitted Successfully!");
    }

    static void viewReviews() {
        if (reviews.isEmpty()) {
            System.out.println("No reviews available yet.");
            return;
        }

        System.out.println("\n==== Traveller Reviews ====");
        for (Review r : reviews) {
            r.displayReview();
        }
    }
}