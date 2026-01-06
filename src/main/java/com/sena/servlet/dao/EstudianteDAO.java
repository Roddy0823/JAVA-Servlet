package com.sena.servlet.dao;

import com.sena.servlet.model.Estudiante;
import com.sena.servlet.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) para la entidad Estudiante.
 * Gestiona todas las operaciones CRUD contra la base de datos.
 */
public class EstudianteDAO {

    /**
     * Constructor que asegura que la tabla exista al instanciar el DAO.
     */
    public EstudianteDAO() {
        crearTablaSiNoExiste();
    }

    /**
     * Crea la tabla 'estudiantes' en la base de datos si no existe.
     */
    private void crearTablaSiNoExiste() {
        String sql = "CREATE TABLE IF NOT EXISTS estudiantes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "correo TEXT NOT NULL, " +
                "semestre INTEGER NOT NULL)";
        try (Connection conn = ConexionBD.getConexion();
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Inserta un nuevo estudiante en la base de datos.
     * 
     * @param estudiante Objeto Estudiante a guardar.
     */
    public void agregarEstudiante(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes(nombre, correo, semestre) VALUES(?, ?, ?)";
        try (Connection conn = ConexionBD.getConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, estudiante.getNombre());
            pstmt.setString(2, estudiante.getCorreo());
            pstmt.setInt(3, estudiante.getSemestre());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al agregar estudiante: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Obtiene una lista de todos los estudiantes registrados.
     * 
     * @return Lista de objetos Estudiante.
     */
    public List<Estudiante> obtenerTodos() {
        List<Estudiante> estudiantes = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";
        try (Connection conn = ConexionBD.getConexion();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Estudiante estudiante = new Estudiante();
                estudiante.setId(rs.getInt("id"));
                estudiante.setNombre(rs.getString("nombre"));
                estudiante.setCorreo(rs.getString("correo"));
                estudiante.setSemestre(rs.getInt("semestre"));
                estudiantes.add(estudiante);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener estudiantes: " + e.getMessage());
            e.printStackTrace();
        }
        return estudiantes;
    }

    /**
     * Obtiene un estudiante por su ID.
     * 
     * @param id ID del estudiante.
     * @return Objeto Estudiante o null si no existe.
     */
    public Estudiante obtenerPorId(int id) {
        Estudiante estudiante = null;
        String sql = "SELECT * FROM estudiantes WHERE id = ?";
        try (Connection conn = ConexionBD.getConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    estudiante = new Estudiante();
                    estudiante.setId(rs.getInt("id"));
                    estudiante.setNombre(rs.getString("nombre"));
                    estudiante.setCorreo(rs.getString("correo"));
                    estudiante.setSemestre(rs.getInt("semestre"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return estudiante;
    }

    /**
     * Actualiza los datos de un estudiante existente.
     * 
     * @param estudiante Objeto con los nuevos datos.
     */
    public void actualizarEstudiante(Estudiante estudiante) {
        String sql = "UPDATE estudiantes SET nombre = ?, correo = ?, semestre = ? WHERE id = ?";
        try (Connection conn = ConexionBD.getConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, estudiante.getNombre());
            pstmt.setString(2, estudiante.getCorreo());
            pstmt.setInt(3, estudiante.getSemestre());
            pstmt.setInt(4, estudiante.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Elimina un estudiante por su ID.
     * 
     * @param id ID del estudiante a eliminar.
     */
    public void eliminarEstudiante(int id) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (Connection conn = ConexionBD.getConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
