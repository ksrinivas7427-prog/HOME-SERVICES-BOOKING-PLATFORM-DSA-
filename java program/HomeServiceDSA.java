import java.util.*;

/* =========================
   USER ABSTRACT DATA TYPE
========================= */
class User {
    String name;
    String username;
    String password;
    String role;
    String phone;
    List<Integer> ratings = new ArrayList<>();

    public User(String name, String username, String password, String role, String phone) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
        this.phone = phone;
    }

    public double getAverageRating() {
        if (ratings.isEmpty()) return 0;
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.size();
    }
}

/* =========================
   TASK DATA STRUCTURE
========================= */
class Task {
    int id;
    String service;
    String description;
    String customerName;
    String phone;
    String status;
    String assignedLabor;

    public Task(int id, String service, String description, String customerName, String phone) {
        this.id = id;
        this.service = service;
        this.description = description;
        this.customerName = customerName;
        this.phone = phone;
        this.status = "Pending";
    }
}

/* =========================
   MAIN APPLICATION
========================= */
public class HomeServiceDSA {

    static Scanner sc = new Scanner(System.in);

    /* Data Structures */
    static HashMap<String, User> users = new HashMap<>(); // Fast lookup
    static ArrayList<Task> tasks = new ArrayList<>();     // Dynamic storage
    static Queue<Task> taskQueue = new LinkedList<>();    // Queue for tasks

    static int taskIdCounter = 1;

    /* =========================
       SIGNUP
    ========================= */
    static void signup(String role) {

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        if (users.containsKey(username)) {
            System.out.println("Username already exists.");
            return;
        }

        User user = new User(name, username, password, role, phone);
        users.put(username, user);

        System.out.println(role + " Registered Successfully.");
    }

    /* =========================
       LOGIN
    ========================= */
    static User login(String role) {

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        User user = users.get(username);

        if (user != null && user.password.equals(password) && user.role.equals(role)) {
            System.out.println("Login successful.");
            return user;
        }

        System.out.println("Invalid credentials.");
        return null;
    }

    /* =========================
       SUBMIT TASK
    ========================= */
    static void submitTask(User customer) {

        System.out.print("Service: ");
        String service = sc.nextLine();

        System.out.print("Description: ");
        String description = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        Task task = new Task(taskIdCounter++, service, description, customer.name, phone);

        tasks.add(task);
        taskQueue.add(task);

        System.out.println("Task submitted successfully.");
    }

    /* =========================
       VIEW CUSTOMER TASKS
    ========================= */
    static void viewCustomerTasks(User customer) {

        for (Task t : tasks) {

            if (t.customerName.equals(customer.name)) {

                System.out.println("Task ID: " + t.id);
                System.out.println("Service: " + t.service);
                System.out.println("Status: " + t.status);

                if (t.status.equals("Done")) {
                    System.out.print("Rate labor (1-5): ");
                    int rating = sc.nextInt();
                    sc.nextLine();

                    if (users.containsKey(t.assignedLabor)) {
                        users.get(t.assignedLabor).ratings.add(rating);
                    }
                }

                System.out.println("-------------------");
            }
        }
    }

    /* =========================
       LABOR VIEW TASKS
    ========================= */
    static void laborTasks(User labor) {

        for (Task t : tasks) {

            if (t.status.equals("Pending") || labor.username.equals(t.assignedLabor)) {

                System.out.println("Task ID: " + t.id);
                System.out.println("Service: " + t.service);
                System.out.println("Customer: " + t.customerName);
                System.out.println("Status: " + t.status);

                System.out.println("1.Accept 2.Decline 3.Mark Done 4.Skip");
                int ch = sc.nextInt();
                sc.nextLine();

                if (ch == 1) {
                    t.status = "In Progress";
                    t.assignedLabor = labor.username;
                }

                else if (ch == 2) {
                    t.status = "Declined";
                }

                else if (ch == 3) {
                    t.status = "Done";
                }
            }
        }
    }

    /* =========================
       CUSTOMER MENU
    ========================= */
    static void customerMenu(User customer) {

        while (true) {

            System.out.println("\n1.Assign New Work");
            System.out.println("2.View My Tasks");
            System.out.println("3.Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1)
                submitTask(customer);

            else if (ch == 2)
                viewCustomerTasks(customer);

            else
                return;
        }
    }

    /* =========================
       LABOR MENU
    ========================= */
    static void laborMenu(User labor) {

        while (true) {

            System.out.println("\n1.View Available Work");
            System.out.println("2.Check Rating");
            System.out.println("3.Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1)
                laborTasks(labor);

            else if (ch == 2)
                System.out.println("Average Rating: " + labor.getAverageRating());

            else
                return;
        }
    }

    /* =========================
       MAIN MENU
    ========================= */
    public static void main(String[] args) {

        while (true) {

            System.out.println("\nHOME SERVICES BOOKING PLATFORM");
            System.out.println("1.Customer Login");
            System.out.println("2.Customer Signup");
            System.out.println("3.Labor Login");
            System.out.println("4.Labor Signup");
            System.out.println("5.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                User user = login("customer");
                if (user != null) customerMenu(user);
            }

            else if (choice == 2) {
                signup("customer");
            }

            else if (choice == 3) {
                User user = login("labor");
                if (user != null) laborMenu(user);
            }

            else if (choice == 4) {
                signup("labor");
            }

            else {
                System.out.println("Thank you.");
                break;
            }
        }
    }
}