package pr19;

public class Student implements StudentInfo {
    private String fullName;
    private double averageGrade;
    public Student(String fullName, double averageGrade) {
        this.fullName = fullName;
        this.averageGrade = averageGrade;
    }
    @Override
    public String getFullName() {
        return fullName;
    }
    @Override
    public double getAverageGrade() {
        return averageGrade;
    }
}