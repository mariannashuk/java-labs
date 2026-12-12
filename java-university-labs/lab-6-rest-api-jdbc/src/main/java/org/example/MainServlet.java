package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.dao.EmployeeDAO;
import org.example.entity.Employee;

import java.io.IOException;
import java.io.OutputStream;
import java.util.stream.Collectors;

@WebServlet("/employees/*")
public class MainServlet extends HttpServlet {

    //delete
    //http://localhost:8080/LABA_6/employees?full_name=Апельсинов Апельсин Апельсинович&position=Backend-developer

    //create or update
    /*{
    "fullName" : "Шукало Марианна Дмитриевна",
    "position" : "Backend-developer"
    }*/

    private EmployeeService employeeService;

    public MainServlet() {
        this.employeeService = new EmployeeService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        HttpSession session = req.getSession();
        if(pathInfo == null || pathInfo == "/"){
            EmployeeDAO employeeDAO = new EmployeeDAO();
            String json = employeeService.toJson(employeeDAO.findAll());
            this.outputResponse(resp, json, 200);
        }
        else {
            if(pathInfo.matches("\\/[0-9]+\\/{0,1}"))
            {
                String numberString = pathInfo.replace("/","");
                int number = Integer.parseInt(numberString);
                EmployeeDAO employeeDAO = new EmployeeDAO();
                String json = employeeService.toJson(employeeDAO.findEntityById(number));
                if(json == null){
                    this.outputResponse(resp, "Работник с таким id не найден", 404);
                }
                else
                {
                    this.outputResponse(resp, json, 200);
                }
            }
            else
            {
                this.outputResponse(resp, "Запрос сформулирован неверно", 400);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        //String fullName = req.getParameter("full_name");
       // String position = req.getParameter("position");

        if(pathInfo == null || pathInfo == "/"){
            //if(fullName != null || position != null){
                EmployeeDAO employeeDAO = new EmployeeDAO();
                String reqBody = req.getReader().lines().collect(Collectors.joining(System.lineSeparator()));
                Employee employee = this.employeeService.createEmployee(reqBody);
            if(employee != null &&  employee.getFullName() != null  && employee.getPosition() != null && !employee.getFullName().equals("") && !employee.getPosition().equals(""))
            {
                boolean isCreated = employeeDAO.create(employee);
                if(isCreated){
                    this.outputResponse(resp,"Работник внесен в БД", 200);
                }
                else{
                    this.outputResponse(resp,"Работник не внесен в БД", 400);
                }
            }
            else
            {
                 this.outputResponse(resp, "Запрос сформулирован неверно. " +
                      "\nНужно: \n PUT \\{id}employess (ФИО и должность помещаем в тело запроса)", 400);
            }
        }
        else
        {
            this.outputResponse(resp, "Запрос сформулирован неверно. " +
                    "\nНужно: \n PUT \\{id}employess (ФИО и должность помещаем в тело запроса)", 400);
        }

  }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        String fullName = req.getParameter("full_name");
        String position = req.getParameter("position");

        if(pathInfo == null || pathInfo == "/"){
            if(fullName != null || position != null){
                EmployeeDAO employeeDAO = new EmployeeDAO();
                //String reqBody = req.getReader().lines().collect(Collectors.joining(System.lineSeparator()));
                //Employee employee = this.employeeService.createEmployee(fullName, position);
                boolean isDeleted = employeeDAO.delete(new Employee(fullName, position));
                if(isDeleted){
                    this.outputResponse(resp,"Работник удален из БД", 200);
                }
                else{
                    this.outputResponse(resp,"Работник не удален из БД. Такого не нашлось в БД.", 404);
                }

            }
            else
            {
                this.outputResponse(resp, "Запрос сформулирован неверно. " +
                        "\nНужно: \n DELETE \\ employess?full_name=FullName&position=Position", 400);
            }
        }
        else
        {
            if(pathInfo.matches("\\/[0-9]+\\/{0,1}"))
            {
            String numberString = pathInfo.replace("/","");
            int number = Integer.parseInt(numberString);
            EmployeeDAO employeeDAO = new EmployeeDAO();
            boolean isDeleted = employeeDAO.delete(number);
            if(isDeleted){
                this.outputResponse(resp,"Работник удален из БД", 200);
            }
            else{
                this.outputResponse(resp,"Работник не удален из БД. Такого не нашлось в БД.", 404);
            }
            }
            else
            {
            this.outputResponse(resp, "Запрос сформулирован неверно.", 400);
            }
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        //String fullName = req.getParameter("full_name");
        //String position = req.getParameter("position");

         if(pathInfo.matches("\\/[0-9]+\\/{0,1}") /*&& (fullName != null || position != null)*/)
         {
                String numberString = pathInfo.replace("/","");
                int number = Integer.parseInt(numberString);
                EmployeeDAO employeeDAO = new EmployeeDAO();
                String reqBody = req.getReader().lines().collect(Collectors.joining(System.lineSeparator()));
                Employee employee = this.employeeService.createEmployee(reqBody);
                employee.setId(number);
             if(employee != null &&  employee.getFullName() != null  && employee.getPosition() != null && !employee.getFullName().equals("") && !employee.getPosition().equals(""))
             {
                    Employee result = employeeDAO.update(employee);
                    if(result != null){
                         this.outputResponse(resp,"Работник обновлен в БД", 200);
                    }
                    else{
                        this.outputResponse(resp,"Работник не обновлен в БД. Такого не нашлось в БД.", 404);
                    }
                }
                else
                {
                    this.outputResponse(resp, "Запрос сформулирован неверно. " +
                            "\nНужно: \n PUT \\{id} employess (ФИО и должность помещаем в тело запроса)", 400);
                }
        }
         else
         {
             this.outputResponse(resp, "Запрос сформулирован неверно. " +
                     "\nНужно: \n PUT \\{id} employess (ФИО и должность помещаем в тело запроса)", 400);
         }

    }

    private void outputResponse(HttpServletResponse resp, String payload, int status){
        resp.setHeader("Content-Type", "application/json");
        try{
            resp.setStatus(status);
            if(payload != null){
                OutputStream outputStream = resp.getOutputStream();
                outputStream.write(payload.getBytes());
                outputStream.flush();
            }

        }
        catch(IOException e){
            e.printStackTrace();
        }
    }
}
