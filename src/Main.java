import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();
        FileService fileService = new FileService();

        ArrayList<Student> students = fileService.loadStudents();

        int choice;

        do {

            Utility.printTitle();

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    service.addStudent(students, sc);
                    Utility.pressEnter(sc);
                    break;

                case 2:
                    viewStudents(students);
                    Utility.pressEnter(sc);
                    break;

                case 3:
                    searchStudent(students, sc);
                    Utility.pressEnter(sc);
                    break;

                case 4:
                    searchStudentByName(students, sc);
                    Utility.pressEnter(sc);
                    break;

                case 5:
                    updateStudent(students, sc);
                    Utility.pressEnter(sc);
                    break;

                case 6:
                    deleteStudent(students, sc);
                    Utility.pressEnter(sc);
                    break;

                case 7:
                    System.out.println("\nThank You for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    // ---------------- ADD STUDENT ----------------


    // ---------------- VIEW STUDENTS ----------------

    public static void viewStudents(ArrayList<Student> students) {

        if (students.isEmpty()) {
            System.out.println("\nNo Students Found.");
            return;
        }

        System.out.println("\n========== STUDENT LIST ==========");

        for (Student s : students) {

            System.out.println("----------------------------");
            System.out.println("ID      : " + s.id);
            System.out.println("Name    : " + s.name);
            System.out.println("Age     : " + s.age);
            System.out.println("Branch  : " + s.branch);

        }

    }

// ---------------- SEARCH BY ID ----------------

    public static void searchStudent(ArrayList<Student> students, Scanner sc) {

        System.out.print("Enter Student ID to Search: ");
        String id = sc.nextLine();

        boolean found = false;

        for (Student s : students) {

            if (s.id.equals(id)) {

                System.out.println("\nStudent Found!");
                System.out.println("----------------------------");
                System.out.println("ID      : " + s.id);
                System.out.println("Name    : " + s.name);
                System.out.println("Age     : " + s.age);
                System.out.println("Branch  : " + s.branch);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nStudent Not Found!");
        }
    }

// ---------------- SEARCH BY NAME ----------------

    public static void searchStudentByName(ArrayList<Student> students, Scanner sc) {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Student s : students) {

            if (s.name.equalsIgnoreCase(name)) {

                System.out.println("\nStudent Found!");
                System.out.println("----------------------------");
                System.out.println("ID      : " + s.id);
                System.out.println("Name    : " + s.name);
                System.out.println("Age     : " + s.age);
                System.out.println("Branch  : " + s.branch);

                found = true;
            }
        }

        if (!found) {
            System.out.println("\nStudent Not Found!");
        }
    }


    // ---------------- UPDATE STUDENT ----------------

    public static void updateStudent(ArrayList<Student> students, Scanner sc) {

        System.out.print("Enter Student ID to Update: ");
        String id = sc.nextLine();

        boolean found = false;

        for (Student s : students) {

            if (s.id.equals(id)) {

                System.out.println("\nStudent Found!");

                System.out.print("Enter New Name: ");
                s.name = sc.nextLine();

                System.out.print("Enter New Age: ");
                s.age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Branch: ");
                s.branch = sc.nextLine();

                // Save updated data
                FileService fileService = new FileService();
                fileService.saveStudents(students);

                System.out.println("\nStudent Updated Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nStudent Not Found!");
        }
    }

// ---------------- DELETE STUDENT ----------------

    public static void deleteStudent(ArrayList<Student> students, Scanner sc) {

        System.out.print("Enter Student ID to Delete: ");
        String id = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id.equals(id)) {

                students.remove(i);

                // Save updated data
                FileService fileService = new FileService();
                fileService.saveStudents(students);

                System.out.println("\nStudent Deleted Successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nStudent Not Found!");
        }
    }
}