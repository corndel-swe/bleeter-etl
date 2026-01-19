package db;


import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class SqliteDB {
    private static final Dotenv dotenv = Dotenv.load();

    public static Connection getConnection() throws SQLException {
        var dbUrl = dotenv.get("DB_URL");

        if (dbUrl == null) {
            throw new RuntimeException("DB_URL ENVIRONMENT VARIABLE NOT FOUND");
        }

        return DriverManager.getConnection(dbUrl);
    }
}