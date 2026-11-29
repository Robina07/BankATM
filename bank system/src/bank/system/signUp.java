package bank.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


public class signUp extends JFrame implements ActionListener {
    long random;
    JTextField nameOne;
    signUp(){
        
        setLayout(null);
        
        Random forum = new Random();
        random = Math.abs((forum.nextLong()%9000L)+1000L);
        JLabel name = new JLabel("Name :");
        name.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        name.setBounds(20,10,1500,100);
        add(name); 
        
        nameOne = new JTextField();
        nameOne.setBounds(100,30,500,50);
        add(nameOne);
                
        Color Custom = new Color (84,185,73);
        getContentPane().setBackground(Custom);  
 
        setSize(900,580);    
        setVisible(true);
        setLocation(350,150);
}
    
    
    public void actionPerformed(ActionEvent ae){
       if(ae.getSource()==Sign){          //recognises which button is clicked 
            
       }else if(ae.getSource()==signUp){
          
       }
   }
        
    public static void main(String args[]){
       new signUp();
    }
}
