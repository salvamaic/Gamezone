package com.gamezone.controlador;



import com.gamezone.dao.EquipoDAO;
import com.gamezone.modelo.Equipo;


import java.util.List;



public class EquipoController {



    EquipoDAO dao;



    public EquipoController(){

        dao=new EquipoDAO();

    }





    public boolean guardar(Equipo e){

        return dao.registrar(e);

    }





    public List<Equipo> listar(){

        return dao.listar();

    }



}