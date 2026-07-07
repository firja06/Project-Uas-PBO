package topupgame;


import javax.swing.*;
import java.awt.*;


public class Theme {



static Color bg =
new Color(15,15,25);


static Color card =
new Color(30,30,45);


static Color biru =
new Color(0,130,255);





public static void frame(JFrame f){

f.getContentPane()
.setBackground(bg);

}





public static JLabel title(String text){


JLabel l =
new JLabel(text);


l.setForeground(
Color.WHITE);


l.setFont(
new Font(
"Segoe UI",
Font.BOLD,
22));


return l;

}




public static JLabel label(String text){


JLabel l =
new JLabel(text);


l.setForeground(
Color.WHITE);


return l;


}




public static void button(JButton b){


b.setBackground(biru);


b.setForeground(Color.WHITE);


b.setFocusPainted(false);


b.setBorderPainted(false);


b.setFont(

new Font(
"Segoe UI",
Font.BOLD,
14)

);


}




public static void input(JTextField t){


t.setBackground(
new Color(45,45,60));


t.setForeground(Color.WHITE);


t.setCaretColor(Color.WHITE);


}



}