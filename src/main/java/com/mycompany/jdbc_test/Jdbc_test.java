package com.mycompany.jdbc_test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class Jdbc_test {

    public static void main(String[] args) {
        // Datos de conexión
        String url = "jdbc:mysql://localhost:3306/jdbc_test"; 
        String user = "root"; 
        String password = ""; 

        try {
            // 1. Conectar a la base de datos
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado a la base de datos.");

            // 2. Crear tabla "usuarios" si no existe
            String createTableSQL = """
                CREATE TABLE IF NOT EXISTS usuarios (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nombre VARCHAR(100) NOT NULL,
                    email VARCHAR(100) UNIQUE NOT NULL,
                    password VARCHAR(100) NOT NULL
                )
            """;
            Statement stmt = conn.createStatement();
            stmt.execute(createTableSQL);
            System.out.println("Tabla 'usuarios' lista.");

            // 3. INSERTAR un usuario
            String insertSQL = "INSERT INTO usuarios (nombre, email, password) VALUES (?, ?, ?)";
            PreparedStatement pstmtInsert = conn.prepareStatement(insertSQL);
            pstmtInsert.setString(1, "Ana Pérez");
            pstmtInsert.setString(2, "ana@example.com");
            pstmtInsert.setString(3, "12345");
            pstmtInsert.executeUpdate();
            System.out.println("Usuario insertado.");

            // 4. LEER usuarios
            System.out.println("Usuarios registrados:");
            mostrarUsuarios(conn);

            // 5. ACTUALIZAR un usuario (ejemplo: cambiar la contraseña de Ana)
            String updateSQL = "UPDATE usuarios SET password=? WHERE email=?";
            PreparedStatement pstmtUpdate = conn.prepareStatement(updateSQL);
            pstmtUpdate.setString(1, "nuevaClaveSegura");
            pstmtUpdate.setString(2, "ana@example.com");
            int rowsUpdated = pstmtUpdate.executeUpdate();
            if (rowsUpdated > 0) {
                System.out.println("Usuario actualizado.");
            }

            // Mostrar después de la actualización
            System.out.println("Usuarios después de actualizar:");
            mostrarUsuarios(conn);

            // 6. ELIMINAR un usuario (ejemplo: eliminar a Ana)
            String deleteSQL = "DELETE FROM usuarios WHERE email=?";
            PreparedStatement pstmtDelete = conn.prepareStatement(deleteSQL);
            pstmtDelete.setString(1, "ana@example.com");
            int rowsDeleted = pstmtDelete.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Usuario eliminado.");
            }

            // Mostrar después de la eliminación
            System.out.println("Usuarios después de eliminar:");
            mostrarUsuarios(conn);

            // 7. Cerrar conexión
            conn.close();
            System.out.println("Conexión cerrada.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Método auxiliar para listar usuarios
    private static void mostrarUsuarios(Connection conn) {
        try {
            String querySQL = "SELECT * FROM usuarios";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(querySQL);
            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("email");
                String pass = rs.getString("password");
                System.out.println(id + " - " + nombre + " - " + correo + " - " + pass);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
