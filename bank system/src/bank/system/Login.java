package bank.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*; 
    
public class Login extends JFrame implements ActionListener{
    
    JButton Sign,signUp;   //to be accessed outside the constructor 
    JPasswordField Pin;
    
    Login(){
        setTitle("ATM Simulation");
        
        setLayout(null);  //making this null so that the setRounds() code works
        ImageIcon i = new ImageIcon(ClassLoader.getSystemResource("icons/logo.png"));   //imports image as an icon
        Image dupei= i.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);   //scales the image
        ImageIcon dupe2 = new ImageIcon(dupei);  //converts the image into a icon
        JLabel label = new JLabel(dupe2);   //creates a icon
        label.setBounds(10,10,100,100);      //sets the location of the icon
        add(label);     //sets the icon above the fram
        
        
        JLabel intro = new JLabel("Welcome! Please insert your card");   //text in the frame
        intro.setFont(new Font("Times New Roman",Font.ITALIC, 50));
        intro.setForeground(Color.WHITE);
        intro.setBounds(120,10,1500,100);  //sets location of the texts
        add(intro);
        
        JLabel No = new JLabel("Card Number:");
        No.setFont(new Font("Serif",Font.ROMAN_BASELINE, 30));
        No.setForeground(Color.WHITE);
        No.setBounds(120,160,1500,100);
        add(No);
        
        JTextField cardNo = new JTextField();   //creates a textbox for the input
        cardNo.setBounds(300,190,250,50);
        cardNo.setFont(new Font("Arial",Font.BOLD,14));
        add(cardNo);
                
        JLabel pinNo = new JLabel("PIN:");  
        pinNo.setFont(new Font("Serif",Font.ROMAN_BASELINE, 30));
        pinNo.setForeground(Color.WHITE);
        pinNo.setBounds(240,250,1500,100);
        add(pinNo);
        
        JTextField Pin = new JPasswordField();   //creates a textbox for the input
        Pin.setFont(new Font("Arial",Font.BOLD,14));
        Pin.setBounds(300,275,250,50);
        add(Pin);
        
        //CREATES BUTTONS 
        Sign = new JButton("Sign In");
        Sign.setFont(new Font("Serif",Font.PLAIN, 20));
        Sign.setBounds(300,400,100,30);  
        Sign.setBackground(Color.GRAY);
        Sign.addActionListener(this);
        add(Sign);
        
        signUp = new JButton("Sign Up");
        signUp.setFont(new Font("Serif",Font.PLAIN, 20));
        signUp.setBounds(450,400,100,30);  
        signUp.setBackground(Color.GRAY);
        signUp.addActionListener(this);
        add(signUp);
        
       
        
        Color Custom = new Color (84,185,73);
        getContentPane().setBackground(Custom);  //Changes color of frane;
        
        //creates frame, sets location of frane1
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
       new Login();
    }
    
}
