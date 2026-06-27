import java.util.ArrayList;

public class TestViewStudents {

    public static void main(String[] args) {

        DatabaseService db = new DatabaseService();

        ArrayList<Student> students = db.getAllStudents();

        for (Student s : students) {

            System.out.println("------------------------");
            System.out.println("ID : " + s.id);
            System.out.println("Name : " + s.name);
            System.out.println("Age : " + s.age);
            System.out.println("Branch : " + s.branch);

        }

    }

}