package com.sena.servlet.controller;

import com.sena.servlet.dao.EstudianteDAO;
import com.sena.servlet.model.Estudiante;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet controlador para gestionar las peticiones web relacionadas con
 * estudiantes.
 * Mapea a la raíz ("/") para simplificar el ejemplo.
 */
@WebServlet("/")
public class EstudianteServlet extends HttpServlet {
    private EstudianteDAO estudianteDAO;

    /**
     * Inicializa el DAO cuando el Servlet se carga.
     */
    public void init() {
        estudianteDAO = new EstudianteDAO();
    }

    /**
     * Maneja las peticiones POST (Creación y Actualización).
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();
        if (action == null)
            action = "";

        switch (action) {
            case "/insertar":
                insertarEstudiante(request, response);
                break;
            case "/actualizar":
                actualizarEstudiante(request, response);
                break;
            default:
                listarEstudiantes(request, response);
                break;
        }
    }

    /**
     * Maneja las peticiones GET (Lectura, Borrado y Formularios).
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();
        if (action == null)
            action = "";

        switch (action) {
            case "/nuevo":
                mostrarFormularioNuevo(request, response);
                break;
            case "/insertar":
                insertarEstudiante(request, response);
                break;
            case "/eliminar":
                eliminarEstudiante(request, response);
                break;
            case "/editar":
                mostrarFormularioEdicion(request, response);
                break;
            default:
                listarEstudiantes(request, response);
                break;
        }
    }

    /**
     * Obtiene la lista de estudiantes y la envía a la vista JSP.
     */
    private void listarEstudiantes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Estudiante> listaEstudiantes = estudianteDAO.obtenerTodos();
        request.setAttribute("listaEstudiantes", listaEstudiantes);
        request.getRequestDispatcher("estudiante-lista.jsp").forward(request, response);
    }

    /**
     * Muestra el formulario para registrar un nuevo estudiante.
     */
    private void mostrarFormularioNuevo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("estudiante-formulario.jsp").forward(request, response);
    }

    /**
     * Muestra el formulario para editar un estudiante existente.
     */
    private void mostrarFormularioEdicion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Estudiante estudianteExistente = estudianteDAO.obtenerPorId(id);
        request.setAttribute("estudiante", estudianteExistente);
        request.getRequestDispatcher("estudiante-formulario.jsp").forward(request, response);
    }

    /**
     * Lee los datos del formulario y guarda el nuevo estudiante en la BD.
     */
    private void insertarEstudiante(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        int semestre = Integer.parseInt(request.getParameter("semestre"));

        Estudiante nuevoEstudiante = new Estudiante(nombre, correo, semestre);
        estudianteDAO.agregarEstudiante(nuevoEstudiante);
        // Redireccionar al listado principal para evitar reenvío de formulario
        response.sendRedirect("lista");
    }

    /**
     * Actualiza un estudiante existente.
     */
    private void actualizarEstudiante(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");
        int semestre = Integer.parseInt(request.getParameter("semestre"));

        Estudiante estudiante = new Estudiante(id, nombre, correo, semestre);
        estudianteDAO.actualizarEstudiante(estudiante);
        response.sendRedirect("lista");
    }

    /**
     * Elimina un estudiante.
     */
    private void eliminarEstudiante(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        estudianteDAO.eliminarEstudiante(id);
        response.sendRedirect("lista");
    }
}
