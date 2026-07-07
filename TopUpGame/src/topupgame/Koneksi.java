package topupgame;

import java.sql.*;

public class Koneksi {


static Connection conn;


public static Connection getConnection(){

    try{

        Class.forName("com.mysql.cj.jdbc.Driver");

        conn = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/db_topup_game",
        "root",
        "");

    }catch(Exception e){

        System.out.println(e);

    }

    return conn;

}


}