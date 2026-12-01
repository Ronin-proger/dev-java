import java.util.HashSet;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        HashSet<Student> students = new HashSet<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println(
                    "Введите информацию о студенте (ФИО, группа, номер студенческого):");
            String line = scanner.nextLine().trim();
            if (line.equals("end")) {
                break;
            }

            String[] parts = line.split(",");
            if (parts.length != 3) {
                System.out.println("Нужно ввести ФИО, группу и номер через запятую");
                continue;
            }

            String name = parts[0].trim();
            String group = parts[1].trim();
            String studentId = parts[2].trim();
            if (name.isEmpty() || group.isEmpty() || studentId.isEmpty()) {
                System.out.println("Все поля должны быть заполнены");
                continue;
            }

            Student student = new Student(name, group, studentId);
            if (students.contains(student)) {
                System.out.println("Студент с таким номером уже есть");
            } else {
                students.add(student);
            }
        }

        System.out.println("Список студентов:");
        if (students.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            for (Student student : students) {
                System.out.println("- " + student);
            }
        }

        scanner.close();
    }
}
