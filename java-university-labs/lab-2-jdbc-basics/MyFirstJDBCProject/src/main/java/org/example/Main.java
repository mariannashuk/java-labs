package org.example;

import java.sql.*;
import java.util.ArrayList;

public class Main {

    public static ArrayList<CountryLanguage> getData()
    {
        ArrayList<CountryLanguage> array = new ArrayList<CountryLanguage>();
        int c = 0;
        try (Connection connection = ConnectorDB.getConnection();
             Statement st = connection.createStatement();)
        {
            ResultSet rs = st.executeQuery("SELECT * FROM countrylanguage");
            while(rs.next())
            {
                array.add(new CountryLanguage(rs.getString("CountryCode"),rs.getString("Language"),rs.getBoolean("IsOfficial"), rs.getDouble("Percentage")));
            }
            st.close();
            connection.close();
        }
        catch(SQLException e){
            System.err.println("Ошибка соединения с базой данных: " + e);
        }
        printAll(array);
        return array;
    }

    public static void printAll(ArrayList<CountryLanguage> a)
    {
        for(CountryLanguage c : a)
        {System.out.println(c.toString());}
    }

    public static int newRecords()
    {
        ArrayList<CountryLanguage> array = new ArrayList<CountryLanguage>();
        int count = 0;
        try (Connection connection = ConnectorDB.getConnection();
             Statement stt = connection.createStatement();)
        {
            count = stt.executeUpdate("INSERT INTO countrylanguage(CountryCode, Language, IsOfficial, Percentage) " +
                    "VALUES ('BLR', 'Be', 'T', 0.1), ('BLR', 'Bebe', 'T', 89.03)");
            ResultSet rs = stt.executeQuery("SELECT * FROM countrylanguage");
            while(rs.next())
            {
                array.add(new CountryLanguage(rs.getString("CountryCode"),rs.getString("Language"),rs.getBoolean("IsOfficial"), rs.getDouble("Percentage")));
            }
            stt.close();
            connection.close();
        }
        catch(SQLException e){
            System.err.println("Ошибка соединения с базой данных: " + e);
        }
        printAll(array);
        System.out.println("Количество затронутых строк: " + count);
        return count;
    }

    public static int newFiveRecords()
    {
        int count = 0;
        ArrayList<CountryLanguage> array = new ArrayList<CountryLanguage>();
        for(int i =0;i<5;i++)
        {
            array.add(new CountryLanguage("ABW","b" + i, true, 1.1));
        }
        try{
            InsertDB insertDB = new InsertDB();
            PreparedStatement ps = insertDB.getPreparedStatement();
            for(CountryLanguage a : array)
            {
                count += insertDB.insertCountryLanguage(ps,a);
            }
            insertDB.closeStatement(ps);
        }
        catch(SQLException e){
            System.err.println("Ошибка соединения с базой данных: " + e);
        }
        printAll(getData());

        System.out.println("Количество затронутых строк: " + count);
        return count;
    }

    public static void main(String[] args) {

        ArrayList<CountryLanguage> array = getData();
        newRecords();
        //newFiveRecords();
    }
}