/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

// Importación de la clase que maneja la conexión a la base de datos
import util.ConexionBD;

// Importación de la entidad o modelo que representa la tabla almacen
import model.Almacen;

// Librerías necesarias para trabajar con JDBC
import java.sql.*;

// Librerías para trabajar con listas dinámicas de objetos
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO (Data Access Object)
 *
 * Esta clase es responsable de comunicarse con la base de datos para realizar
 * operaciones CRUD sobre la tabla "almacen".
 *
 * Create Read Update Delete
 */
public class AlmacenDAO {

    // Objeto que representa la conexión con la base de datos
    Connection conn;

    /**
     * Constructor de la clase.
     *
     * Cuando se crea un objeto AlmacenDAO, automáticamente se establece la
     * conexión con la base de datos.
     */
    public AlmacenDAO() {
        conn = ConexionBD.conectar();
    }

    /**
     * MÉTODO INSERTAR
     *
     * Inserta un nuevo registro en la tabla almacen.
     *
     * @param almacen Objeto que contiene los datos a insertar
     * @return true si la operación fue exitosa, false si ocurrió un error
     */
    public boolean insertar(Almacen almacen) {

        // Consulta SQL con parámetros preparados
        String sql = "INSERT INTO almacen(nombre, descripcion) VALUES (?, ?)";

        try {

            // PreparedStatement permite ejecutar SQL seguro
            PreparedStatement ps = conn.prepareStatement(sql);

            // Asignación de valores a los parámetros de la consulta
            ps.setString(1, almacen.getNombre());
            ps.setString(2, almacen.getDescripcion());

            // Ejecuta la consulta de inserción
            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            // En caso de error se muestra en consola
            System.out.println("Error al insertar almacen: " + e);

            return false;
        }
    }

    /**
     * MÉTODO LISTAR
     *
     * Obtiene todos los registros de la tabla almacen.
     *
     * @return lista de objetos Almacen
     */
    public List<Almacen> listar() {

        // Lista donde se almacenarán los resultados
        List<Almacen> lista = new ArrayList<>();

        // Consulta SQL
        String sql = "SELECT * FROM almacen";

        try {

            // Preparar la consulta
            PreparedStatement ps = conn.prepareStatement(sql);

            // Ejecutar la consulta
            ResultSet rs = ps.executeQuery();

            // Recorrer los resultados fila por fila
            while (rs.next()) {

                // Crear un nuevo objeto Almacen
                Almacen a = new Almacen();

                // Asignar valores desde la base de datos al objeto
                a.setIdAlmacen(rs.getInt("id_almacen"));
                a.setNombre(rs.getString("nombre"));
                a.setDescripcion(rs.getString("descripcion"));

                // Agregar el objeto a la lista
                lista.add(a);
            }

        } catch (SQLException e) {

            // Mostrar error si ocurre
            System.out.println("Error al listar almacenes: " + e);
        }

        // Retornar la lista con los resultados
        return lista;
    }

    /**
     * METODO ACTUALIZAR
     *
     * Actualiza un registro existente en la tabla almacen usando el id como
     * referencia.
     */
    public boolean actualizar(Almacen almacen) {

        String sql = "UPDATE almacen SET nombre = ?, descripcion = ? WHERE id_almacen = ?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, almacen.getNombre());
            ps.setString(2, almacen.getDescripcion());
            ps.setInt(3, almacen.getIdAlmacen());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al actualizar almacen: " + e);

            return false;
        }
    }

    /**
     * METODO ELIMINAR
     *
     * Elimina un registro de la tabla almacen según el id recibido.
     */
    public boolean eliminar(int id_Almacen) {

        String sql = "DELETE FROM almacen WHERE id_almacen = ?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id_Almacen);

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al eliminar almacen: " + e);

            return false;
        }
    }

     // =========================
     // BUSCAR POR ID
     // =========================
    public Almacen buscarPorId(int id) {

        Almacen a = new Almacen();

        String sql = "SELECT * FROM almacen WHERE id_almacen = ?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                a.setIdAlmacen(rs.getInt("id_almacen"));
                a.setNombre(rs.getString("nombre"));
                a.setDescripcion(rs.getString("descripcion"));

            }

        } catch (SQLException e) {

            System.out.println("Error al buscar almacen: " + e);

        }

        return a;
    }
}
