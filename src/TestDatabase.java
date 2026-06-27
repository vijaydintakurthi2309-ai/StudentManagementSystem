public class TestDatabase {

    public static void main(String[] args) {

        Student s = new Student();

        s.id = "432";
        s.name = "Vijay";
        s.age = 20;
        s.branch = "ECE";

        DatabaseService db = new DatabaseService();

        db.addStudent(s);

    }

}
