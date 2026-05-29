package util;

import java.sql.*;

public class Conexao {
    public static Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/registro",
                    "root",
                    "root123"
            );
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
