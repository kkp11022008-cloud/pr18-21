package pr19;

public class LabClass {
    private StudentInfo[] students;
    public LabClass(StudentInfo[] students) {
        this.students = students;
    }
    public int getStudentsCount() {
        return students.length;
    }
    public StudentInfo getStudent(int index) {
        return students[index];
    }
    public void sortByAverageGrade() {
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - 1 - i; j++) {
                if (students[j].getAverageGrade()
                        < students[j + 1].getAverageGrade()) {
                    StudentInfo temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }
    public StudentInfo findStudent(String fullName)
            throws EmptyStringException, StudentNotFoundException {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new EmptyStringException(
                    "ФИО для поиска не должно быть пустым"
            );
        }
        String searchName = fullName.trim();
        for (int i = 0; i < students.length; i++) {
            if (students[i].getFullName().equalsIgnoreCase(searchName)) {
                return students[i];
            }
        }
        throw new StudentNotFoundException(
                "Студент не найден: " + searchName
        );
    }
}
