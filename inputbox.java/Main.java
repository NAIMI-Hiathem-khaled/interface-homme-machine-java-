    import javax.swing.JOptionPane;
public class Main{
    public static void  main(String[] args ){

        String name =   JOptionPane.showInputDialog("enter your name ");
JOptionPane.showMessageDialog(null, "hellow "+name, "boit", 3);

int age = Integer.parseInt(  JOptionPane.showInputDialog("enter your age "));
JOptionPane.showMessageDialog(null, "your age  "+age, "boit d'ans", 3);


    }
}