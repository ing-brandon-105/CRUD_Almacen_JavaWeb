package controller;

import dao.AlmacenDAO;
import model.Almacen;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AlmacenServlet")
public class AlmacenServlet extends HttpServlet {

    AlmacenDAO dao = new AlmacenDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        switch (accion) {

            case "listar":
                listar(request, response);
                break;

            case "eliminar":
                eliminar(request, response);
                break;

            case "editar":
                editar(request, response);
                break;

            default:
                listar(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        switch (accion) {

            case "insertar":
                insertar(request, response);
                break;

            case "actualizar":
                actualizar(request, response);
                break;
        }
    }

    // =========================
    // METODO LISTAR
    // =========================
    private void listar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Almacen> lista = dao.listar();

        request.setAttribute("listaAlmacenes", lista);

        request.getRequestDispatcher("listarAlmacen.jsp").forward(request, response);
    }

    // =========================
    // METODO INSERTAR
    // =========================
    private void insertar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");

        Almacen a = new Almacen();

        a.setNombre(nombre);
        a.setDescripcion(descripcion);

        dao.insertar(a);

        response.sendRedirect("AlmacenServlet?accion=listar");
    }

    // =========================
    // METODO ACTUALIZAR
    // =========================
    private void actualizar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");

        Almacen a = new Almacen();

        a.setIdAlmacen(id);
        a.setNombre(nombre);
        a.setDescripcion(descripcion);

        dao.actualizar(a);

        response.sendRedirect("AlmacenServlet?accion=listar");
    }

    // =========================
    // METODO ELIMINAR
    // =========================
    private void eliminar(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        dao.eliminar(id);

        response.sendRedirect("AlmacenServlet?accion=listar");
    }

     // =========================
     // METODO EDITAR
    // =========================
    private void editar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Almacen almacen = dao.buscarPorId(id);

        request.setAttribute("almacen", almacen);

        request.getRequestDispatcher("editarAlmacen.jsp").forward(request, response);

    }
}
