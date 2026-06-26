package com.gamezone.dao;

import com.gamezone.conexion.ConexionSQL;
import com.gamezone.modelo.Jugador;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JugadorDAO {

    public boolean registrar(Jugador jugador){

        String sql = "INSERT INTO Jugador(nickname,nivel,puntos,id_usuario) VALUES(?,?,?,?)";

        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setString(1, jugador.getNickname());
            ps.setInt(2, jugador.getNivel());
            ps.setInt(3, jugador.getPuntos());
            ps.setInt(4, jugador.getIdUsuario());

            return ps.executeUpdate() > 0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public List<Jugador> listar(){

        List<Jugador> lista = new ArrayList<>();

        String sql="SELECT * FROM Jugador";

        try(Connection con=ConexionSQL.conectar();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery(sql)){

            while(rs.next()){

                Jugador j=new Jugador();

                j.setIdJugador(rs.getInt("id_jugador"));
                j.setNickname(rs.getString("nickname"));
                j.setNivel(rs.getInt("nivel"));
                j.setPuntos(rs.getInt("puntos"));
                j.setIdUsuario(rs.getInt("id_usuario"));

                lista.add(j);

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return lista;

    }

    public Jugador buscarPorId(int id){

        String sql="SELECT * FROM Jugador WHERE id_jugador=?";

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setInt(1,id);

            ResultSet rs=ps.executeQuery();

            if(rs.next()){

                Jugador j=new Jugador();

                j.setIdJugador(rs.getInt("id_jugador"));
                j.setNickname(rs.getString("nickname"));
                j.setNivel(rs.getInt("nivel"));
                j.setPuntos(rs.getInt("puntos"));
                j.setIdUsuario(rs.getInt("id_usuario"));

                return j;

            }

        }catch(SQLException e){
            e.printStackTrace();
        }

        return null;

    }

    public boolean actualizar(Jugador jugador){

        String sql="""
                UPDATE Jugador
                SET nickname=?,
                    nivel=?,
                    puntos=?,
                    id_usuario=?
                WHERE id_jugador=?
                """;

        try(Connection con=ConexionSQL.conectar();
            PreparedStatement ps=con.prepareStatement(sql)){

            ps.setString(1,jugador.getNickname());
            ps.setInt(2,jugador.getNivel());
            ps.setInt(3,jugador.getPuntos());
            ps.setInt(4,jugador.getIdUsuario());
            ps.setInt(5,jugador.getIdJugador());

            return ps.executeUpdate()>0;

        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }

    }

    public boolean eliminar(int id){

        String sql="DELETE FROM Jugador WHERE id_jugador=?";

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