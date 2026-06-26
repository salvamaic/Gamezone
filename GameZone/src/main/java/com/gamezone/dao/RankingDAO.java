package com.gamezone.dao;


import com.gamezone.conexion.ConexionSQL;
import com.gamezone.modelo.Ranking;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;



public class RankingDAO {



    public boolean registrar(Ranking ranking){


        String sql =
        """
        INSERT INTO Ranking
        (puntos,posicion,id_equipo)
        VALUES(?,?,?)
        """;



        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){


            ps.setInt(1,ranking.getPuntos());

            ps.setInt(2,ranking.getPosicion());

            ps.setInt(3,ranking.getIdEquipo());



            return ps.executeUpdate()>0;



        }catch(SQLException e){

            e.printStackTrace();

            return false;

        }

    }






    public List<Ranking> listar(){


        List<Ranking> lista = new ArrayList<>();


        String sql="SELECT * FROM Ranking";



        try(Connection con = ConexionSQL.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){



            while(rs.next()){


                Ranking r = new Ranking();


                r.setIdRanking(
                    rs.getInt("id_ranking")
                );


                r.setPuntos(
                    rs.getInt("puntos")
                );


                r.setPosicion(
                    rs.getInt("posicion")
                );


                r.setIdEquipo(
                    rs.getInt("id_equipo")
                );



                lista.add(r);

            }




        }catch(SQLException e){

            e.printStackTrace();

        }



        return lista;

    }








    public Ranking buscarPorId(int id){


        String sql =
        "SELECT * FROM Ranking WHERE id_ranking=?";



        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){



            ps.setInt(1,id);


            ResultSet rs = ps.executeQuery();



            if(rs.next()){



                Ranking r = new Ranking();


                r.setIdRanking(
                    rs.getInt("id_ranking")
                );


                r.setPuntos(
                    rs.getInt("puntos")
                );


                r.setPosicion(
                    rs.getInt("posicion")
                );


                r.setIdEquipo(
                    rs.getInt("id_equipo")
                );


                return r;


            }



        }catch(SQLException e){

            e.printStackTrace();

        }



        return null;


    }








    public boolean actualizar(Ranking ranking){



        String sql=
        """
        UPDATE Ranking
        SET puntos=?,
            posicion=?,
            id_equipo=?
        WHERE id_ranking=?
        """;



        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){



            ps.setInt(1,ranking.getPuntos());

            ps.setInt(2,ranking.getPosicion());

            ps.setInt(3,ranking.getIdEquipo());

            ps.setInt(4,ranking.getIdRanking());



            return ps.executeUpdate()>0;



        }catch(SQLException e){

            e.printStackTrace();

            return false;

        }


    }







    public boolean eliminar(int id){



        String sql=
        "DELETE FROM Ranking WHERE id_ranking=?";



        try(Connection con = ConexionSQL.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){



            ps.setInt(1,id);



            return ps.executeUpdate()>0;




        }catch(SQLException e){

            e.printStackTrace();

            return false;

        }


    }


}