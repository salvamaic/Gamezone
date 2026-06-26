package com.gamezone.controlador;


import com.gamezone.dao.VideojuegoDAO;
import com.gamezone.modelo.Videojuego;

import java.util.List;



public class VideojuegoController {


    VideojuegoDAO dao;



    public VideojuegoController(){

        dao = new VideojuegoDAO();

    }



    public boolean guardar(Videojuego v){

        return dao.registrar(v);

    }




    public List<Videojuego> listar(){

        return dao.listar();

    }


}