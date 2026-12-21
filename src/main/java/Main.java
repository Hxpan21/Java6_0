/*
Program sprawdza poprawność wpisywanego imienia. W przypadku wystąpienia spacji w imieniu, funkcja wyrzuca zdefiniowany wyjątek WrongStudentName, który jest wyłapywany w pętli głównej Commit6_0.
Poniższe zadania będą się sprowadzały do modyfikacji bazowego kodu. Proces modyfikacji ogólnie może wyglądać następująco:
• Ustalenie jaki błąd chcę się sprawdzić i wyłapać.
• Decyzja, czy użyje się własnej klasy wyjątku, czy wykorzysta już istniejące (np. Exception, IOException).
• Napisanie kodu sprawdzającego daną funkcjonalność. W przypadku warunku błędu wyrzucany będzie wyjątek: throw new WrongStudentName().
• W definicji funkcji, która zawiera kod wyrzucania wyjątku dopisuje się daną nazwę wyjątku, np. public static String ReadName() throws WrongStudentName.
• We wszystkich funkcjach, które wywołują powyższą funkcję także należy dopisać, że one wyrzucają ten wyjątek – inaczej program się nie skompiluje.
• W pętli głównej, w main’ie, w zdefiniowanym już try-catch dopisuje się Nazwę wyjątku i go obsługuje, np. wypisuje w konsoli co się stało.
*/

//Commit6_1. Na podstawie analogii do wyjątku WrongStudentName utwórz i obsłuż wyjątki WrongAge oraz WrongDateOfBirth. 
//Niepoprawny wiek – gdy jest mniejszy od 0 lub większy niż 100. Niepoprawna data urodzenia – gdy nie jest zapisana w formacie DD-MM-YYYY, np. 28-02-2023.

import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            try {
                int choice = menu();
                switch (choice) {
                    case 1:
                        exercise1();
                        break;
                    case 2:
                        exercise2();
                        break;
                    case 3:
                        exercise3();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("Nieznana opcja.");
                        break;
                }
            } catch (IOException e) {
                System.out.println("Błąd wejścia/wyjścia: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Niepoprawne dane: " + e.getMessage());
            }
        }
    }

    public static int menu() {
        System.out.println("Wciśnij:");
        System.out.println("1 - aby dodać studenta");
        System.out.println("2 - aby wypisać wszystkich studentów");
        System.out.println("3 - aby wyszukać studenta po numerze albumu");
        System.out.println("0 - aby wyjść z programu");
        int choice = scan.nextInt();
        scan.nextLine();
        return choice;
    }

    public static void exercise1() throws IOException {
        String albumNumber = ReadAlbumNumber();
        String name = ReadName();

        System.out.println("Podaj wiek: ");
        int age = scan.nextInt();
        scan.nextLine();

        System.out.println("Podaj datę urodzenia DD-MM-YYYY");
        String date = scan.nextLine();

        (new Service()).addStudent(new Student(name, age, date, albumNumber));
    }

    public static void exercise2() throws IOException {
        var students = (new Service()).getStudents();
        for (Student current : students) {
            System.out.println(current.ToString());
        }
    }

    public static void exercise3() throws IOException {
        String albumNumber = ReadAlbumNumber();
        var wanted = (new Service()).findStudentByAlbumNumber(albumNumber);

        if (wanted == null) {
            System.out.println("Nie znaleziono...");
        } else {
            System.out.println("Znaleziono: ");
            System.out.println(wanted.ToString());
        }
    }

    public static String ReadName() {
        System.out.println("Podaj imię: ");
        String name = scan.nextLine().trim();
        if (name.isEmpty() || name.contains(" ")) {
            throw new IllegalArgumentException("Niepoprawne imię studenta.");
        }
        return name;
    }

    public static String ReadAlbumNumber() {
        System.out.println("Podaj numer albumu: ");
        return scan.nextLine().trim();
    }
}