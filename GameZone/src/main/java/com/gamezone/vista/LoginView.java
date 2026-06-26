package com.gamezone.vista;


import com.gamezone.controlador.LoginController;
import com.gamezone.modelo.Usuario;


import javax.swing.*;
import java.awt.*;



public class LoginView extends JFrame {


    JTextField txtCorreo;

    JPasswordField txtPassword;

    JButton btnIngresar;


    LoginController controller;



    public LoginView(){


        controller = new LoginController();



        setTitle("GAMEZONE - Login");

        setSize(350,250);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(3,2,10,10));



        panel.add(new JLabel("Correo:"));

        txtCorreo = new JTextField();

        panel.add(txtCorreo);



        panel.add(new JLabel("Password:"));

        txtPassword = new JPasswordField();

        panel.add(txtPassword);



        btnIngresar = new JButton("Ingresar");

        panel.add(btnIngresar);



        add(panel);



        eventoBoton();


    }







    private void eventoBoton(){



        btnIngresar.addActionListener(e->{



            String correo =
                    txtCorreo.getText();



            String password =
                    new String(
                    txtPassword.getPassword()
                    );




            Usuario usuario =
                    controller.login(
                    correo,
                    password);



            if(usuario != null){



                JOptionPane.showMessageDialog(
                        null,
                        "Bienvenido "
                        +usuario.getNombre()
                );



                new MenuPrincipalView()
                        .setVisible(true);



                dispose();



            }else{



                JOptionPane.showMessageDialog(
                        null,
                        "Datos incorrectos"
                );

            }



        });


    }



}