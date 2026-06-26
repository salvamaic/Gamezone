package com.gamezone.controlador;


import com.gamezone.dao.UsuarioDAO;
import com.gamezone.modelo.Usuario;


import java.util.List;



public class UsuarioController {


    UsuarioDAO dao;



    public UsuarioController(){

        dao = new UsuarioDAO();

    }



    public boolean guardar(Usuario u){

        return dao.registrar(u);

    }




    public List<Usuario> listar(){

        return dao.listar();

    }


}