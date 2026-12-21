import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class Student {

  private static final DateTimeFormatter BIRTH_DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;
  private static final DateTimeFormatter LEGACY_BIRTH_DATE_FORMAT =
      DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

  private int AlbumNumber;
  private String Name;
  private String LastName;
  private int Age;
  private String BirthDate;

  public Student(int albumNumber, String name, String lastName, int age, String birthDate) {
    ValidateName(name, "imię");
    ValidateName(lastName, "nazwisko");
    ValidateAge(age);
    ValidateBirthDate(birthDate);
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
  public void SetAge(int age) {
    ValidateAge(age);
    Age = age;
  }

  public static boolean IsValidAge(int age) {
    return age >= 16 && age <= 100;
  }

  public static boolean IsValidBirthDate(String birthDate) {
    if (birthDate == null || !birthDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
      return false;
    }
    try {
      LocalDate.parse(birthDate, BIRTH_DATE_FORMAT);
      return true;
    } catch (DateTimeParseException e) {
      return false;
    }
  }

  private static void ValidateName(String value, String fieldName) {
    if (value == null || value.trim().isEmpty()) {
      throw new IllegalArgumentException("Pole " + fieldName + " nie może być puste.");
    }
  }

  private static void ValidateAge(int age) {
    if (!IsValidAge(age)) {
      throw new IllegalArgumentException("Wiek musi być liczbą całkowitą z przedziału od 16 do 100.");
    }
  }

  private static void ValidateBirthDate(String birthDate) {
    if (!IsValidBirthDate(birthDate)) {
      throw new IllegalArgumentException("Data urodzenia musi być poprawną datą w formacie YYYY-MM-DD.");
    }
  }

  public String ToString() {
    return Integer.toString(AlbumNumber) + " " + Name + " " + LastName + " " + Integer.toString(Age) + " " + BirthDate;
  }

  public static Student Parse(String str) {
    String[] data = str.trim().split("\\s+");
    if (data.length == 4) {
      return new Student(0, data[0], data[1], Integer.parseInt(data[2]), NormalizeBirthDate(data[3]));
    }
    if (data.length != 5) {
      throw new IllegalArgumentException("Invalid student record: " + str);
    }
    return new Student(Integer.parseInt(data[0]), data[1], data[2], Integer.parseInt(data[3]),
        NormalizeBirthDate(data[4]));
  }

  private static String NormalizeBirthDate(String birthDate) {
    if (IsValidBirthDate(birthDate) || !birthDate.matches("\\d{2}-\\d{2}-\\d{4}")) {
      return birthDate;
    }
    try {
      return LocalDate.parse(birthDate, LEGACY_BIRTH_DATE_FORMAT).format(BIRTH_DATE_FORMAT);
    } catch (DateTimeParseException e) {
      return birthDate;
    }
  }
}