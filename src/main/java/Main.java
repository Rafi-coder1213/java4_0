/*
Kod bazowy programu Commit4_0: 
• Program dodaje do prostej bazy danych (pliku db.txt) dane odnośnie Studentów.
• Studenci dodawani są w klasie Main.
• Wszyscy studenci są wypisywani na końcu klasy Main.
• Klasa Service obsługuje odczyt i zapis do pliku bazy danych.
• Klasa Student reprezentuje pojedynczego studenta (Imię, Wiek).
*/

import java.io.IOException;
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

            s.addStudent(new Student(name, lastName, age));
            System.out.println("Dodano studenta!");
            break;

            case 2:
            var students = s.getStudents();
            for (Student current : students) {
              System.out.println(current.ToString());
            }
            
            
        
      


        
          
              


      
