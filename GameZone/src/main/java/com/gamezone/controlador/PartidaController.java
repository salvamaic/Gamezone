package com.gamezone.controlador;


import com.gamezone.dao.PartidaDAO;
import com.gamezone.modelo.Partida;


import java.util.List;



public class PartidaController {



    PartidaDAO dao;



    public PartidaController(){

        dao = new PartidaDAO();

    }





    public boolean guardar(Partida p){

        return dao.registrar(p);

    }





    public List<Partida> listar(){

        return dao.listar();

    }


}