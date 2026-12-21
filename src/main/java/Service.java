import java.util.Collection;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Service {

  public void addStudent(Student student) throws IOException {
    FileWriter f = new FileWriter("db.txt", true);
    BufferedWriter b = new BufferedWriter(f);
    b.append(student.ToString());
    b.newLine();
    b.close();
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

  public Student findStudentByName(String name) throws IOException {
    Collection<Student> students = this.getStudents();
    for (Student current : students) {
      if (current.GetName().equals(name)) {
        return current;
      }
    }
    return null;
  }

  public boolean removeStudent(String name, String lastName) throws IOException {
    Collection<Student> students = this.getStudents();
    boolean removed = students.removeIf(s -> s.GetName().equals(name) && s.GetLastName().equals(lastName));
    if (removed) {
      saveStudents(students);
    }
    return removed;
  }

  public boolean updateStudentAge(String name, String lastName, int age) throws IOException {
    Collection<Student> students = this.getStudents();
    for (Student student : students) {
      if (student.GetName().equals(name) && student.GetLastName().equals(lastName)) {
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
