package com.gamezone.vista;


import com.gamezone.controlador.UsuarioController;
import com.gamezone.modelo.Usuario;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;



public class UsuarioView extends JFrame {



    JTextField txtNombre;
    JTextField txtApellido;
    JTextField txtCorreo;
    JTextField txtPassword;


    JButton btnGuardar;


    JTable tabla;


    UsuarioController controller;



    DefaultTableModel modelo;




    public UsuarioView(){


        controller = new UsuarioController();


        setTitle("Usuarios GAMEZONE");

        setSize(700,450);

        setLocationRelativeTo(null);



        JPanel panel = new JPanel(
                new GridLayout(5,2)
        );


        txtNombre=new JTextField();

        txtApellido=new JTextField();

        txtCorreo=new JTextField();

        txtPassword=new JTextField();



        panel.add(new JLabel("Nombre"));

        panel.add(txtNombre);



        panel.add(new JLabel("Apellido"));

        panel.add(txtApellido);



        panel.add(new JLabel("Correo"));

        panel.add(txtCorreo);



        panel.add(new JLabel("Password"));

        panel.add(txtPassword);



        btnGuardar =
                new JButton("Guardar");

        panel.add(btnGuardar);



        add(panel,BorderLayout.NORTH);




        modelo =
        new DefaultTableModel();



        modelo.addColumn("ID");

        modelo.addColumn("Nombre");

        modelo.addColumn("Apellido");

        modelo.addColumn("Correo");

        modelo.addColumn("Rol");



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



        for(Usuario u:
            controller.listar()){


            modelo.addRow(
            new Object[]{

            u.getIdUsuario(),

            u.getNombre(),

            u.getApellido(),

            u.getCorreo(),

            u.getRol()

            });


        }



    }






    private void eventoGuardar(){


        btnGuardar.addActionListener(e->{



            Usuario u =
            new Usuario();


            u.setNombre(
                txtNombre.getText()
            );


            u.setApellido(
                txtApellido.getText()
            );


            u.setCorreo(
                txtCorreo.getText()
            );


            u.setPassword(
                txtPassword.getText()
            );


            u.setRol("JUGADOR");



            if(controller.guardar(u)){


                JOptionPane.showMessageDialog(
                null,
                "Usuario registrado"
                );


                cargarTabla();



            }



        });


    }



}