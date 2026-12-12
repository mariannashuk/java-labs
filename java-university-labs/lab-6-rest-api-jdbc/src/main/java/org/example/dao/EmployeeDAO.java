package org.example.dao;

import org.example.ConnectorDB;
import org.example.entity.Employee;
import org.example.entity.Project;
import org.example.entity.Task;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class EmployeeDAO extends AbstractDAO<Integer, Employee>{

    private AtomicInteger key = null;

    private static final String SQL_FIND_ID = "SELECT MAX(idemployees) FROM employees";
    private static final String SQL_SELECT_ALL_ROWS = "SELECT * FROM employees";
    private static final String SQL_SELECT_BY_ID = "SELECT idemployees, full_name, position FROM employees WHERE idemployees = ?";
    private static final String SQL_DELETE_BY_ID = "DELETE FROM employees WHERE idemployees = ?";
    private static final String SQL_DELETE_BY_FULL_NAME = "DELETE FROM employees WHERE full_name = ? AND position = ?";
    private static final String SQL_CREATE_BY_ENTITY = "INSERT INTO employees(idemployees, full_name, position) VALUES(?, ?, ?)";
    private static final String SQL_UPDATE_BY_ENTITY =  "UPDATE employees SET full_name = ?, position = ? WHERE idemployees = ?";

    /*private static final String SQL_SELECT_BY_TASKS_EMPLOYEE = "SELECT idtasks, project, employee, state, description FROM tasks WHERE employee = ?";
    private static final String SQL_IN_MULTIPLE_PROJECTS =
            "SELECT employees.idemployees, employees.full_name, employees.position " +
                    "FROM employees " +
                    "JOIN tasks ON tasks.employee = employees.idemployees " +
                    "GROUP BY employees.idemployees, employees.full_name, employees.position " +
                    "HAVING COUNT(DISTINCT tasks.project) > 1";*/

    public EmployeeDAO() {
       findId();
    }

    public void findId() {
        try(Connection connection = ConnectorDB.getConnection();
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(SQL_FIND_ID);)
        {
            if(rs.next())
            {
                key = new AtomicInteger(rs.getInt(1));
            }
        }
        catch(SQLException e){
            System.err.println("Не удалось вывести все строки таблицы employees. Ошибка соединения с базой данных: " + e);
        }
    }

    @Override
    public List<Employee> findAll()
    {
        List<Employee> array = new ArrayList<Employee>();
        try(Connection connection = ConnectorDB.getConnection();
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(SQL_SELECT_ALL_ROWS);)
        {
            while(rs.next())
            {
                Employee p = new Employee(rs.getString("full_name"), rs.getString("position"));
                p.setId(rs.getInt("idemployees"));
                array.add(p);
            }
        }
        catch(SQLException e){
            System.err.println("Не удалось вывести все строки таблицы employees. Ошибка соединения с базой данных: " + e);
        }
        return array;
    }
    @Override
    public Employee findEntityById(Integer id){
        Employee p = null;
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_SELECT_BY_ID);)
        {
            st.setInt(1,id);
            ResultSet rs = st.executeQuery();
            if(rs.next())
            {
                p = new Employee(rs.getString("full_name"), rs.getString("position"));
                p.setId(rs.getInt("idemployees"));
            }
            rs.close();
        }
        catch(SQLException e){
            System.err.println("Не удалось найти объект с id = " + id + " в таблице employees. Ошибка соединения с базой данных: " + e);
        }
        return p;
    }
    @Override
    public boolean delete(Integer id){
        boolean result = false;
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_DELETE_BY_ID);)
        {
            st.setInt(1,id);
            if(st.executeUpdate() == 1)
            {
                result = true;
            }
        }
        catch(SQLException e){
            System.err.println("Не удалось удалить объект с id = " + id + " в таблице employees. Ошибка соединения с базой данных: " + e);
        }
        return result;
   }
    @Override
    public boolean delete(Employee entity){
        boolean result = false;
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_DELETE_BY_FULL_NAME);)
        {
            st.setString(1, entity.getFullName());
            st.setString(2, entity.getPosition());
            if(st.executeUpdate() == 1)
            {
                result = true;
            }
        }
        catch(SQLException e){
            System.err.println("Не удалось удалить объект с full_name = " + entity.getFullName() + "и с position = "  + entity.getPosition() + "в таблице employees. Ошибка соединения с базой данных: " + e);
        }
        return result;
    }
    @Override
    public boolean create(Employee entity){
        boolean result = false;
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_CREATE_BY_ENTITY);)
        {
            st.setInt(1, key.incrementAndGet());
            st.setString(2,entity.getFullName());
            st.setString(3,entity.getPosition());
            if(st.executeUpdate() == 1)
            {
                result = true;
            }
        }
        catch(SQLException e){
            System.err.println("Не удалось вставить объект в таблицу employees. Ошибка соединения с базой данных: " + e);
        }
        return result;
    }
    @Override
    public Employee update(Employee entity){
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_UPDATE_BY_ENTITY);)
        {
            st.setString(1,entity.getFullName());
            st.setString(2,entity.getPosition());
            st.setInt(3,entity.getId());
            st.executeUpdate();
        }
        catch(SQLException e){
            System.err.println("Не удалось обновить объект с id = " + entity.getId() + " в таблице employees. Ошибка соединения с базой данных: " + e);
        }
        return entity;
    }

    /*public ArrayList<Task> findEntityByTaskEmployee(Employee entity){
        ArrayList<Task> array = new ArrayList<Task>();;
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_SELECT_BY_TASKS_EMPLOYEE);)
        {
            st.setInt(1,entity.getId());
            ResultSet rs = st.executeQuery();
            while(rs.next())
            {
                array.add(new Task(
                        rs.getInt("idtasks"),
                        rs.getInt("project"),
                        rs.getInt("employee"),
                        rs.getString("state"),
                        rs.getString("description")));
            }
            rs.close();
        }
        catch(SQLException e){
            System.err.println("Не удалось найти все задачи сотрудника " + entity.getFullName() + " в таблице tasks. Ошибка соединения с базой данных: " + e);
        }
        return array;
    }

    public ArrayList<Employee> findInMultipleProjects() {
        ArrayList<Employee> array = new ArrayList<>();
        try (Connection connection = ConnectorDB.getConnection();
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(SQL_IN_MULTIPLE_PROJECTS)) {

            while (rs.next()) {
                Employee p = new Employee(rs.getString("full_name"), rs.getString("position"));
                p.setId(rs.getInt("idemployees"));
                array.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Не удалось найти сотрудников, участвовавших более чем в одном проекте. " +
                    "Ошибка соединения с базой данных: " + e);
        }
        return array;
    }*/
}
