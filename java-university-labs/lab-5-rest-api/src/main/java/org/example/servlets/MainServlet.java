package org.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.StudentService;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class MainServlet extends HttpServlet {

    private StudentService studentservice;

    public MainServlet() {
        this.studentservice = new StudentService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String jsonResponse = this.studentservice.findAllStudents();
        outputResponse(resp, jsonResponse,200);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       String reqBody = req.getReader().lines().collect(Collectors.joining(System.lineSeparator()));

       int rc = HttpServletResponse.SC_OK;
       boolean res = this.studentservice.createStudent(reqBody);
       if(!res){
           rc = HttpServletResponse.SC_BAD_REQUEST;
       }
       this.outputResponse(resp,null, rc);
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
