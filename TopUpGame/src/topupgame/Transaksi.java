package topupgame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;


public class Transaksi extends JFrame{


JComboBox<String> player = new JComboBox<>();
JComboBox<String> produk = new JComboBox<>();

JComboBox<String> bayar =
new JComboBox<>(
new String[]{
"DANA",
"OVO",
"GOPAY",
"QRIS"
});


JButton proses = new JButton("TOP UP");
JButton kembali = new JButton("KEMBALI");


JTable tabel = new JTable();


Color biru = new Color(0,170,255);
Color pink = new Color(255,105,180);



Transaksi(){


setTitle("Transaksi");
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
"<html><center>DealovaStore<br>Transaksi Top Up</center></html>",
SwingConstants.CENTER);


title.setForeground(Color.WHITE);

title.setFont(
new Font("Segoe UI",Font.BOLD,25));


title.setBounds(250,15,350,80);


header.add(title);





// INPUT


JLabel lplayer =
new JLabel("Player");


lplayer.setBounds(100,150,120,30);

add(lplayer);



player.setBounds(250,150,300,35);

add(player);




JLabel lproduk =
new JLabel("Produk");


lproduk.setBounds(100,205,120,30);

add(lproduk);



produk.setBounds(250,205,300,35);

add(produk);




JLabel lbayar =
new JLabel("Pembayaran");


lbayar.setBounds(100,260,120,30);

add(lbayar);



bayar.setBounds(250,260,300,35);

add(bayar);







// BUTTON


proses.setBounds(620,170,150,40);

proses.setBackground(pink);

proses.setForeground(Color.WHITE);

add(proses);





kembali.setBounds(620,230,150,40);

kembali.setBackground(pink);

kembali.setForeground(Color.WHITE);

add(kembali);






// TABLE


JScrollPane sp =
new JScrollPane(tabel);


sp.setBounds(40,350,760,170);


add(sp);







loadPlayer();

loadProduk();

tampil();







proses.addActionListener(
e -> topup());



kembali.addActionListener(e->{


new Dashboard();

dispose();


});




setVisible(true);


}










void loadPlayer(){


try{


ResultSet rs =
Koneksi.getConnection()
.createStatement()
.executeQuery(

"SELECT * FROM player"

);




while(rs.next()){


player.addItem(

rs.getInt("id_player")
+
" - "
+
rs.getString("nama_player")

);


}




}catch(Exception e){}


}











void loadProduk(){



try{



ResultSet rs =
Koneksi.getConnection()
.createStatement()
.executeQuery(

"SELECT * FROM produk"

);




while(rs.next()){



produk.addItem(

rs.getInt("id_produk")
+
" - "
+
rs.getString("nama_produk")

);



}




}catch(Exception e){}



}









void topup(){



try{


String idPlayer =
player.getSelectedItem()
.toString()
.split(" - ")[0];



String idProduk =
produk.getSelectedItem()
.toString()
.split(" - ")[0];





PreparedStatement ps =
Koneksi.getConnection()
.prepareStatement(

"INSERT INTO transaksi VALUES(NULL,NULL,?,?,NOW(),?,?)"

);





ps.setString(1,idPlayer);

ps.setString(2,idProduk);

ps.setString(
3,
bayar.getSelectedItem()
.toString());

ps.setString(
4,
"BERHASIL");




ps.executeUpdate();




JOptionPane.showMessageDialog(
null,
"Top Up Berhasil");




tampil();




}catch(Exception e){


System.out.println(e);


}


}










void tampil(){



try{



DefaultTableModel model =
new DefaultTableModel();




model.addColumn("ID");

model.addColumn("Pembeli");

model.addColumn("Produk");

model.addColumn("Harga");

model.addColumn("Bayar");

model.addColumn("Tanggal");

model.addColumn("Status");







String sql =

"SELECT transaksi.id_transaksi,"
+
"player.nama_player,"
+
"produk.nama_produk,"
+
"produk.harga,"
+
"transaksi.metode_pembayaran,"
+
"transaksi.tanggal,"
+
"transaksi.status "
+
"FROM transaksi "
+
"JOIN player ON transaksi.id_player=player.id_player "
+
"JOIN produk ON transaksi.id_produk=produk.id_produk";







ResultSet rs =
Koneksi.getConnection()
.createStatement()
.executeQuery(sql);






while(rs.next()){



model.addRow(

new Object[]{


rs.getString(1),

rs.getString(2),

rs.getString(3),

"Rp "+rs.getString(4),

rs.getString(5),

rs.getString(6),

rs.getString(7)


});



}





tabel.setModel(model);





}catch(Exception e){


System.out.println(e);


}




}



}