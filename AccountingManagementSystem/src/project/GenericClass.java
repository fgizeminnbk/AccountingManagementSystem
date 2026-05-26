/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.awt.Color;
import javax.swing.JComponent;
import javax.swing.*;

/**
 *
 * @author 
 */
public class GenericClass<T extends JComponent> {   
    public void changeTheme(String theme,T... components){ 
        for(T component: components){
        if(theme.equals("Light Theme")){
//        
            if(component instanceof JButton){ 
                ((JButton)component).setForeground(Color.BLACK); 
                 ((JButton)component).setBackground(Color.WHITE);
                
            }else  if(component instanceof JPanel){
                    ((JPanel)component).setBackground(Color.LIGHT_GRAY);  
                }else   if(component instanceof JRadioButton){
               ((JRadioButton)component).setForeground(Color.BLACK);   
         
        }else  if(component instanceof JLabel){ 
                ((JLabel)component).setForeground(Color.BLACK);  
            }   else  if(component instanceof JCheckBox){
                ((JCheckBox)component).setForeground(Color.BLACK); 
            }  else  if(component instanceof JTable){
                ((JTable)component).setForeground(Color.BLACK); 
                  ((JTable)component).setBackground(Color.WHITE);
        }
        }
        else if(theme.equals("Dark Theme")){
//      
                   if(component instanceof JButton){
                ((JButton)component).setForeground(Color.BLACK);
                 ((JButton)component).setBackground(Color.LIGHT_GRAY);
                
            }else  if(component instanceof JPanel){
                    ((JPanel)component).setBackground(Color.DARK_GRAY);
                }else  if(component instanceof JRadioButton){
               ((JRadioButton)component).setForeground(Color.WHITE);
        }else  if(component instanceof JLabel){
                ((JLabel)component).setForeground(Color.WHITE);
                

    } else  if(component instanceof JCheckBox){
                ((JCheckBox)component).setForeground(Color.WHITE);
    
    }else  if(component instanceof JTable){
                ((JTable)component).setForeground(Color.WHITE);
                  ((JTable)component).setBackground(Color.DARK_GRAY);
}
}
}
}
}