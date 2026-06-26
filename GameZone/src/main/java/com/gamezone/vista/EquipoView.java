package com.gamezone.vista;



import com.gamezone.controlador.EquipoController;
import com.gamezone.modelo.Equipo;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.time.LocalDate;



public class EquipoView extends JFrame {



    JTextField txtNombre;

    JButton btnGuardar;


    JTable tabla;

    DefaultTableModel modelo;


    EquipoController controller;



    public EquipoView(){



        controller =
        new EquipoController();



        setTitle("Equipos GAMEZONE");


        setSize(600,400);


        setLocationRelativeTo(null);




        JPanel panel =
        new JPanel(
        new GridLayout(2,2));



        txtNombre =
        new JTextField();



        panel.add(
        new JLabel("Nombre Equipo")
        );


        panel.add(txtNombre);




        btnGuardar =
        new JButton("Guardar");



        panel.add(btnGuardar);



        add(panel,BorderLayout.NORTH);






        modelo =
        new DefaultTableModel();



        modelo.addColumn("ID");

        modelo.addColumn("Equipo");

        modelo.addColumn("Fecha");



        tabla =
        new JTable(modelo);



        add(
        new JScrollPane(tabla),
        BorderLayout.CENTER
        );



        cargarTabla();


        eventoGuardar();



    }








    private void cargarTabla(){



        modelo.setRowCount(0);



        for(Equipo e:
            controller.listar()){



            modelo.addRow(
            new Object[]{


            e.getIdEquipo(),

            e.getNombreEquipo(),

            e.getFechaCreacion()


            });


        }



    }







    private void eventoGuardar(){



        btnGuardar.addActionListener(e->{



            Equipo equipo =
            new Equipo();



            equipo.setNombreEquipo(
            txtNombre.getText()
            );


            equipo.setFechaCreacion(
            LocalDate.now()
            );



            if(controller.guardar(equipo)){



                JOptionPane.showMessageDialog(
                null,
                "Equipo creado"
                );



                cargarTabla();

            }



        });



    }





}