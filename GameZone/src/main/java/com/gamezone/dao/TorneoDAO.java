package com.gamezone.dao;


import com.gamezone.conexion.ConexionSQL;
import com.gamezone.modelo.Torneo;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class TorneoDAO {



    public boolean registrar(Torneo torneo){


        String sql =
        """
        INSERT INTO Torneo
        (nombre,fecha_inicio,premio,estado,id_videojuego)
        VALUES(?,?,?,?,?)
        """;



        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){



            ps.setString(1, torneo.getNombre());


            ps.setDate(
            2,
            Date.valueOf(torneo.getFechaInicio())
            );


            ps.setDouble(
            3,
            torneo.getPremio()
            );


            ps.setString(
            4,
            torneo.getEstado()
            );


            ps.setInt(
            5,
            torneo.getIdVideojuego()
            );



            return ps.executeUpdate()>0;



        }catch(SQLException e){

            e.printStackTrace();

            return false;

        }


    }







    public List<Torneo> listar(){


        List<Torneo> lista = new ArrayList<>();


        String sql="SELECT * FROM Torneo";



        try(Connection con=ConexionSQL.conectar();

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery(sql)){



            while(rs.next()){



                Torneo t = new Torneo();



                t.setIdTorneo(
                rs.getInt("id_torneo")
                );



                t.setNombre(
                rs.getString("nombre")
                );



                t.setFechaInicio(
                rs.getDate("fecha_inicio")
                .toLocalDate()
                );


                t.setPremio(
                rs.getDouble("premio")
                );


                t.setEstado(
                rs.getString("estado")
                );


                t.setIdVideojuego(
                rs.getInt("id_videojuego")
                );



                lista.add(t);



            }



        }catch(SQLException e){

            e.printStackTrace();

        }



        return lista;


    }


}