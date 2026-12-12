package org.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;

import static org.example.main.TextReview.*;

@WebServlet("/path")
public class MainServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String text = request.getParameter("text");
        response.setContentType("text/html");
        response.setCharacterEncoding("utf-8");
        if(text.isEmpty()){
            request.setAttribute("error", "Заполните все пустые поля");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
        else
        {
            request.setAttribute("text", text);
            ArrayList<String> array = makeSentences(text);
            String result = "";
            for(String s : array){
                int countVowels = getLettersCount(s, patternVowels);
                int countConsonants = getLettersCount(s, patternConsonants);
                String line = String.format(
                        "<p><span style=\"font-weight:600;\">Предложение:</span> %s </p> <p><span style=\"font-weight:600;\">Количество согласных букв:</span> %d </p> <p><span style=\"font-weight:600;\">Количество гласных букв:</span> %d </p><br>",
                        s, countConsonants, countVowels);
                result += line;
            }
            request.setAttribute("text", text);
            request.setAttribute("result", result);
            request.getRequestDispatcher("result.jsp").forward(request, response);
        }
    }
}
