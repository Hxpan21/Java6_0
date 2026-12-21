import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Service {
    private static final Path DB_PATH = Path.of("db.txt");

    public void addStudent(Student student) throws IOException {
        if (Files.exists(DB_PATH) && findStudentByAlbumNumber(student.GetAlbumNumber()) != null) {
            System.out.println("Student o podanym numerze albumu jest już w systemie");
            return;
        }

        try (var b = Files.newBufferedWriter(DB_PATH, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            b.write(student.ToString());
            b.newLine();
        }
    }

    public Collection<Student> getStudents() throws IOException {
        var ret = new ArrayList<Student>();
        if (!Files.exists(DB_PATH)) {
            return ret;
        }

        try (var reader = Files.newBufferedReader(DB_PATH)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank())
                    continue;
                ret.add(Student.Parse(line));
            }
        }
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