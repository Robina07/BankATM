package bank.system;
import java.sql.*;



public class Conn{
    Connection c;
    Statement s;
    public Conn(){
        
        try{
            c =DriverManager.getConnection("jdbc:mysql:///banksystem", "root","robi2007");  //connection strig to our database
            s = c.createStatement();
                
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
        
}
