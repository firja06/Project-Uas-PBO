package topupgame;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Login extends JFrame{


JTextField user = new JTextField();
JPasswordField pass = new JPasswordField();

JButton login = new JButton("LOGIN");


Color biru = new Color(0,170,255);
Color pink = new Color(255,105,180);



Login(){


setTitle("Login");
setSize(450,430);
setLayout(null);
setLocationRelativeTo(null);

getContentPane().setBackground(Color.WHITE);



JPanel header = new JPanel(null);
header.setBackground(biru);
header.setBounds(0,0,450,120);
add(header);



JLabel title = new JLabel(
"<html><center>DealovaStore<br>Login Admin</center></html>",
SwingConstants.CENTER);


title.setForeground(Color.WHITE);
title.setFont(new Font("Segoe UI",1,25));
title.setBounds(70,20,300,80);

header.add(title);




JLabel u = new JLabel("Username");
u.setBounds(70,150,100,30);
add(u);


user.setBounds(180,150,180,35);
add(user);



JLabel p = new JLabel("Password");
p.setBounds(70,210,100,30);
add(p);



pass.setBounds(180,210,180,35);
add(pass);




login.setBounds(150,290,150,40);
login.setBackground(pink);
login.setForeground(Color.WHITE);

add(login);



login.addActionListener(e->cek());


setVisible(true);

}




void cek(){

try{


PreparedStatement ps =
Koneksi.getConnection()
.prepareStatement(
"SELECT * FROM user WHERE username=? AND password=?");


ps.setString(1,user.getText());
ps.setString(2,pass.getText());


ResultSet rs = ps.executeQuery();



if(rs.next()){

    new Dashboard();
    dispose();

}else{

    JOptionPane.showMessageDialog(null,
    "Login gagal");

}



}catch(Exception e){

System.out.println(e);

}


}



}