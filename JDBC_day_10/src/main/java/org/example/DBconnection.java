package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.io.InputStream;


public class DBconnection {
    public static Connection getConnection(){
        try {
            Properties prop = new Properties();
            InputStream input = DBconnection.class
                    .getClassLoader()
                    .getResourceAsStream("db.properties");
            prop.load(input);
            String url = prop.getProperty("db.url");
            String username = prop.getProperty("db.username");
            String password = prop.getProperty("db.password");
            return DriverManager.getConnection(url, username, password);
        }
        catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
