import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;

public class FileService {

    public void saveStudents(ArrayList<Student> students) {


        try {

            FileWriter writer = new FileWriter("students.txt");

            for (Student s : students) {

                writer.write(s.id + "," +
                        s.name + "," +
                        s.age + "," +
                        s.branch);

                writer.write("\n");

            }

            writer.close();

            System.out.println("Students saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving file.");

        }

    }

    public ArrayList<Student> loadStudents() {

        ArrayList<Student> students = new ArrayList<>();

        File file = new File("students.txt");

        if (!file.exists()) {
            return students;
        }

        try {

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();

                String[] data = line.split(",");

                Student s = new Student();

                s.id = data[0];
                s.name = data[1];
                s.age = Integer.parseInt(data[2]);
                s.branch = data[3];

                students.add(s);

            }

            reader.close();

        } catch (Exception e) {

            System.out.println("Error loading students.");

        }

        return students;

    }

}
