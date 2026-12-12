package org.example;

import javax.smartcardio.Card;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertDB {
    private final static String SQL_INSERT = "INSERT INTO countrylanguage(CountryCode, Language, IsOfficial, Percentage) VALUES(?,?,?,?)";
    private Connection connect;

    public InsertDB() throws SQLException {
        connect = ConnectorDB.getConnection();
    }

    public PreparedStatement getPreparedStatement(){
        PreparedStatement ps = null;
        try {
            ps = connect.prepareStatement(SQL_INSERT);
        }
        catch (SQLException e) {
            System.err.println("Ошибка соединения с базой данных: " + e);
        }
        return ps;
    }

    public static int insertCountryLanguage(PreparedStatement ps, CountryLanguage c)
    {
        int cc = 0;
        try {
            ps.setString(1, c.getCountryCode());
            ps.setString(2, c.getLanguage());
            ps.setString(3, c.isOfficial());
            ps.setDouble(4, c.getPercentage());
            cc = ps.executeUpdate();
        }
        catch (SQLException e) {
            System.err.println("Ошибка соединения с базой данных: " + e);
        }
        return cc;
    }

    public void closeStatement(PreparedStatement ps) {
        if (ps != null) {
            try {
                ps.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
