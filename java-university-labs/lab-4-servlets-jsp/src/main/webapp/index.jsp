<%@page contentType="text/html" pageEncoding="UTF-8" isELIgnored="false" %>
<html>
    <body style="font-family: Inter; width:1000px;">
        <form method="POST" action="path">
           <h1 style="margin-bottom:20px;">29 вариант. Найти, каких букв, гласных или согласных, больше в каждом предложении
               текста. </h1>
            <p>Введите текст:</p>
            <textarea  style="margin-bottom:20px;" name="text" minHeight="200px" minWidth="300px"></textarea>
            <br><input style="border:none; background:#000000; color:#FFFFFF;" type="submit" name="Submit">
        </form>
        <p>${error}</p>
    </body>
</html>
