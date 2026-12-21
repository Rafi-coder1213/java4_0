import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Service {

  public boolean addStudent(Student student) throws IOException {
    Collection<Student> students = this.getStudents();
    for (Student current : students) {
      if (current.GetAlbumNumber() == student.GetAlbumNumber()) {
        return false;
      }
    }

    FileWriter f = new FileWriter("db.txt", true);
    BufferedWriter b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
    return true;
  }

  public Collection<Student> getStudents() throws IOException {
    ArrayList<Student> ret = new ArrayList<Student>();
    FileReader f = new FileReader("db.txt");
    BufferedReader reader = new BufferedReader(f);
    String line = "";
    while (true) {
      line = reader.readLine();
      if(line == null)
        break;
      ret.add(Student.Parse(line));
    }
    reader.close();
    return ret;
  }

  public Student findStudentByAlbumNumber(int albumNumber) throws IOException {
    Collection<Student> students = this.getStudents();
    for (Student current : students) {
      if (current.GetAlbumNumber() == albumNumber) {
        return current;
      }
    }
    return null;
  }

  public boolean removeStudent(int albumNumber) throws IOException {
    Collection<Student> students = this.getStudents();
    boolean removed = students.removeIf(s -> s.GetAlbumNumber() == albumNumber);
    if (removed) {
      saveStudents(students);
    }
    return removed;
  }

  public boolean updateStudentAge(int albumNumber, int age) throws IOException {
    if (!Student.IsValidAge(age)) {
      throw new IllegalArgumentException("Wiek musi być liczbą całkowitą z przedziału od 16 do 100.");
    }
    Collection<Student> students = this.getStudents();
    for (Student student : students) {
      if (student.GetAlbumNumber() == albumNumber) {
        student.SetAge(age);
        saveStudents(students);
        return true;
      }
    }
    return false;
  }

  private void saveStudents(Collection<Student> students) throws IOException {
    FileWriter f = new FileWriter("db.txt", false);
    BufferedWriter b = new BufferedWriter(f);
    for (Student s : students) {
      b.write(s.ToString());
      b.newLine();
    }
    b.close();
  }
}
