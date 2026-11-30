package pr19;

public class LabClassMain {
    public static void main(String[] args) {
        StudentInfo[] students = {
                new Student("Иванов Иван Иванович", 4.8),
                new Student("Петров Пётр Сергеевич", 3.9),
                new Student("Сидорова Анна Павловна", 4.5),
                new Student("Смирнов Алексей Олегович", 4.2)
        };
        LabClass labClass = new LabClass(students);
        LabClassUI ui = new LabClassUI(labClass);
        ui.start();
    }
}