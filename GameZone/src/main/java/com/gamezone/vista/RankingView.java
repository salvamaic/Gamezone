package com.gamezone.vista;



import com.gamezone.controlador.RankingController;
import com.gamezone.modelo.Ranking;



import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;



public class RankingView extends JFrame {



    JTable tabla;


    DefaultTableModel modelo;


    RankingController controller;




    public RankingView(){



        controller =
        new RankingController();




        setTitle("Ranking GAMEZONE");


        setSize(600,400);


        setLocationRelativeTo(null);


        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);




        modelo =
        new DefaultTableModel();




        modelo.addColumn("Posición");


        modelo.addColumn("Equipo");


        modelo.addColumn("Puntos");




        tabla =
        new JTable(modelo);




        add(
        new JScrollPane(tabla),
        BorderLayout.CENTER
        );



        cargarRanking();



    }







    private void cargarRanking(){



        modelo.setRowCount(0);




        for(Ranking r :
            controller.listar()){



            modelo.addRow(
            new Object[]{



            r.getPosicion(),


            r.getIdEquipo(),


            r.getPuntos()



            });



        }



    }




}