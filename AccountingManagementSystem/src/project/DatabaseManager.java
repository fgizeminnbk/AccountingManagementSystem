/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;

import java.awt.BorderLayout;
import java.awt.List;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author 
 */
public class DatabaseManager {
   

    public static  Connection connect() {
        Connection con = null;
        try {
            String url = "jdbc:sqlite:db\\users.db";
            con = DriverManager.getConnection(url);
            if (con != null) {
                System.out.println("Successfully connected to the database");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return con;

    }

    public static  Connection connect2() {
        Connection con = null;
        try {
            String url = "jdbc:sqlite:db\\transactions.db";
            con = DriverManager.getConnection(url);
            if (con != null) {
                System.out.println("Successfully connected to the database");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return con;

    }

    public static void main(String[] args) {
        connect();
        connect2();
    }

    public static void insertUserData(String nameSurname, String phone, String mail, String password, String role) {
        String sqlVeri = "INSERT INTO users(nameSurname,phone,mail,password,role) VALUES(?,?,?,?,?)";
        try (Connection con = connect(); PreparedStatement statement = con.prepareStatement(sqlVeri)) {
            statement.setString(1, nameSurname);
            statement.setString(2, phone);
            statement.setString(3, mail);
            statement.setString(4, password);
            statement.setString(5, role);
            statement.executeUpdate();

            System.out.println("Data has been added");
        } catch (SQLException e) {
            System.out.println("Data could not be added:" + e.getMessage());
            JOptionPane.showMessageDialog(null,"This mail is being used by someone else","Error",JOptionPane.ERROR_MESSAGE);

        }
    }

    public static String findingUserRole(String mail, String password) {
        String sqlVeri = "SELECT role FROM users WHERE mail =? AND password= ?";
        String role = null;
        try (Connection con = connect(); PreparedStatement s = con.prepareStatement(sqlVeri)) {
            s.setString(1, mail);
            s.setString(2, password);
            ResultSet r = s.executeQuery();  
            if (r.next()) {
                role = r.getString("role"); 
                r.close();
                s.close();
                con.close();

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
        return role;
    }

    public static String findingUserName(String mail, String password) {
        String sqlVeri = "SELECT nameSurname FROM users WHERE mail =? AND password= ?";
        String nameSurname = null;
        try (Connection con = connect(); PreparedStatement s = con.prepareStatement(sqlVeri)) {
            s.setString(1, mail);
            s.setString(2, password);
            ResultSet r = s.executeQuery();  
            if (r.next()) { 
                nameSurname = r.getString("nameSurname"); 
                r.close();
                s.close();
                con.close();

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
        return nameSurname;
    }

    public static int findingUserId(String mail, String password) {
        String sqlVeri = "SELECT id FROM users WHERE mail =? AND password= ?";
        int id = 0;
        try (Connection con = connect(); PreparedStatement s = con.prepareStatement(sqlVeri)) {
            s.setString(1, mail);
            s.setString(2, password);
            ResultSet r = s.executeQuery();  
            if (r.next()) { 
                id = r.getInt("id"); 
                r.close();
                s.close();
                con.close();

            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
        return id;
    }

    public static void deleteUser( int userId) { 
        String sqlVeri = "DELETE FROM users WHERE   id = ? "; 

        try (Connection con = connect(); PreparedStatement s = con.prepareStatement(sqlVeri)) {
           
            
            s.setInt(1, userId);
            s.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void showUserDataInTable(JTable t) {
        String[] columnsName = {"id", "nameSurname", "phone", "mail", "password", "role"};
        DefaultTableModel table = new DefaultTableModel(columnsName, 0);
         
                 
        String sqlVeri = "SELECT * FROM users";
        try (Connection con = connect(); Statement s = con.createStatement(); ResultSet r = s.executeQuery(sqlVeri)) {
            while (r.next()) {
                int id = r.getInt("id");
                String nameSurname = r.getString("nameSurname");

                String phone = r.getString("phone");
                String mail = r.getString("mail");
                String password = r.getString("password");
                String role = r.getString("role");

                table.addRow(new Object[]{id, nameSurname, phone, mail, password, role});

            }
            t.setModel(table);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateUserInformation(int id, String nameSurname, String phone, String mail, String password, String role) {
        String oldMail = null;
        String sqlVeri = "SELECT mail FROM users WHERE  id = ?";
        try (Connection con = connect(); PreparedStatement s = con.prepareStatement(sqlVeri)) {


            s.setInt(1, id);
            ResultSet r = s.executeQuery();
            if (r.next()) {
                oldMail = r.getString("mail");
                

            }
            if (oldMail != null && !oldMail.equals(mail)) {
                String sqlVeri2 = "SELECT id FROM users WHERE mail= ?  AND id != ?";

                try (PreparedStatement s2 = con.prepareStatement(sqlVeri2)) {
                    s2.setString(1, mail);
                    s2.setInt(2, id);
                    ResultSet r2 = s2.executeQuery();
                    if (r2.next()) {
                        JOptionPane.showMessageDialog(null, "This mail hass already been used.","Error",JOptionPane.ERROR_MESSAGE);
                        return;

                    }
                }
            }

            String update = "UPDATE users SET nameSurname=?, phone=? ,mail=?, password=?,role=? WHERE id=?";
            try (PreparedStatement s3 = con.prepareStatement(update)) {
                s3.setString(1, nameSurname);
                s3.setString(2, phone);
                s3.setString(3, mail);
                s3.setString(4, password);
                s3.setString(5, role);
                s3.setInt(6, id);
                
                int result = s3.executeUpdate();
            if (result>0){
                
                JOptionPane.showMessageDialog(null,"Update Successful","Information",JOptionPane.INFORMATION_MESSAGE);
               
                
            }else{
                  JOptionPane.showMessageDialog(null,"Update unsuccessful","Error",JOptionPane.ERROR_MESSAGE);
           
            }
            }
        } catch (SQLException e) {
          e.printStackTrace();
        }
    }

    public static void insertTransactions(String nameSurname, String type, String category, float amount, String description, String currency, String date, int userId) {
        String sqlVeri = "INSERT INTO transactions(nameSurname,type,category,amount,description,currency,date,userId) VALUES (?,?,?,?,?,?,?,?) ";
        try (Connection con = connect2(); PreparedStatement s = con.prepareStatement(sqlVeri)) {
            s.setString(1, nameSurname);
            s.setString(2, type);

            s.setString(3, category);

            s.setFloat(4, amount);

            s.setString(5, description);
            s.setString(6, currency);
            s.setString(7, date);
            s.setInt(8, userId);
            s.executeUpdate(); 
            System.out.println("islem eklendi");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void showAllTransactionsInTable(JTable t) {
String[] columnsName = {"id", "nameSurname", "type", "category", "amount", "description", "currency", "date", "userId"};
       DefaultTableModel model2 = new DefaultTableModel(columnsName, 0);


        String sqlVeri = "SELECT * FROM transactions";
        try (Connection con = connect2(); 
                Statement s = con.createStatement();
                ResultSet r = s.executeQuery(sqlVeri)) {
            while (r.next()) {
                Integer id = r.getInt("id");
                String nameSurname = r.getString("nameSurname");
                String type = r.getString("type");
                String category = r.getString("category");
                Float amount = r.getFloat("amount");
                String description = r.getString("description");
                String currency= r.getString("currency");
                String date = r.getString("date");
                int userId = r.getInt("userId");
                model2.addRow(new Object[]{id, nameSurname, type, category, amount, description, currency, date, userId});

            }
            t.setModel(model2);
           

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Something is wrong");
        }
    }



    public static void specificUserTransacitonsForList(int userId, JList list) {
        DefaultListModel<String> model = new DefaultListModel<>();
        String sqlVeri = "SELECT * FROM transactions WHERE userId=?";
        try (Connection con = connect2(); PreparedStatement s = con.prepareStatement(sqlVeri)) {

            s.setInt(1, userId);

            ResultSet r = s.executeQuery();
            s.setInt(1, userId);
            while (r.next()) {
                Integer id = r.getInt("id");
                String nameSurname = r.getString("nameSurname");
                String type= r.getString("type");
                String category = r.getString("category");
                Float amount= r.getFloat("amount");
                String description = r.getString("description");
                String currency = r.getString("currency");
                String date = r.getString("date");

                String information = id + ",    " + nameSurname + ",   " + type + ",   " + category + ",   " + amount + ",   " + description + ",  " + currency + ",   " + date+ ",   ";
                model.addElement(information);
            }

            list.setModel(model);

        } catch (SQLException e) {
            System.out.println(e.getMessage());

        }
    }

    public static void deleteTransactions(int id) {
        String sqlVeri = "DELETE FROM transactions WHERE id=?";

        try (Connection con = connect2(); PreparedStatement s = con.prepareStatement(sqlVeri)) {
            s.setInt(1, id);
            s.executeUpdate();
JOptionPane.showMessageDialog(null,"Delete transaction successful","Information",JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
  
    public static void specificUserTransactionsForTable(int userId,JTable t) {
String[] columnsName = {"id", "nameSurname", "type", "category", "amount", "description", "currency", "date", "userId"};
       DefaultTableModel model2 = new DefaultTableModel(columnsName, 0);


        String sqlVeri = "SELECT id,nameSurname,type,category,amount,description,currency,date,userId FROM transactions WHERE userId=?";
        try (Connection con = connect2();
                PreparedStatement s = con.prepareStatement(sqlVeri)){ 
            
               s.setInt(1, userId); 
               
                ResultSet r = s.executeQuery(); 
          
            while (r.next()) { 
                int id=r.getInt("id");  
                String nameSurname= r.getString("nameSurname");
                String type = r.getString("type");
                String category = r.getString("category");
                Float amount = r.getFloat("amount");
                String description = r.getString("description");
                String currency = r.getString("currency");
                String date = r.getString("date");
              
                model2.addRow(new Object[]{id, nameSurname, type, category, amount, description, currency, date, userId});

            }
            t.setModel(model2);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateSpecificUserTransaction(int id, String type, String category, Float amount, String description, String currency) { // islem id
        String sqlVeri = "UPDATE  transactions SET  type=? , category=? , amount=?, description=? ,currency=? WHERE id=?";
        try (Connection con = connect2(); PreparedStatement s = con.prepareStatement(sqlVeri)) {

            s.setString(1, type);
            s.setString(2, category);
            s.setFloat(3, amount);
            s.setString(4, description);
            s.setString(5, currency);
            s.setInt(6, id);
            s.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
   public static float incomeCalculation(int selectedMonth){
       float income=0;
       int month=0;
      String sqlVeri="SELECT date,type,amount,currency FROM transactions";
      try(Connection con=connect2();
              Statement s=con.createStatement();
              ResultSet r=s.executeQuery(sqlVeri)){
          while(r.next()){
              String islemSaati=r.getString("date");
         String type=r.getString("type");
         Float amount=r.getFloat("amount");
         String currency=r.getString("currency");
           DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        LocalDateTime ldt=LocalDateTime.parse(islemSaati,formatter);
         month=ldt.getMonthValue();
         if( month== selectedMonth && type.equals("Income") && currency.equals("TL")){
             income+=amount;
         }else
             if( month== selectedMonth && type.equals("Income") && currency.equals("USD")){
                float newAmount=amount*35;
                income+=newAmount;
             }else
             if( month== selectedMonth && type.equals("Income") && currency.equals("EURO")){
                float newAmount=amount*45;
                income+=newAmount;
             }
          }
      }catch(SQLException e){
              System.out.println(e.getMessage());
              }
              
              return income;
         
   }
    public static float expensesCalculation(int selectedMonth) {
       float expense=0;
    int month=0;
      String sqlVeri="SELECT date,type,amount,currency FROM transactions";
      
      try(Connection con=connect2();
              Statement s=con.createStatement();
              ResultSet r=s.executeQuery(sqlVeri)){
          while(r.next()){
         String date=r.getString("date");
         String type=r.getString("type");
         Float amount=r.getFloat("amount");
         String currency=r.getString("currency");
          DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        LocalDateTime ldt=LocalDateTime.parse(date,formatter);
       month=ldt.getMonthValue();
       
         
        
         if( month== selectedMonth&& type.equals("Expense") && currency.equals("TL")){
            expense+=amount;
         }else
             if(month== selectedMonth&& type.equals("Expense") && currency.equals("USD")){
                float newAmount=amount*35;
               expense+=newAmount;
             }else
             if(month== selectedMonth && type.equals("Expense") && currency.equals("EURO")){
                float newAmount=amount*35;
                expense+=newAmount;
             }
          }
         
      }catch(SQLException e){
              System.out.println(e.getMessage());
              }
              
    return expense ;          
    }
   
    public static float balanceCalculation(int selectedMonth){
     float income=incomeCalculation(selectedMonth);
        float expense=expensesCalculation(selectedMonth);
        float balance=income-expense;
      return balance;
    }
    public static float specificUserIncomeCalculation(int userId){
        float income=0;
      
        String sqlVeri="SELECT amount,type,currency FROM transactions WHERE userId=? ";
        try(Connection con=connect2();
                PreparedStatement s=con.prepareStatement(sqlVeri)){
            s.setInt(1, userId);
            ResultSet r=s.executeQuery();
            while(r.next()){
            String type=r.getString("type");
           Float amount=r.getFloat("amount");
           String currency=r.getString("currency");
            if( type.equals("Income") && currency.equals("TL")){
             income+=amount;
         }else
             if( type.equals("Income") && currency.equals("USD")){
                float newAmount=amount*35;
               income+=newAmount;
             }else
             if( type.equals("Income") && currency.equals("EURO")){
                float newAmount=amount*35;
               income+=newAmount;
             }
            }
                   }catch(SQLException e){
            
                           System.out.println(e.getMessage());
                           
        }
      return income;
        
    }
    public static float specificUserExpensesCalculation(int userId){
         float expense=0;
      
        String sqlVeri="SELECT amount,type,currency FROM transactions WHERE userId=? ";
        try(Connection con=connect2();
                PreparedStatement s=con.prepareStatement(sqlVeri)){
            s.setInt(1, userId);
            ResultSet r=s.executeQuery();
            while(r.next()){
              
            
            String type=r.getString("type");
           Float amount=r.getFloat("amount");
           String currency=r.getString("currency");
            if( type.equals("Expense") && currency.equals("TL")){
             expense+=amount;
         }else
             if( type.equals("Expense") && currency.equals("USD")){
                float newAmount=amount*35;
              expense+=newAmount;
             }else
             if( type.equals("Expense") && currency.equals("EURO")){
                float newAmount=amount*35;
                expense+=newAmount;
             }
            }
                   }catch(SQLException e){
                   System.out.println(e.getMessage());
        }
      return expense;
        
    }

     public static float specificUserProfitAndLossCalculation(int userId){
     float income= specificUserIncomeCalculation(userId);
        float expense= specificUserExpensesCalculation(userId);
        float balance=income-expense;
      return balance;
    }
    
    


}
