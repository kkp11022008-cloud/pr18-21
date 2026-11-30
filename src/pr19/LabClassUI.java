package pr19;

import java.util.Scanner;

public class LabClassUI {
    private LabClass labClass;
    private Scanner scanner;
    public LabClassUI(LabClass labClass) {
        this.labClass = labClass;
        this.scanner = new Scanner(System.in);
    }
    public void start() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    showStudents();
                    break;
                case "2":
                    labClass.sortByAverageGrade();
                    System.out.println("Студенты отсортированы по убыванию среднего балла.");
                    showStudents();
                    break;
                case "3":
                    searchStudent();
                    break;
                case "0":
                    running = false;
                    System.out.println("Работа программы завершена.");
                    break;
                default:
                    System.out.println("Нет такого пункта меню. Повторите ввод.");
            }
        }
    }
    private void printMenu() {
        System.out.println();
        System.out.println("===== УЧЁТ СТУДЕНТОВ =====");
        System.out.println("1. Показать список студентов");
        System.out.println("2. Отсортировать по среднему баллу");
        System.out.println("3. Найти студента по ФИО");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }
    private void showStudents() {
        if (labClass.getStudentsCount() == 0) {
            System.out.println("Список студентов пуст.");
            return;
        }
        for (int i = 0; i < labClass.getStudentsCount(); i++) {
            StudentInfo student = labClass.getStudent(i);
            System.out.println(
                    student.getFullName()
                            + " — средний балл: "
                            + student.getAverageGrade()
            );
        }
    }
    private void searchStudent() {
        System.out.print("Введите ФИО студента: ");
        String fullName = scanner.nextLine();
        try {
            StudentInfo student = labClass.findStudent(fullName);
            System.out.println("Студент найден: " + student.getFullName());
            System.out.println("Средний балл: " + student.getAverageGrade());
        } catch (EmptyStringException e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        } catch (StudentNotFoundException e) {
            System.out.println("Ошибка поиска: " + e.getMessage());
        }
    }
}