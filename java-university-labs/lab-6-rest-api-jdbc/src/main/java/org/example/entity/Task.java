package org.example.entity;

public class Task extends Entity{
    private int project;
    private int employee;
    private String state;
    private String description;

    public Task(int id, int project, int employee, String state, String description) {
        setId(id);
        this.project = project;
        this.employee = employee;
        this.state = state;
        this.description = description;
    }

    public int getProject() {
        return project;
    }

    public void setProject(int project) {
        this.project = project;
    }

    public int getEmployee() {
        return employee;
    }

    public void setEmployee(int employee) {
        this.employee = employee;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + getId() +
                "project=" + project +
                ", employee=" + employee +
                ", state='" + state +
                ", description='" + description + '\'' +
                '}';
    }
}
