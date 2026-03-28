/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package test;

import java.sql.Connection;
import util.ConexionBD;

/**
 *
 * @author BRAND
 */
public class TestConexion {
    
     public static void main(String[] args) {

        Connection con = ConexionBD.conectar();

        if(con != null){
            System.out.println("Conexion establecida correctamente con la base de datos");
        }else{
            System.out.println("No se pudo conectar con la base de datos");
        }

    }
}
