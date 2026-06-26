package com.gamezone.dao;

import com.gamezone.conexion.ConexionSQL;
import com.gamezone.modelo.Partida;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class PartidaDAO {


    public boolean registrar(Partida partida){

        String sql = """
                INSERT INTO Partida
                (fecha_partida,equipo1,equipo2,ganador,id_torneo)
                VALUES(?,?,?,?,?)
                """;


        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){


            ps.setDate(1, Date.valueOf(partida.getFechaPartida()));
            ps.setInt(2, partida.getEquipo1());
            ps.setInt(3, partida.getEquipo2());
            ps.setInt(4, partida.getGanador());
            ps.setInt(5, partida.getIdTorneo());


            return ps.executeUpdate() > 0;


        }catch(SQLException e){

            e.printStackTrace();
            return false;

        }

    }



    public List<Partida> listar(){


        List<Partida> lista = new ArrayList<>();

        String sql = "SELECT * FROM Partida";


        try(Connection con = ConexionSQL.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){



            while(rs.next()){


                Partida p = new Partida();


                p.setIdPartida(rs.getInt("id_partida"));

                p.setFechaPartida(
                    rs.getDate("fecha_partida").toLocalDate()
                );

                p.setEquipo1(rs.getInt("equipo1"));

                p.setEquipo2(rs.getInt("equipo2"));

                p.setGanador(rs.getInt("ganador"));

                p.setIdTorneo(rs.getInt("id_torneo"));


                lista.add(p);

            }


        }catch(SQLException e){

            e.printStackTrace();

        }


        return lista;

    }





    public Partida buscarPorId(int id){


        String sql =
                "SELECT * FROM Partida WHERE id_partida=?";


        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){


            ps.setInt(1,id);


            ResultSet rs = ps.executeQuery();



            if(rs.next()){


                Partida p = new Partida();


                p.setIdPartida(rs.getInt("id_partida"));

                p.setFechaPartida(
                    rs.getDate("fecha_partida").toLocalDate()
                );

                p.setEquipo1(rs.getInt("equipo1"));

                p.setEquipo2(rs.getInt("equipo2"));

                p.setGanador(rs.getInt("ganador"));

                p.setIdTorneo(rs.getInt("id_torneo"));


                return p;

            }



        }catch(SQLException e){

            e.printStackTrace();

        }


        return null;

    }






    public boolean actualizar(Partida partida){


        String sql = """
                UPDATE Partida
                SET fecha_partida=?,
                    equipo1=?,
                    equipo2=?,
                    ganador=?,
                    id_torneo=?
                WHERE id_partida=?
                """;


        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){



            ps.setDate(1,
                Date.valueOf(partida.getFechaPartida()));

            ps.setInt(2,partida.getEquipo1());

            ps.setInt(3,partida.getEquipo2());

            ps.setInt(4,partida.getGanador());

            ps.setInt(5,partida.getIdTorneo());

            ps.setInt(6,partida.getIdPartida());



            return ps.executeUpdate() > 0;



        }catch(SQLException e){

            e.printStackTrace();

            return false;

        }

    }






    public boolean eliminar(int id){


        String sql =
                "DELETE FROM Partida WHERE id_partida=?";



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