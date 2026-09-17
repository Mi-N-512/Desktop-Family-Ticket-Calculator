/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package question2Contributorpt2;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Question2Contributorpt2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        
          String Child= "";
        String Adult = "";
        
        double t1 =0.0;
        double t2 =0.0;
        
        
        
        Child = JOptionPane.showInputDialog("Number of Children");
        Adult = JOptionPane.showInputDialog("Number of adults");
          
        
          t1 = Double.parseDouble(Child) * 25;
          t2 = Double.parseDouble(Adult) * 40;
           
          double no = t1 + t2;
           double vat= ((15*no)/100);
           double total= (vat + no);

      
        
        
   
        System.out.println("Childern price" + t1);
        System.out.println("Adult price" + t2 );
        System.out.println("Total R" + total );
        
       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
