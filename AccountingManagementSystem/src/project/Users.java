/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author 
 */
public  class Users {
    
    String name;
    String rol;
    Users(){
        
    }
    Users(String name,String rol){
        this.name=name;
        
        
        this.rol=rol;
    }
    public  String displayInformation(){
       String message="Welcome";
               return message;
    }
   
    public String displayInformation(String additionalInformation){
        return additionalInformation;
        
    }
}
