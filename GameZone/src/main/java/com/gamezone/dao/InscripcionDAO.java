package com.gamezone.dao;

import com.gamezone.conexion.ConexionSQL;
import com.gamezone.modelo.Inscripcion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InscripcionDAO {

    public boolean registrar(Inscripcion inscripcion){

        String sql = "INSERT INTO Inscripcion(fecha_inscripcion,id_equipo,id_torneo) VALUES(?,?,?)";

        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setDate(1, Date.valueOf(inscripcion.getFechaInscripcion()));
            ps.setInt(2, inscripcion.getIdEquipo());
            ps.setInt(3, inscripcion.getIdTorneo());

            return ps.executeUpdate() > 0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public List<Inscripcion> listar(){

        List<Inscripcion> lista = new ArrayList<>();

        String sql = "SELECT * FROM Inscripcion";

        try(Connection con = ConexionSQL.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){

                Inscripcion i = new Inscripcion();

                i.setIdInscripcion(rs.getInt("id_inscripcion"));
                i.setFechaInscripcion(rs.getDate("fecha_inscripcion").toLocalDate());
                i.setIdEquipo(rs.getInt("id_equipo"));
                i.setIdTorneo(rs.getInt("id_torneo"));

                lista.add(i);

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return lista;

    }

    public Inscripcion buscarPorId(int id){

        String sql = "SELECT * FROM Inscripcion WHERE id_inscripcion=?";

        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){

                Inscripcion i = new Inscripcion();

                i.setIdInscripcion(rs.getInt("id_inscripcion"));
                i.setFechaInscripcion(rs.getDate("fecha_inscripcion").toLocalDate());
                i.setIdEquipo(rs.getInt("id_equipo"));
                i.setIdTorneo(rs.getInt("id_torneo"));

                return i;

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return null;

    }

    public boolean actualizar(Inscripcion inscripcion){

        String sql = """
                UPDATE Inscripcion
                SET fecha_inscripcion=?,
                    id_equipo=?,
                    id_torneo=?
                WHERE id_inscripcion=?
                """;

        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setDate(1, Date.valueOf(inscripcion.getFechaInscripcion()));
            ps.setInt(2, inscripcion.getIdEquipo());
            ps.setInt(3, inscripcion.getIdTorneo());
            ps.setInt(4, inscripcion.getIdInscripcion());

            return ps.executeUpdate() > 0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public boolean eliminar(int id){

        String sql = "DELETE FROM Inscripcion WHERE id_inscripcion=?";

        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1,id);

            return ps.executeUpdate() > 0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

}