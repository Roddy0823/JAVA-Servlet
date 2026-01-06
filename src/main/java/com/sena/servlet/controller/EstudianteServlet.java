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
            default:
                listarEstudiantes(request, response);
                break;
        }
    }

    /**
     * Maneja las peticiones GET (Lectura y Formularios).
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
}
