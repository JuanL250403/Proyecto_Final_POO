package org.catedra.utils;

import java.sql.*;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/papeleriadb";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConexion(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        }catch(ClassNotFoundException e){
            throw new RuntimeException("No se encontró el driver JDBC de MySQL.", e);
        } catch (SQLException es){
            throw new RuntimeException("No se encontró el driver JDBC de MySQL.", es);
        }

    }
}
