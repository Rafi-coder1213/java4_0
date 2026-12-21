public class Student {

  private int AlbumNumber;
  private String Name;
  private String LastName;
  private int Age;
  private String BirthDate;

  public Student(int albumNumber, String name, String lastName, int age, String birthDate) {
    AlbumNumber = albumNumber;
    Name = name;
    LastName = lastName;
    Age = age;
    BirthDate = birthDate;
  }

  public int GetAlbumNumber() { return AlbumNumber; }
  public String GetName() { return Name; }
  public String GetLastName() { return LastName; }
  public int GetAge() { return Age; }
  public String GetBirthDate() { return BirthDate; }
  public void SetAge(int age) { Age = age; }

  public String ToString() {
    return Integer.toString(AlbumNumber) + " " + Name + " " + LastName + " " + Integer.toString(Age) + " " + BirthDate;
  }

  public static Student Parse(String str) {
    String[] data = str.trim().split("\\s+");
    if (data.length == 4) {
      return new Student(0, data[0], data[1], Integer.parseInt(data[2]), data[3]);
    }
    if (data.length != 5) {
      throw new IllegalArgumentException("Invalid student record: " + str);
    }
    return new Student(Integer.parseInt(data[0]), data[1], data[2], Integer.parseInt(data[3]), data[4]);
  }
}