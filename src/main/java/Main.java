import java.io.IOException;
import java.util.Collection;
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        try {
            Service s = new Service();
            Scanner scanner = new Scanner(System.in);
            boolean running = true;

            while (running) {
                System.out.println("\n1 - Dodaj studenta");
                System.out.println("2 - Wyświetl studentów");
                System.out.println("3 - Wyszukaj studenta");
                System.out.println("4 - Usuń studenta");
                System.out.println("5 - Zaktualizuj dane studenta");
                System.out.println("0 - Zakończ");
                int choice = readInteger(scanner, "Wybierz opcję: ");

                switch (choice) {
                    case 1:
                        boolean added = false;
                        while (!added) {
                            int albumNumber = readInteger(scanner, "Podaj numer albumu: ");
                            if (s.findStudentByAlbumNumber(albumNumber) != null) {
                                System.out.println("Student o podanym numerze albumu już istnieje.");
                                continue;
                            }

                            String name = readNonBlank(scanner, "Podaj imię: ");
                            String lastName = readNonBlank(scanner, "Podaj nazwisko: ");
                            int age = readAge(scanner, "Podaj wiek: ");
                            String birthDate = readBirthDate(scanner, "Podaj datę urodzenia (YYYY-MM-DD): ");

                            added = s.addStudent(new Student(albumNumber, name, lastName, age, birthDate));
                            if (added) {
                                System.out.println("Dodano studenta!");
                            } else {
                                System.out.println("Student o podanym numerze albumu już istnieje. Wprowadź dane ponownie.");
                            }
                        }
                        break;

                    case 2:
                        Collection<Student> students = s.getStudents();
                        for (Student current : students) {
                            System.out.println(current.ToString());
                        }
                        break;

                    case 3:
                        int searchAlbumNumber = readInteger(scanner, "Podaj numer albumu studenta do wyszukania: ");
                        Student found = s.findStudentByAlbumNumber(searchAlbumNumber);
                        if (found != null) {
                            System.out.println("Znaleziono: " + found.ToString());
                        } else {
                            System.out.println("Nie znaleziono studenta.");
                        }
                        break;

                    case 4:
                        int delAlbumNumber = readInteger(scanner, "Podaj numer albumu studenta do usunięcia: ");

                        if (s.removeStudent(delAlbumNumber)) {
                            System.out.println("Usunięto studenta.");
                        } else {
                            System.out.println("Nie znaleziono studenta o podanym numerze albumu.");
                        }
                        break;

                    case 5:
                        int updateAlbumNumber = readInteger(scanner, "Podaj numer albumu studenta do aktualizacji: ");
                        int newAge = readAge(scanner, "Podaj nowy wiek: ");

                        if (s.updateStudentAge(updateAlbumNumber, newAge)) {
                            System.out.println("Zaktualizowano wiek studenta.");
                        } else {
                            System.out.println("Nie znaleziono studenta o podanym numerze albumu.");
                        }
                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println("Nieprawidłowa opcja");
                }
            }
            scanner.close();
        } catch (IOException e) {
            System.out.println("Błąd podczas operacji na pliku: " + e.getMessage());
        }
    }

    private static int readInteger(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Podaj poprawną liczbę całkowitą.");
            }
        }
    }

    private static int readAge(Scanner scanner, String prompt) {
        while (true) {
            int age = readInteger(scanner, prompt);
            if (Student.IsValidAge(age)) {
                return age;
            }
            System.out.println("Wiek musi być z przedziału od 16 do 100.");
        }
    }

    private static String readNonBlank(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("To pole nie może być puste.");
        }
    }

    private static String readBirthDate(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String birthDate = scanner.nextLine().trim();
            if (Student.IsValidBirthDate(birthDate)) {
                return birthDate;
            }
            System.out.println("Podaj poprawną datę w formacie YYYY-MM-DD.");
        }
    }
}
