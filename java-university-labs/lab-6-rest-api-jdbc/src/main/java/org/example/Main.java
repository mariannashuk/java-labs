package org.example;

import org.example.dao.EmployeeDAO;
import org.example.dao.ProjectDAO;
import org.example.entity.Employee;
import org.example.entity.Project;
import org.example.entity.Task;

public class Main {
    /*public static void main(String[] args) {
        ProjectDAO projectDAO = new ProjectDAO();
        EmployeeDAO employeeDAO = new EmployeeDAO();

        for (Project p : projectDAO.findAll()) {
            System.out.println(p);
        }
        for (Employee p : employeeDAO.findAll()) {
            System.out.println(p);
        }

        System.out.println("\nЗапрос 1. Проекты, начатые в текущем году");
        for (Project p : projectDAO.findAllYear()) {
            System.out.println(p);
        }


        System.out.println("\nЗапрос 2. Задачи сотрудника id=1");
        Employee emp = employeeDAO.findEntityById(1);
        if (emp != null) {
            System.out.println("Сотрудник: " + emp);
            for (Task t : employeeDAO.findEntityByTaskEmployee(emp)) {
                System.out.println("  " + t);
            }
        } else {
            System.out.println("Сотрудник с id=1 не найден");
        }

        System.out.println("\nЗапрос 3. Проект с наибольшим числом завершённых задач");
        Project top = projectDAO.findProjectByTask();
        if (top != null) {
            System.out.println(top);
        } else {
            System.out.println("Нет завершённых задач ни в одном проекте");
        }

        System.out.println("\nЗапрос 4. Сотрудники, участвовавшие более чем в одном проекте");
        for (Employee e : employeeDAO.findInMultipleProjects()) {
            System.out.println(e);
        }

        System.out.println("\nЗапрос 5. Обновление статуса задач проекта «CRM-система»");
        int updated = projectDAO.updateTaskStateByProjectName();
        System.out.println("Обновлено задач: " + updated);
    }*/

}