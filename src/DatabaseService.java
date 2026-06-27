import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DatabaseService {

    public void addStudent(Student s) {

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "INSERT INTO students(id, name, age, branch) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.id);
            ps.setString(2, s.name);
            ps.setInt(3, s.age);
            ps.setString(4, s.branch);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added to Database Successfully!");
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> students = new ArrayList<>();

        try {

            Connection con = DatabaseConnection.getConnection();

            String sql = "SELECT * FROM students";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Student s = new Student();

                s.id = rs.getString("id");
                s.name = rs.getString("name");
                s.age = rs.getInt("age");
                s.branch = rs.getString("branch");

                students.add(s);

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return students;

    }

}