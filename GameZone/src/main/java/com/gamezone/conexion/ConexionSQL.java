package com.gamezone.conexion;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class ConexionSQL {



    private static final String URL =
        "jdbc:sqlserver://localhost:1433;"
        + "databaseName=GAMEZONE;"
        + "encrypt=true;"
        + "trustServerCertificate=true;"
        + "integratedSecurity=true";


    public static Connection conectar(){


        Connection conexion = null;


        try {


            conexion =
            DriverManager.getConnection(URL);



            System.out.println(
            "✅ Conexión realizada correctamente"
            );



        } catch(SQLException e){


            System.out.println(
            "❌ Error al conectar SQL Server"
            );


            e.printStackTrace();


        }


        return conexion;


    }


}