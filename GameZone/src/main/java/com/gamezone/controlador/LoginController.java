package com.gamezone.controlador;


import com.gamezone.dao.UsuarioDAO;
import com.gamezone.modelo.Usuario;


public class LoginController {


    private UsuarioDAO usuarioDAO;


    public LoginController(){

        usuarioDAO = new UsuarioDAO();

    }



    public Usuario login(String correo,String password){


        Usuario usuario =
                usuarioDAO.buscarPorCorreo(correo);



        if(usuario != null){


            if(usuario.getPassword().equals(password)){

                return usuario;

            }

        }


        return null;


    }


}