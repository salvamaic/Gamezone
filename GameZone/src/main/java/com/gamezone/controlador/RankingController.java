package com.gamezone.controlador;


import com.gamezone.dao.RankingDAO;
import com.gamezone.modelo.Ranking;


import java.util.List;



public class RankingController {



    RankingDAO dao;



    public RankingController(){


        dao = new RankingDAO();


    }




    public List<Ranking> listar(){


        return dao.listar();


    }



}