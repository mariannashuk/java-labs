package org.example;

import com.google.gson.Gson;
import org.example.entity.Employee;

public class EmployeeService {

    public Employee createEmployee(String jsonPayload){
        if(jsonPayload == null) return null;
        Gson gson = new Gson();
        Employee employee = null;
        try{
            employee = (Employee) gson.fromJson(jsonPayload, Employee.class);
        }
        catch(Exception e){}
        return employee;
    }

    public String toJson(Object list){
        if(list == null) return null;
        Gson gson = new Gson();
        String json = null;
        try{
            json = gson.toJson(list);
        }
        catch(Exception e) {}
        return json;
    }
}
