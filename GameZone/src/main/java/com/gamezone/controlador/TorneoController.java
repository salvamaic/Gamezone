package com.gamezone.controlador;


import com.gamezone.dao.TorneoDAO;
import com.gamezone.modelo.Torneo;


import java.util.List;



public class TorneoController {



    TorneoDAO dao;



    public TorneoController(){

        dao=new TorneoDAO();

    }



    public boolean guardar(Torneo t){


        return dao.registrar(t);


    }





    public List<Torneo> listar(){


        return dao.listar();


    }



}