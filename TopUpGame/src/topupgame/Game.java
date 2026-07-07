package topupgame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;


public class Game extends JFrame{


JTextField nama = new JTextField();
JTextField jenis = new JTextField();


JButton simpan = new JButton("SIMPAN");
JButton update = new JButton("UPDATE");
JButton hapus = new JButton("HAPUS");
JButton kembali = new JButton("KEMBALI");


JTable tabel = new JTable();


Color biru = new Color(0,170,255);
Color pink = new Color(255,105,180);



Game(){


setTitle("Data Game");
setSize(850,600);
setLayout(null);
setLocationRelativeTo(null);


getContentPane().setBackground(Color.WHITE);



// HEADER

JPanel header = new JPanel(null);

header.setBackground(biru);

header.setBounds(0,0,850,110);

add(header);




JLabel title = new JLabel(
"<html><center>DealovaStore<br>Data Game</center></html>",
SwingConstants.CENTER);


title.setForeground(Color.WHITE);

title.setFont(
new Font("Segoe UI",Font.BOLD,25));


title.setBounds(250,15,350,80);


header.add(title);





// INPUT


JLabel lnama =
new JLabel("Nama Game");


lnama.setBounds(100,160,120,30);

add(lnama);




nama.setBounds(250,160,300,35);

add(nama);





JLabel ljenis =
new JLabel("Jenis Game");


ljenis.setBounds(100,220,120,30);

add(ljenis);




jenis.setBounds(250,220,300,35);

add(jenis);





// BUTTON


JButton tombol[] =
{simpan,update,hapus,kembali};



int y=155;


for(JButton b:tombol){


    b.setBounds(620,y,150,38);

    b.setBackground(pink);

    b.setForeground(Color.WHITE);

    b.setFont(
    new Font("Segoe UI",Font.BOLD,13));

    b.setFocusPainted(false);

    add(b);


    y+=48;

}






// TABLE


JScrollPane sp =
new JScrollPane(tabel);



sp.setBounds(70,350,700,170);



add(sp);






// ACTION


simpan.addActionListener(
e -> simpan());


update.addActionListener(
e -> update());


hapus.addActionListener(
e -> hapus());



kembali.addActionListener(e->{


new Dashboard();

dispose();


});






tabel.addMouseListener(

new java.awt.event.MouseAdapter(){



public void mouseClicked(
java.awt.event.MouseEvent e){



int row =
tabel.getSelectedRow();



nama.setText(

tabel.getValueAt(row,1)
.toString());




jenis.setText(

tabel.getValueAt(row,2)
.toString());



}


});






tampil();


setVisible(true);


}








void tampil(){



try{



DefaultTableModel model =
new DefaultTableModel();



model.addColumn("ID");

model.addColumn("Nama Game");

model.addColumn("Jenis");






ResultSet rs =
Koneksi.getConnection()
.createStatement()
.executeQuery(

"SELECT * FROM game"

);





while(rs.next()){



model.addRow(
new Object[]{


rs.getString(1),

rs.getString(2),

rs.getString(3)


});


}




tabel.setModel(model);




}catch(Exception e){}


}









void simpan(){


try{


PreparedStatement ps =
Koneksi.getConnection()
.prepareStatement(

"INSERT INTO game VALUES(NULL,?,?)"

);




ps.setString(1,nama.getText());


ps.setString(2,jenis.getText());



ps.executeUpdate();



bersih();

tampil();




}catch(Exception e){}


}










void update(){


try{


int row =
tabel.getSelectedRow();


String id =
tabel.getValueAt(row,0)
.toString();




PreparedStatement ps =
Koneksi.getConnection()
.prepareStatement(

"UPDATE game SET nama_game=?,jenis_game=? WHERE id_game=?"

);





ps.setString(1,nama.getText());

ps.setString(2,jenis.getText());

ps.setString(3,id);




ps.executeUpdate();



bersih();

tampil();





}catch(Exception e){}



}









void hapus(){


try{



int row =
tabel.getSelectedRow();


String id =
tabel.getValueAt(row,0)
.toString();





PreparedStatement ps =
Koneksi.getConnection()
.prepareStatement(

"DELETE FROM game WHERE id_game=?"

);




ps.setString(1,id);


ps.executeUpdate();



bersih();

tampil();





}catch(Exception e){}



}








void bersih(){


nama.setText("");

jenis.setText("");


}




}