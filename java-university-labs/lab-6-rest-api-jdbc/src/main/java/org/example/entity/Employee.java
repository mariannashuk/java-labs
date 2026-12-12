package org.example.entity;

public class Employee extends Entity{

    private String fullName;
    private String position;

    public Employee() {}
    public Employee(String fullName, String position) {
        this.fullName = fullName;
        this.position = position;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + getId() +
                "fullName='" + fullName + '\'' +
                ", position='" + position + '\'' +
                '}';
    }
}
