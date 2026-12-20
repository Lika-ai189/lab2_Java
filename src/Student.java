import java.util.Arrays;

public class Student {
    private String name;
    private int[] grades;

    // Один конструктор: можно передать имя и любое число оценок (или ни одной)
    public Student(String name, int... grades) {
        this.name = name;
        this.grades = grades != null ? grades : new int[0];
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int[] getGrades() { return grades; }
    public void setGrades(int[] grades) { this.grades = grades; }

    @Override
    public String toString() {
        return name + ": " + Arrays.toString(grades);
    }
}
