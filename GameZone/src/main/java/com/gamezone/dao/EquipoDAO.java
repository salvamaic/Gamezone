package com.gamezone.dao;

import com.gamezone.conexion.ConexionSQL;
import com.gamezone.modelo.Equipo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {

    public boolean registrar(Equipo equipo){

        String sql = "INSERT INTO Equipo(nombre_equipo,fecha_creacion) VALUES(?,?)";

        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1,equipo.getNombreEquipo());
            ps.setDate(2,Date.valueOf(equipo.getFechaCreacion()));

            return ps.executeUpdate()>0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public List<Equipo> listar(){

        List<Equipo> lista = new ArrayList<>();

        String sql="SELECT * FROM Equipo";

        try(Connection con=ConexionSQL.conectar();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(sql)){

            while(rs.next()){

                Equipo e=new Equipo();

                e.setIdEquipo(rs.getInt("id_equipo"));
                e.setNombreEquipo(rs.getString("nombre_equipo"));
                e.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());

                lista.add(e);

            }

        }catch(SQLException ex){
            ex.printStackTrace();
        }

        return lista;

    }

    public Equipo buscarPorId(int id){

        String sql="SELECT * FROM Equipo WHERE id_equipo=?";

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                Equipo e=new Equipo();

                e.setIdEquipo(rs.getInt("id_equipo"));
                e.setNombreEquipo(rs.getString("nombre_equipo"));
                e.setFechaCreacion(rs.getDate("fecha_creacion").toLocalDate());

                return e;

            }

        }catch(SQLException ex){
            ex.printStackTrace();
        }

        return null;

    }

    public boolean actualizar(Equipo equipo){

        String sql="""
                UPDATE Equipo
                SET nombre_equipo=?,
                    fecha_creacion=?
                WHERE id_equipo=?
                """;

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,equipo.getNombreEquipo());
            ps.setDate(2,Date.valueOf(equipo.getFechaCreacion()));
            ps.setInt(3,equipo.getIdEquipo());

            return ps.executeUpdate()>0;

        }catch(SQLException ex){
            ex.printStackTrace();
            return false;
        }

    }

    public boolean eliminar(int id){

        String sql="DELETE FROM Equipo WHERE id_equipo=?";

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            return ps.executeUpdate()>0;

        }catch(SQLException ex){
            ex.printStackTrace();
            return false;
        }

    }

}