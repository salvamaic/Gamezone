package com.gamezone.vista;



import com.gamezone.controlador.PartidaController;
import com.gamezone.controlador.TorneoController;
import com.gamezone.modelo.Partida;
import com.gamezone.modelo.Torneo;



import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.time.LocalDate;



public class PartidaView extends JFrame {



    JComboBox<Integer> comboEquipo1;

    JComboBox<Integer> comboEquipo2;

    JComboBox<Integer> comboGanador;


    JComboBox<Torneo> comboTorneo;



    JButton btnGuardar;


    JTable tabla;


    DefaultTableModel modelo;



    PartidaController controller;

    TorneoController torneoController;




    public PartidaView(){



        controller =
        new PartidaController();


        torneoController =
        new TorneoController();




        setTitle("Partidas GAMEZONE");


        setSize(700,450);


        setLocationRelativeTo(null);




        JPanel panel =
        new JPanel(new GridLayout(5,2));





        comboEquipo1 =
        new JComboBox<>();


        comboEquipo2 =
        new JComboBox<>();


        comboGanador =
        new JComboBox<>();



        cargarEquipos();




        comboTorneo =
        new JComboBox<>();


        cargarTorneos();





        panel.add(
        new JLabel("Equipo 1")
        );


        panel.add(comboEquipo1);





        panel.add(
        new JLabel("Equipo 2")
        );


        panel.add(comboEquipo2);





        panel.add(
        new JLabel("Ganador")
        );


        panel.add(comboGanador);





        panel.add(
        new JLabel("Torneo")
        );


        panel.add(comboTorneo);





        btnGuardar =
        new JButton("Guardar");



        panel.add(btnGuardar);




        add(panel,BorderLayout.NORTH);







        modelo =
        new DefaultTableModel();



        modelo.addColumn("ID");

        modelo.addColumn("Fecha");

        modelo.addColumn("Equipo1");

        modelo.addColumn("Equipo2");

        modelo.addColumn("Ganador");

        modelo.addColumn("Torneo");




        tabla =
        new JTable(modelo);



        add(
        new JScrollPane(tabla),
        BorderLayout.CENTER
        );





        cargarTabla();


        eventoGuardar();



    }








    private void cargarEquipos(){


        // temporal
        // luego lo conectamos con EquipoDAO


        for(int i=1;i<=10;i++){


            comboEquipo1.addItem(i);

            comboEquipo2.addItem(i);

            comboGanador.addItem(i);


        }



    }







    private void cargarTorneos(){



        for(Torneo t:
            torneoController.listar()){


            comboTorneo.addItem(t);


        }


    }







    private void cargarTabla(){



        modelo.setRowCount(0);



        for(Partida p:
            controller.listar()){



            modelo.addRow(
            new Object[]{


            p.getIdPartida(),

            p.getFechaPartida(),

            p.getEquipo1(),

            p.getEquipo2(),

            p.getGanador(),

            p.getIdTorneo()


            });



        }



    }








    private void eventoGuardar(){



        btnGuardar.addActionListener(e->{



            Partida p =
            new Partida();



            p.setFechaPartida(
            LocalDate.now()
            );



            p.setEquipo1(
            (int)comboEquipo1
            .getSelectedItem()
            );



            p.setEquipo2(
            (int)comboEquipo2
            .getSelectedItem()
            );



            p.setGanador(
            (int)comboGanador
            .getSelectedItem()
            );





            Torneo t =
            (Torneo)
            comboTorneo.getSelectedItem();




            p.setIdTorneo(
            t.getIdTorneo()
            );






            if(controller.guardar(p)){



                JOptionPane.showMessageDialog(
                null,
                "Partida registrada"
                );



                cargarTabla();


            }



        });


    }





}