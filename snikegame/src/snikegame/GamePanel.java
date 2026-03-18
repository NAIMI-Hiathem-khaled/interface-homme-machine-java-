/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package snikegame;

/*import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JPanel;*/

import java.awt.*;
import java.awt.event.*;
import javax.swing.* ;
import java.util.Random; // t7at appel 3achwaii


public class GamePanel extends JPanel implements ActionListener{
static  final  int SCREEN_WIDTH =600 ;
static  final  int SCREEN_HEIGHT =600 ;
static  final  int UNIT_SIZE =20 ;
static  final  int GAME_UNITS =(SCREEN_WIDTH *SCREEN_HEIGHT)/UNIT_SIZE ;// hada ya7sab les point 
static  final  int DELAY =75 ;
final  int x [] =new int[GAME_UNITS];
final  int y [] =new int[GAME_UNITS];
int bodyParts =6 ;  
int appelsEaten ;
int appleX ;// i7dathiyat nata3 apple 
int appley ; // i7dathiyat nata3 apple
char direction = 'R'; // R=>right  L=> left  U=>upp D=>down
boolean running = false ;
Timer timer ; //la definsion nata3 variable
Random random; //la definsion nata3 variable


    public GamePanel() {
        random =new Random();
        this.setPreferredSize(new Dimension(SCREEN_WIDTH ,SCREEN_HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true);
       this.addKeyListener(new MyKeyAdapter());
      startthegame();
      
    }
    public void startthegame(){
        newapple();
        running =true ;
        timer = new Timer(DELAY,this );
        timer.start();
        
    }
    public void paintComponent(Graphics g){
       
        super.paintComponent(g);
        draw(g);
    }
    public void draw(Graphics g){
        if(running){
       for(int i=0;i<SCREEN_HEIGHT/UNIT_SIZE;i++) {
		g.drawLine(i*UNIT_SIZE, 0, i*UNIT_SIZE, SCREEN_HEIGHT);
		g.drawLine(0, i*UNIT_SIZE, SCREEN_WIDTH, i*UNIT_SIZE);
                   
          
        }
       g.setColor(Color.red);
       g.fillOval(appleX, appley, UNIT_SIZE, UNIT_SIZE);// hana 7otina l7jem nta3 lblota
               
       
       for(int i=0 ;i<bodyParts;i++){
           if(i == 0){
                g.setColor(Color.green); 
                g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE); // talawa lmrabe3 camel
           }else{
                g.setColor(Color.blue); 
                                g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);// talawa lmrabe3 camel

           }
         
           
       }
        }else{
            gameover(g);
        }
    }
    public void newapple(){
        appleX =random.nextInt((int)(SCREEN_WIDTH/UNIT_SIZE))*UNIT_SIZE ;
               appley =random.nextInt((int)(SCREEN_HEIGHT/UNIT_SIZE))*UNIT_SIZE ;

        
    }
    public void move(){
           for(int i =bodyParts ;i>0 ;i--){
               x[i]=x[i-1];
                y[i]=y[i-1];

           } 
           switch(direction){
               case 'U':
                   y[0]=y[0] -UNIT_SIZE;
                   break;
                   
                   case 'D':
                   y[0]=y[0] +UNIT_SIZE;
                   break;
                   
                   
                   case 'L':
                   x[0]=x[0] -UNIT_SIZE;
                   break;
                   
                   
                   
                   case 'R':
                   x[0]=x[0] +UNIT_SIZE;
                   break;
                   
                   
                   
           }
    }
    public void chackappel(){
    
        if((x[0] == appleX) &&( y[0]== appley))  {
            newapple();
            bodyParts++ ;
            appelsEaten++;// hada number nta3 tpha7 li tahel dija
        }
        
    }
    
    public void checkcollision(){
        
        
        
           	//checks if head collides with body
	for(int i = bodyParts;i>0;i--) {
		if((x[0] == x[i])&& (y[0] == y[i])) {
			running = false;
		}
	}
        
	//check if head touches left border
	if(x[0] < 0) {
		running = false;
	}
	//check if head touches right border
	if(x[0] > SCREEN_WIDTH) {
		running = false;
	}
	//check if head touches top border
	if(y[0] < 0) {
		running = false;
	}
	//check if head touches bottom border
	if(y[0] > SCREEN_HEIGHT) {
		running = false;
	}
	
if(!running) {
	timer.stop();
    }
    
    }
      public void gameover(Graphics g){
      g.setColor(Color.red);
		g.setFont( new Font("Ink Free",Font.BOLD, 40));// hada l7gem ntA3 lkhate
		FontMetrics metrics1 = getFontMetrics(g.getFont());// hana derna jemla fi matri 
		g.drawString("Score: "+appelsEaten,(SCREEN_WIDTH - metrics1.stringWidth("Score: "+appelsEaten))/2, g.getFont().getSize());
                //g.drawString(sring , ihathiat 3arth ,i7dtyiyat tol)
		//Game Over text
		g.setColor(Color.red);
		g.setFont( new Font("Ink Free",Font.CENTER_BASELINE, 75/*ha ègem lkhat*/));
		FontMetrics metrics2 = getFontMetrics(g.getFont());
		g.drawString("Game Over", (SCREEN_WIDTH - metrics2.stringWidth("Game Over"))/2/*hada bch ygi fel nose*/, SCREEN_HEIGHT/2);
      }
    @Override
    public void actionPerformed(ActionEvent e) {
    
       if(running){
           move();
           chackappel();
           checkcollision();
       }
       repaint();
    }
    
    public class MyKeyAdapter extends KeyAdapter{
         @Override
     public void keyPressed(KeyEvent e){
     
     switch(e.getKeyCode()) {
	case KeyEvent.VK_LEFT: // hana ki tdame 3la buton left
	if(direction != 'R') { // chart bache maidourche 180 daraja
	direction = 'L';
	}
	break;
	case KeyEvent.VK_RIGHT:
	if(direction != 'L') {
	direction = 'R';
	}
	break;
	case KeyEvent.VK_UP:
if(direction != 'D') {
	 direction = 'U';
	}
		break;
case KeyEvent.VK_DOWN:
	if(direction != 'U') {
		direction = 'D';
	}
	break;
	}
     
     
     }
     }
   
}
