package topupgame;

import javax.swing.*;
import java.awt.*;

public class Style {


public static void tombol(JButton btn){

    btn.setBackground(new Color(0,120,255));
    btn.setForeground(Color.WHITE);

    btn.setFocusPainted(false);

    btn.setFont(
    new Font("Arial",
    Font.BOLD,14));

}



public static void frame(JFrame f){

    f.getContentPane()
    .setBackground(
    new Color(25,25,35));

}



public static JLabel label(String text){

    JLabel l =
    new JLabel(text);

    l.setForeground(Color.WHITE);

    l.setFont(
    new Font("Arial",
    Font.BOLD,14));

    return l;
}



public static void input(JTextField t){

    t.setFont(
    new Font("Arial",
    Font.PLAIN,14));

}


}