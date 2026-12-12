package org.example.dao;

import org.example.ConnectorDB;
import org.example.entity.Project;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO extends AbstractDAO<Integer, Project>{

    private static final String SQL_SELECT_ALL_ROWS = "SELECT * FROM projects";
    private static final String SQL_SELECT_BY_ID = "SELECT idprojects, name, customer, date_start FROM projects WHERE idprojects = ?";
    private static final String SQL_DELETE_BY_ID = "DELETE FROM projects WHERE idprojects = ?";
    private static final String SQL_CREATE_BY_ENTITY = "INSERT INTO projects(name, customer, date_start) VALUES(?, ?, ?)";
    private static final String SQL_UPDATE_BY_ENTITY =  "UPDATE projects SET name = ?, customer = ?, date_start = ? WHERE idprojects = ?";

    private static final String SQL_SELECT_BY_YEAR = "SELECT idprojects, name, customer, date_start FROM projects WHERE date_start>'2025-12-31'";
    private static final String SQL_TOP_COMPLETED_PROJECT = "SELECT idprojects, name, customer, date_start, COUNT(idtasks) AS count FROM projects " +
                    "JOIN tasks ON tasks.project = projects.idprojects " +
                    "WHERE tasks.state = 'Завершено' " +
                    "GROUP BY idprojects, name, customer, date_start " +
                    "ORDER BY count DESC LIMIT 1";
    private static final String SQL_UPDATE_TASK_STATE_BY_PROJECT_NAME =
            "UPDATE tasks JOIN projects ON projects.idprojects = tasks.project SET tasks.state = 'Завершено' WHERE projects.name = 'CRM-система' AND tasks.state != 'Завершено'";

    public List<Project> findAll(){

        List<Project> array = new ArrayList<Project>();
        try(Connection connection = ConnectorDB.getConnection();
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(SQL_SELECT_ALL_ROWS);)
        {
            while(rs.next())
            {
                array.add(new Project(rs.getInt("idprojects"), rs.getString("name"), rs.getString("customer"), rs.getDate("date_start").toLocalDate()));
            }
        }
        catch(SQLException e){
            System.err.println("Не удалось вывести все строки таблицы projects. Ошибка соединения с базой данных: " + e);
        }
        return array;
    }

    public Project findEntityById(Integer id){
        Project p = null;
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_SELECT_BY_ID);)
        {
            st.setInt(1,id);
            ResultSet rs = st.executeQuery();
            if(rs.next())
            {
               p = new Project(rs.getInt("idprojects"), rs.getString("name"), rs.getString("customer"), rs.getDate("date_start").toLocalDate());
            }
            rs.close();
        }
        catch(SQLException e){
            System.err.println("Не удалось найти объект " + id + " таблицы projects. Ошибка соединения с базой данных: " + e);
        }
        return p;

    }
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
            System.err.println("Не удалось удалить объект " + id + " таблицы projects. Ошибка соединения с базой данных: " + e);
        }
        return result;

    }
    public boolean delete(Project entity){
        int id = entity.getId();
        return delete(id);
    }
    public boolean create(Project entity){
        boolean result = false;
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_CREATE_BY_ENTITY);)
        {
            st.setString(1,entity.getName());
            st.setString(2,entity.getCustomer());
            st.setDate(3,Date.valueOf(entity.getDate()));
            if(st.executeUpdate() == 1)
            {
                result = true;
            }
        }
        catch(SQLException e){
            System.err.println("Не удалось добавить объект в таблицу projects. Ошибка соединения с базой данных: " + e);
        }
        return result;
    }
    public Project update(Project entity){
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_UPDATE_BY_ENTITY);)
        {
            st.setString(1,entity.getName());
            st.setString(2,entity.getCustomer());
            st.setDate(3,Date.valueOf(entity.getDate()));
            st.setInt(4,entity.getId());
            st.executeUpdate();
        }
        catch(SQLException e){
            System.err.println("Не удалось обновить объект в таблице projects. Ошибка соединения с базой данных: " + e);
        }
        return entity;
    }



    public List<Project> findAllYear(){

        List<Project> array = new ArrayList<Project>();
        try(Connection connection = ConnectorDB.getConnection();
            Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(SQL_SELECT_BY_YEAR);)
        {
            while(rs.next())
            {
                array.add(new Project(rs.getInt("idprojects"), rs.getString("name"), rs.getString("customer"), rs.getDate("date_start").toLocalDate()));
            }
        }
        catch(SQLException e){
            System.err.println("Не удалось вывести все проекты таблицы projects начатые в текущем году . Ошибка соединения с базой данных: " + e);
        }
        return array;
    }

    public Project findProjectByTask(){
        Project p = null;
        try(Connection connection = ConnectorDB.getConnection();
            PreparedStatement st = connection.prepareStatement(SQL_TOP_COMPLETED_PROJECT);)
        {
            ResultSet rs = st.executeQuery();
            if(rs.next())
            {
                p = new Project(rs.getInt("idprojects"), rs.getString("name"), rs.getString("customer"), rs.getDate("date_start").toLocalDate());
            }
            rs.close();
        }
        catch(SQLException e){
            System.err.println("Не удалось найти объект с наибольшим количеством выполненных задач таблицы projects. Ошибка соединения с базой данных: " + e);
        }
        return p;
    }
    public int updateTaskStateByProjectName() {
        try (Connection connection = ConnectorDB.getConnection();
             Statement st = connection.createStatement())
        {
            return st.executeUpdate(SQL_UPDATE_TASK_STATE_BY_PROJECT_NAME);
        } catch (SQLException e) {
            System.err.println("Не удалось обновить статус задач проекта. Ошибка соединения с базой данных: " + e);

        }
        return 0;
    }
}
