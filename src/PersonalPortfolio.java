import java.util.Scanner;

public class PersonalPortfolio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = "Ashish A";
        String skills = "Java, Python, Git, Data Structures, HTML, CSS, JavaScript";
        String projects = "To-Do List, StudentGradeCalculator";
        String contact = "ashish.asa07@gmail.com";

        while (true) {
            System.out.println("\n=== PERSONAL PORTFOLIO ===");
            System.out.println("1. View Name");
            System.out.println("2. View Skills");
            System.out.println("3. View Projects");
            System.out.println("4. View Contact Info");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.println("Name: " + name);
                    break;
                case 2:
                    System.out.println("Skills: " + skills);
                    break;
                case 3:
                    System.out.println("Projects: " + projects);
                    break;
                case 4:
                    System.out.println("Contact Info: " + contact);
                    break;
                case 5:
                    System.out.println("👋 Exiting Portfolio. Goodbye!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("⚠️ Invalid choice. Try again!");
            }
        }
    }
}
