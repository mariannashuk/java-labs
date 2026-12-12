package org.example.entity;

import java.time.LocalDate;

public class Project extends Entity{
    private String name;
    private String customer;
    private LocalDate date;

    public Project(int id,  String name, String customer, LocalDate date) {
        setId(id);
        this.date = date;
        this.customer = customer;
        this.name = name;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    @Override
    public String toString() {
        return "Project{" +
                "id=" + getId() +
                "name='" + name + '\'' +
                ", customer='" + customer + '\'' +
                ", date=" + date +
                '}';
    }
}
