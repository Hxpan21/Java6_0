import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Service {

    public void addStudent(Student student) throws IOException {
        if (findStudentByAlbumNumber(student.GetAlbumNumber()) != null) {
            System.out.println("Student o podanym numerze albumu jest już w systemie");
            return;
        }

        var f = new FileWriter("db.txt", true);
        var b = new BufferedWriter(f);
        b.append(student.ToString());
        b.newLine();
        b.close();
    }

    public Collection<Student> getStudents() throws IOException {
        var ret = new ArrayList<Student>();
        var f = new FileReader("db.txt");
        var reader = new BufferedReader(f);
        String line = "";
        while ((line = reader.readLine()) != null) {
            if (line.isBlank())
                continue;
            ret.add(Student.Parse(line));
        }
        reader.close();
        return ret;
    }

    public Student findStudentByAlbumNumber(String albumNumber) throws IOException {
        var students = this.getStudents();
        for (Student current : students) {
            if (current.GetAlbumNumber().equals(albumNumber))
                return current;
        }
        return null;
    }
}