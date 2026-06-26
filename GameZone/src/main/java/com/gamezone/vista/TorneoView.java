package com.gamezone.vista;



import com.gamezone.controlador.TorneoController;
import com.gamezone.controlador.VideojuegoController;
import com.gamezone.modelo.Torneo;
import com.gamezone.modelo.Videojuego;



import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.time.LocalDate;




public class TorneoView extends JFrame {



    JTextField txtNombre;

    JTextField txtPremio;


    JComboBox<String> comboEstado;


    JComboBox<Videojuego> comboVideojuego;



    JButton btnGuardar;


    JTable tabla;


    DefaultTableModel modelo;



    TorneoController controller;

    VideojuegoController videojuegoController;





    public TorneoView(){



        controller =
        new TorneoController();



        videojuegoController =
        new VideojuegoController();




        setTitle("Torneos GAMEZONE");

        setSize(750,450);

        setLocationRelativeTo(null);




        JPanel panel =
        new JPanel(new GridLayout(5,2));




        txtNombre =
        new JTextField();



        txtPremio =
        new JTextField();




        comboEstado =
        new JComboBox<>();


        comboEstado.addItem("ACTIVO");

        comboEstado.addItem("FINALIZADO");




        comboVideojuego =
        new JComboBox<>();



        cargarVideojuegos();




        panel.add(new JLabel("Nombre"));

        panel.add(txtNombre);




        panel.add(new JLabel("Premio"));

        panel.add(txtPremio);




        panel.add(new JLabel("Estado"));

        panel.add(comboEstado);




        panel.add(new JLabel("Videojuego"));

        panel.add(comboVideojuego);




        btnGuardar =
        new JButton("Guardar");


        panel.add(btnGuardar);



        add(panel,BorderLayout.NORTH);





        modelo =
        new DefaultTableModel();



        modelo.addColumn("ID");

        modelo.addColumn("Nombre");

        modelo.addColumn("Fecha");

        modelo.addColumn("Premio");

        modelo.addColumn("Estado");

        modelo.addColumn("Videojuego");




        tabla =
        new JTable(modelo);



        add(new JScrollPane(tabla),
        BorderLayout.CENTER);




        cargarTabla();


        eventoGuardar();


    }








    private void cargarVideojuegos(){



        for(Videojuego v :
            videojuegoController.listar()){


            comboVideojuego.addItem(v);


        }


    }







    private void cargarTabla(){



        modelo.setRowCount(0);



        for(Torneo t:
            controller.listar()){


            modelo.addRow(
            new Object[]{


            t.getIdTorneo(),

            t.getNombre(),

            t.getFechaInicio(),

            t.getPremio(),

            t.getEstado(),

            t.getIdVideojuego()


            });



        }


    }








    private void eventoGuardar(){



        btnGuardar.addActionListener(e->{



            Torneo t =
            new Torneo();



            t.setNombre(
            txtNombre.getText()
            );



            t.setFechaInicio(
            LocalDate.now()
            );



            t.setPremio(
            Double.parseDouble(
            txtPremio.getText())
            );



            t.setEstado(
            comboEstado.getSelectedItem()
            .toString()
            );




            Videojuego v =
            (Videojuego)
            comboVideojuego.getSelectedItem();




            t.setIdVideojuego(
            v.getIdVideojuego()
            );





            if(controller.guardar(t)){


                JOptionPane.showMessageDialog(
                null,
                "Torneo creado"
                );


                cargarTabla();


            }



        });



    }




}