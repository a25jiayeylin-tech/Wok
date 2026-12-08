package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    /**
     * Clase Singleton que gestiona la conexión a la base de datos.
     * Solo permite una única conexión en toda la aplicación.
     */
    private static DBConnection instance;
    private Connection connection;

    private static final String URL = "jdbc:mysql://localhost:3306/wok";
    private static final String USER = "admin";
    private static final String PASSWORD = "1234";

    // Constructor privat
    /**
     * Constructor privado para evitar crear múltiples instancias.
     * Establece la conexión con la base de datos.
     */
    private DBConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexió establerta correctament");
        } catch (SQLException e) {
            throw new RuntimeException("Error connectant a la BBDD", e);
        } catch (ClassNotFoundException e){
            throw new RuntimeException("No se encuentra la clase del Drivers");
        }
    }

    // Punt d'accés global
    /**
     * Devuelve la única instancia de la conexión
     *
     */
    public static DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}