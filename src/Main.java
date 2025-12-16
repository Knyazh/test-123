import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager studentManager = new StudentManager();

        while (true) {
            System.out.println("\n====== TASK MANAGER ======");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Update Student");
            System.out.println("4. Deactivate Student");
            System.out.println("5. Show all Students");
            System.out.println("6. Search Students");
            System.out.println("7. Clear all");
            System.out.println("8. Exit");


            int choice = -1;
            while (choice < 1 || choice > 8) {
                System.out.print("Choose option: ");
                String input = sc.nextLine();
                try {
                    choice = Integer.parseInt(input);
                    if (choice < 1 || choice > 8) {
                        System.out.println("Please choose a number between 1 and 8.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Enter a number.");
                }
            }

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter group: ");
                String group = sc.nextLine();

                System.out.print("Enter score: ");
                double score = Double.parseDouble(sc.nextLine());

                studentManager.addStudent(name, group, score);
            }

            if (choice == 2) {
                System.out.print("Enter Id: ");
                int id = Integer.parseInt(sc.nextLine());
                studentManager.removeStudent(id);
            }

            if (choice == 3) {
                System.out.print("Enter id: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter new name: ");
                String name = sc.nextLine();

                System.out.print("Enter new group: ");
                String group = sc.nextLine();

                System.out.print("Enter new score: ");
                double score = Double.parseDouble(sc.nextLine());

                studentManager.updateStudent(id, name, group, score);
            }

            if (choice == 4) {
                System.out.print("Enter Id: ");
                int id = Integer.parseInt(sc.nextLine());
                studentManager.deactivateStudent(id);
            }

            if (choice == 5) {
                studentManager.showAllStudents();
            }

            if (choice == 6) {
                System.out.print("Enter keyword: ");
                String keyword = sc.nextLine();
                studentManager.search(keyword);
            }

            if (choice == 7) {
                studentManager.clearAllStudents();
            }

            if (choice == 8) {
                System.out.println("Program ended.");
                break;
            }
        }
    }
}
