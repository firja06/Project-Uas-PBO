package topupgame;


import javax.swing.*;
import java.awt.*;


public class Dashboard extends JFrame{


Color biru = new Color(0,170,255);
Color pink = new Color(255,105,180);



Dashboard(){


setTitle("Dashboard");
setSize(550,550);
setLayout(null);
setLocationRelativeTo(null);


getContentPane().setBackground(Color.WHITE);



JPanel header = new JPanel(null);

header.setBackground(biru);
header.setBounds(0,0,550,120);

add(header);




JLabel title = new JLabel(
"<html><center>DealovaStore<br>Top Up Game Online</center></html>",
SwingConstants.CENTER);


title.setForeground(Color.WHITE);
title.setFont(new Font("Segoe UI",1,25));

title.setBounds(80,20,400,80);

header.add(title);





JButton game = new JButton("DATA GAME");
JButton player = new JButton("DATA PLAYER");
JButton produk = new JButton("PRODUK");
JButton transaksi = new JButton("TRANSAKSI");
JButton logout = new JButton("LOGOUT");



JButton menu[] =
{game,player,produk,transaksi,logout};



int y=160;


for(JButton b:menu){

    b.setBounds(150,y,250,45);

    b.setBackground(pink);

    b.setForeground(Color.WHITE);

    b.setFocusPainted(false);

    add(b);

    y+=60;

}



game.addActionListener(e->{

new Game();
dispose();

});



player.addActionListener(e->{

new Player();
dispose();

});



produk.addActionListener(e->{

new Produk();
dispose();

});



transaksi.addActionListener(e->{

new Transaksi();
dispose();

});



logout.addActionListener(e->{

new Login();
dispose();

});



setVisible(true);


}



}