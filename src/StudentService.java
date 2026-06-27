import java.util.ArrayList;
import java.util.Scanner;

public class StudentService {

    public void addStudent(ArrayList<Student> students, Scanner sc) {

        Student s = new Student();

        while (true) {

            System.out.print("Enter Student ID: ");
            s.id = sc.nextLine();

            if (s.id.trim().isEmpty()) {

                System.out.println("Student ID cannot be empty.");

            } else {

                break;

            }

        }
        boolean idExists = false;

        for (Student student : students) {

            if (student.id.equals(s.id)) {

                idExists = true;
                break;

            }

        }

        if (idExists) {

            System.out.println("Student ID already exists!");
            return;

        }
        System.out.print("Enter Student Name: ");
        s.name = sc.nextLine();

        boolean validAge = false;

        while (!validAge) {

            try {

                System.out.print("Enter Student Age: ");
                s.age = sc.nextInt();
                sc.nextLine();

                if (s.age <= 0) {
                    System.out.println("Age must be greater than 0.");
                } else {
                    validAge = true;
                }

            } catch (Exception e) {

                System.out.println("Invalid input! Please enter numbers only.");
                sc.nextLine();

            }

        }

        System.out.print("Enter Student Branch: ");
        s.branch = sc.nextLine();

        students.add(s);
        FileService fileService = new FileService();
        fileService.saveStudents(students);

        System.out.println("\nStudent Added Successfully!");

    }

    public void viewStudents(ArrayList<Student> students) {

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

}