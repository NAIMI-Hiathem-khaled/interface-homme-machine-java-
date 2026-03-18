package snikegame;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


 import javax.swing.JFrame ;
public class Gameframe extends JFrame{

    public Gameframe() {
        GamePanel panel = new GamePanel() ;
        this.add(panel);
        this.setTitle("snike");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setVisible(true);
        this.setLocationRelativeTo(null);
                
                
                
                
    }
    
    
    
}
