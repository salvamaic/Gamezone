package com.gamezone.dao;

import com.gamezone.conexion.ConexionSQL;
import com.gamezone.modelo.Videojuego;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoDAO {

    public boolean registrar(Videojuego videojuego){

        String sql="INSERT INTO Videojuego(nombre,genero,plataforma) VALUES(?,?,?)";

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,videojuego.getNombre());
            ps.setString(2,videojuego.getGenero());
            ps.setString(3,videojuego.getPlataforma());

            return ps.executeUpdate()>0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public List<Videojuego> listar(){

        List<Videojuego> lista=new ArrayList<>();

        String sql="SELECT * FROM Videojuego";

        try(Connection con=ConexionSQL.conectar();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(sql)){

            while(rs.next()){

                Videojuego v=new Videojuego();

                v.setIdVideojuego(rs.getInt("id_videojuego"));
                v.setNombre(rs.getString("nombre"));
                v.setGenero(rs.getString("genero"));
                v.setPlataforma(rs.getString("plataforma"));

                lista.add(v);

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return lista;

    }

    public Videojuego buscarPorId(int id){

        String sql="SELECT * FROM Videojuego WHERE id_videojuego=?";

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                Videojuego v=new Videojuego();

                v.setIdVideojuego(rs.getInt("id_videojuego"));
                v.setNombre(rs.getString("nombre"));
                v.setGenero(rs.getString("genero"));
                v.setPlataforma(rs.getString("plataforma"));

                return v;

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return null;

    }

    public boolean actualizar(Videojuego videojuego){

        String sql="""
                UPDATE Videojuego
                SET nombre=?,
                    genero=?,
                    plataforma=?
                WHERE id_videojuego=?
                """;

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,videojuego.getNombre());
            ps.setString(2,videojuego.getGenero());
            ps.setString(3,videojuego.getPlataforma());
            ps.setInt(4,videojuego.getIdVideojuego());

            return ps.executeUpdate()>0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public boolean eliminar(int id){

        String sql="DELETE FROM Videojuego WHERE id_videojuego=?";

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            return ps.executeUpdate()>0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

}