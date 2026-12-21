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
                System.out.print("Wybierz opcję: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Podaj imię: ");
                        String name = scanner.nextLine();

                        System.out.print("Podaj nazwisko: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Podaj wiek: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Podaj datę urodzenia: ");
                        String birthDate = scanner.nextLine();

                        s.addStudent(new Student(name, lastName, age, birthDate));
                        System.out.println("Dodano studenta!");
                        break;

                    case 2:
                        Collection<Student> students = s.getStudents();
                        for (Student current : students) {
                            System.out.println(current.ToString());
                        }
                        break;

                    case 3:
                        System.out.print("Podaj imię studenta do wyszukania: ");
                        String searchName = scanner.nextLine();
                        Student found = s.findStudentByName(searchName);
                        if (found != null) {
                            System.out.println("Znaleziono: " + found.ToString());
                        } else {
                            System.out.println("Nie znaleziono studenta.");
                        }
                        break;

                    case 4:
                        System.out.print("Podaj imię studenta do usunięcia: ");
                        String delName = scanner.nextLine();
                        System.out.print("Podaj nazwisko studenta do usunięcia: ");
                        String delLastName = scanner.nextLine();

                        if (s.removeStudent(delName, delLastName)) {
                            System.out.println("Usunięto studenta.");
                        } else {
                            System.out.println("Nie znaleziono studenta o podanym imieniu i nazwisku.");
                        }
                        break;

                    case 5:
                        System.out.print("Podaj imię studenta do aktualizacji: ");
                        String updateName = scanner.nextLine();
                        System.out.print("Podaj nazwisko studenta do aktualizacji: ");
                        String updateLastName = scanner.nextLine();
                        System.out.print("Podaj nowy wiek: ");
                        int newAge = scanner.nextInt();
                        scanner.nextLine();

                        if (s.updateStudentAge(updateName, updateLastName, newAge)) {
                            System.out.println("Zaktualizowano wiek studenta.");
                        } else {
                            System.out.println("Nie znaleziono studenta o podanym imieniu i nazwisku.");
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
}
