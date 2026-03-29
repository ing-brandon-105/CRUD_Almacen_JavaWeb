/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import util.ConexionBD;
import model.Almacen;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlmacenDAO {
    Connection conn;

    public AlmacenDAO() { 
        conn = ConexionBD.conectar();
    }
    
    public boolean insertar(Almacen almacen) {

        String sql = "INSERT INTO almacen(nombre, descripcion) VALUES (?, ?)";

    try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, almacen.getNombre());
            ps.setString(2, almacen.getDescripcion());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Error al insertar almacen: " + e);

            return false;
        }
    }

}