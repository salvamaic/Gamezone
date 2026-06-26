package com.gamezone.vista;


import javax.swing.*;
import java.awt.*;



public class MenuPrincipalView extends JFrame {



    JButton btnUsuarios;
    JButton btnVideojuegos;
    JButton btnEquipos;
    JButton btnTorneos;
    JButton btnPartidas;
    JButton btnRanking;




    public MenuPrincipalView(){


        setTitle("GAMEZONE");

        setSize(400,450);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        JPanel panel = new JPanel();


        panel.setLayout(
            new GridLayout(6,1,10,10)
        );



        // ======================
        // BOTON USUARIOS
        // ======================

        btnUsuarios =
                new JButton("Usuarios");


        btnUsuarios.addActionListener(e->{


            new UsuarioView()
            .setVisible(true);


        });





        // ======================
        // BOTON VIDEOJUEGOS
        // ======================


        btnVideojuegos =
                new JButton("Videojuegos");



        btnVideojuegos.addActionListener(e->{


            new VideojuegoView()
            .setVisible(true);


        });







        // ======================
        // BOTON EQUIPOS
        // ======================


        btnEquipos =
                new JButton("Equipos");



        btnEquipos.addActionListener(e->{


            new EquipoView()
            .setVisible(true);


        });







        // ======================
        // BOTON TORNEOS
        // ======================


        btnTorneos =
                new JButton("Torneos");



        btnTorneos.addActionListener(e->{


            new TorneoView()
            .setVisible(true);


        });







        // ======================
        // BOTON PARTIDAS
        // ======================


        btnPartidas =
                new JButton("Partidas");



        btnPartidas.addActionListener(e->{


            new PartidaView()
            .setVisible(true);


        });







        // ======================
        // BOTON RANKING
        // ======================


        btnRanking =
                new JButton("Ranking");



        btnRanking.addActionListener(e->{


            new RankingView()
            .setVisible(true);


        });







        // AGREGAR BOTONES

        panel.add(btnUsuarios);

        panel.add(btnVideojuegos);

        panel.add(btnEquipos);

        panel.add(btnTorneos);

        panel.add(btnPartidas);

        panel.add(btnRanking);




        add(panel);



    }



}