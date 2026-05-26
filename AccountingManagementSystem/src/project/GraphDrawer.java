/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JFrame;
import javax.swing.JPanel;
import static project.Admin.no;

/**
 *
 * @author 
 */
public class GraphDrawer extends JPanel { 
        float[]data;

    public GraphDrawer(float[]data){
   this.data=data;
}
    

     protected void paintComponent(Graphics g){ 
          super.paintComponent(g);
         Graph(g);
     }
     public  void Graph(Graphics g){
          super.paintComponent(g);
      
       int rectWidth=40;
       int space =20;
       int heightPanel=getHeight(); 
       int maxCoveredArea=(int)(heightPanel*0.8); 
      
       float max=0;
       for(float v: data){  
           if(v>max){
               max=v;
           }
       }
        for(int i =0;i<data.length;i++){
             if(i==0){ 
            g.setColor(Color.RED);
        }else
            if(i==1){
                g.setColor(Color.BLUE);
            }else{
                g.setColor(Color.PINK);
            }
     int rectHeight=Math.round((data[i]/max)*maxCoveredArea); 
     int x=30+i*(rectWidth +space); 
     int y=heightPanel-rectHeight-30; // 
     
    
     
         g.fillRect(x,y, rectWidth,rectHeight); 
         
                  
        
       
            
    }
    
     
   
     }
  

           
        }
    


