package Lr5;

public class StudentGrade {
    String name;
    String group;
    Double avrGrade;

    public StudentGrade(String name, String group, Double avrGrade) {
        this.name = name;
        this.group = group;
        this.avrGrade = avrGrade;
    }

    @Override
    public String toString() {
        return name + " " + group + " " + avrGrade;
    }
}
