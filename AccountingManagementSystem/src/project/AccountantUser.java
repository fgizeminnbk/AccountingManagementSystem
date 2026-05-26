/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

/**
 *
 * @author 
 */
public class AccountantUser extends Users{
   AccountantUser(){
       super();
   }
    AccountantUser(String nameSurname,String role){
        super(nameSurname,role);
    }
    @Override
    public String displayInformation(){
     String mesaj=  DatabaseManager.findingUserName(LoginFrame.mail,LoginFrame.password)+   "  "+DatabaseManager.findingUserRole(LoginFrame.mail, LoginFrame.password)+" logged into the system";
     return mesaj;
    }
   @Override
    public String displayInformation(String additionalInformation){
        return additionalInformation;
        
    }
}


