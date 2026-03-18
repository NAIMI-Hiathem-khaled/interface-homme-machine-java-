import java.awt.Color;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
public class Main {
    public static void main(String[] args) {
            JFrame frame = new JFrame() ;  // creat object of fram 
            frame.setTitle("univ batan2");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // exit out  of application 
    frame.setResizable(false);// mat9der tbadel ab3ade         
            frame.setSize(420, 420);
            frame.setVisible(true); // hana methode tbaiane frame 
            ImageIcon image= new ImageIcon("univbatna2.png"); // creat image ican object 
            frame.setIconImage(image.getImage());
            frame.getContentPane().setBackground(Color.GRAY);// change the color of the background 

      String name =   JOptionPane.showInputDialog(frame,"enter your name ");
JOptionPane.showMessageDialog(frame, "hellow "+name, "boit", 3);

int age = Integer.parseInt(  JOptionPane.showInputDialog(frame,"enter your age "));
JOptionPane.showMessageDialog(frame, "your age  "+age, "boit d'ans", 3);


    }
}
