package Lr5;

public class Employee {
    String name;
    Long id;
    Double salary;

    public Employee(String name, Long id, Double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " - " + salary;
    }
}