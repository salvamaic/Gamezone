package com.gamezone.vista;


import com.gamezone.controlador.VideojuegoController;
import com.gamezone.modelo.Videojuego;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;



public class VideojuegoView extends JFrame {



    JTextField txtNombre;
    JTextField txtGenero;
    JTextField txtPlataforma;


    JButton btnGuardar;


    JTable tabla;


    DefaultTableModel modelo;


    VideojuegoController controller;




    public VideojuegoView(){



        controller =
        new VideojuegoController();



        setTitle("Videojuegos GAMEZONE");


        setSize(650,400);


        setLocationRelativeTo(null);




        JPanel panel =
        new JPanel(new GridLayout(4,2));



        txtNombre =
        new JTextField();


        txtGenero =
        new JTextField();


        txtPlataforma =
        new JTextField();




        panel.add(
        new JLabel("Nombre")
        );

        panel.add(txtNombre);




        panel.add(
        new JLabel("Genero")
        );

        panel.add(txtGenero);




        panel.add(
        new JLabel("Plataforma")
        );

        panel.add(txtPlataforma);




        btnGuardar =
        new JButton("Guardar");


        panel.add(btnGuardar);




        add(panel,BorderLayout.NORTH);




        modelo =
        new DefaultTableModel();



        modelo.addColumn("ID");

        modelo.addColumn("Nombre");

        modelo.addColumn("Genero");

        modelo.addColumn("Plataforma");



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



        for(Videojuego v:
            controller.listar()){



            modelo.addRow(
            new Object[]{


            v.getIdVideojuego(),

            v.getNombre(),

            v.getGenero(),

            v.getPlataforma()


            });


        }


    }






    private void eventoGuardar(){



        btnGuardar.addActionListener(e->{



            Videojuego v =
            new Videojuego();



            v.setNombre(
            txtNombre.getText()
            );



            v.setGenero(
            txtGenero.getText()
            );



            v.setPlataforma(
            txtPlataforma.getText()
            );





            if(controller.guardar(v)){


                JOptionPane.showMessageDialog(
                null,
                "Videojuego registrado"
                );



                cargarTabla();


            }




        });



    }




}