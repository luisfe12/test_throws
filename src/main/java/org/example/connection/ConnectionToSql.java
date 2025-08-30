package org.example.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLDataException;
import java.sql.SQLException;

public class ConnectionToSql {
    public static Connection getConnection() {
        Connection connection = null;
        final String url = "jdbc:sqlite:C:\\javaequipo\\ginmasio";
        try {
            connection = DriverManager.getConnection(url);
            System.out.println("Connection to SQLite has been established.");
        } catch (final SQLDataException e) {
            //throw new RuntimeException(e);
            System.out.println(e.getMessage());
        }catch (final SQLException e) {
            throw new RuntimeException();
        }

        return connection;
    }
}
