/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package project;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import static project.Accountant.list2;
import static project.Admin.table2;

/**
 *
 * @author 
 */
public class Transactions extends JFrame {
//public  int mounth;

    /**
     * Creates new form Transactions
     */
    public Transactions() {
        initComponents();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        p.setBackground(Color.WHITE);

        lightThemeItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, KeyEvent.CTRL_DOWN_MASK));

        darkThemeItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_K, KeyEvent.CTRL_DOWN_MASK));

        darkThemeItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
//               
                GenericClass<JComponent> g = new GenericClass<>();

                g.changeTheme("Dark Theme", p, jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, jLabel7, jLabel8, jLabel9, jComboBox1, jComboBox2, incomeRadioButton, expenseRadioButton);

            }
        });

        lightThemeItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
//        
                GenericClass<JComponent> g = new GenericClass<>();

                g.changeTheme("Light Theme", p, jLabel1, jLabel2, jLabel3, jLabel4, jLabel5, jLabel6, jLabel7, jLabel8, jLabel9, jComboBox1, jComboBox2, incomeRadioButton, expenseRadioButton);

            }
        });
        addTransactionButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                try {
                    if(jTextField1.getText().isEmpty() || jTextField2.getText().isEmpty() || jTextField3.getText().isEmpty()|| jComboBox1.getSelectedItem()==null|| jComboBox2.getSelectedItem()==null ||(!incomeRadioButton.isSelected() && !expenseRadioButton.isSelected())){
               JOptionPane.showMessageDialog(null, "Please fill in the blanks", "Error", JOptionPane.ERROR_MESSAGE);
               return;
                    }
                
                    String sayi = jTextField2.getText(); 
                    Float sayi2 = Float.parseFloat(sayi);
                    if (sayi2 <=0) { 
                         JOptionPane.showMessageDialog(null, "You must enter a positive number ", "Error", JOptionPane.ERROR_MESSAGE);
                         return;
                    } else {
                        System.out.println("Valid number");
                       
                    }
                
                
                String selected = " ";
                if (incomeRadioButton.isSelected()) {
                    selected = "Income"; 
                } else 
                    if (expenseRadioButton.isSelected()) {
                        selected = "Expense";
                    }

                
                String tutar = jTextField2.getText();

                float value1 = Float.parseFloat(tutar); 

                DatabaseManager.insertTransactions(jTextField1.getText(), selected, jComboBox1.getSelectedItem().toString(), value1, jTextField3.getText(), jComboBox2.getSelectedItem().toString(), jLabel8.getText(), DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password));  
                if(DatabaseManager.findingUserRole(LoginFrame.mail, LoginFrame.password).equals("Admin")){ 
                     DatabaseManager.showAllTransactionsInTable(table2); 
                }else{
                DatabaseManager.specificUserTransacitonsForList(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password), list2); 
               

                }
                      JOptionPane.showMessageDialog(null, "The transaction was successfully completed","Information",JOptionPane.INFORMATION_MESSAGE);

        
        

                }catch(NumberFormatException e2){
       JOptionPane.showMessageDialog(null, "Please enter a valid and positive number","Information",JOptionPane.INFORMATION_MESSAGE);

                }catch(Exception ex){
                    System.out.println(ex.getMessage());
                    JOptionPane.showMessageDialog(null,"An error occurred","Error",JOptionPane.ERROR_MESSAGE);
                }
        }
        });


        updateTransactionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
//                dispose();
                try {
                    String amount = jTextField2.getText();
                    Float floatAmount = Float.parseFloat(amount); 
                    if (floatAmount > 0) {
                        System.out.println("You have entered a valid number");
                    } else {
                        JOptionPane.showMessageDialog(null, "You must enter a positive number", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException e2) {
                    JOptionPane.showMessageDialog(null, "You must enter a positive number", "Error", JOptionPane.ERROR_MESSAGE);
                }
                String type;
                if (incomeRadioButton.isSelected()) {
                    type = incomeRadioButton.getText();
                } else {
                   type = expenseRadioButton.getText();
                }

                Float floatAmount = Float.parseFloat(jTextField2.getText());

                if (DatabaseManager.findingUserRole(LoginFrame.mail, LoginFrame.password).equals("Admin")) {  
                    DatabaseManager.updateSpecificUserTransaction(Admin.transactionId, type, jComboBox1.getSelectedItem().toString(), floatAmount, jTextField3.getText(), jComboBox2.getSelectedItem().toString()); 
                    DatabaseManager.showAllTransactionsInTable(Admin.table2);
             JOptionPane.showMessageDialog(null,"Transaction edit successful","Information",JOptionPane.INFORMATION_MESSAGE);

                } else if (DatabaseManager.findingUserRole(LoginFrame.mail, LoginFrame.password).equals("Accountant")) { 
                    DatabaseManager.updateSpecificUserTransaction(Accountant.id, type, jComboBox1.getSelectedItem().toString(), floatAmount, jTextField3.getText(), jComboBox2.getSelectedItem().toString());

                    DatabaseManager.specificUserTransacitonsForList(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password), Accountant.list2); 
            JOptionPane.showMessageDialog(null,"Transaction edit successful","Information",JOptionPane.INFORMATION_MESSAGE);

                }

            }
        });
           exitItem.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
             dispose();
           
            }
        });

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

        LocalDateTime now = LocalDateTime.now(); 
        String date = now.format(formatter);
        jLabel8.setText(date);

    }

    public void updateName(String nameSurname) {
        jTextField1.setText(nameSurname);
    }

    public void writeDataToTransactionPage(String nameSurname, String type, String category, Float amount, String description, String currency, String date) {
        jTextField1.setText(nameSurname);   
        jLabel8.setText(date);

//
        jComboBox2.setSelectedItem(currency);
        String tutar2 = String.valueOf(amount);
        jTextField2.setText(tutar2);
        jTextField3.setText(description);
        if (type.equals("Income")) {
            incomeRadioButton.setSelected(true);
        } else {
            expenseRadioButton.setSelected(true);
        }
    
        if (category.equals("Food")) {
            jComboBox1.setSelectedItem("Food");

        } else if (category.equals("Salary")) {
            jComboBox1.setSelectedItem("Salary");
        } else if (category.equals("Transport")) {
            jComboBox1.setSelectedItem("Transport");
        } else if (category.equals("Invoice")) {
            jComboBox1.setSelectedItem("Invoice");
        }
        
        if (currency.equals("TL")) {
            jComboBox2.setSelectedItem("TL");

        } else if (currency.equals("USD")) {
            jComboBox2.setSelectedItem("USD");
        } else if (currency.equals("EURO")) {
            jComboBox2.setSelectedItem("EURO");
        }

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup2 = new javax.swing.ButtonGroup();
        p = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        incomeRadioButton = new javax.swing.JRadioButton();
        expenseRadioButton = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        addTransactionButton = new javax.swing.JButton();
        updateTransactionButton = new javax.swing.JButton();
        jMenuBar2 = new javax.swing.JMenuBar();
        menu = new javax.swing.JMenu();
        lightThemeItem = new javax.swing.JMenuItem();
        darkThemeItem = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        exitItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Imprint MT Shadow", 0, 18)); // NOI18N
        jLabel1.setText("Transaction Account");

        jLabel2.setText("Account holder");

        jLabel3.setText("Type");

        buttonGroup2.add(incomeRadioButton);
        incomeRadioButton.setText("Income");

        buttonGroup2.add(expenseRadioButton);
        expenseRadioButton.setText("Expense");

        jLabel4.setText("Category");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Food", "Salary", "Invoice", "Transport" }));

        jLabel5.setText("Amount");

        jLabel6.setText("Description");

        jLabel7.setText("Currency");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TL", "EURO", "USD" }));

        jLabel8.setText("jLabel8");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/transactionsimages.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        addTransactionButton.setText("Add Transaction");

        updateTransactionButton.setText("Update Transaction");

        javax.swing.GroupLayout pLayout = new javax.swing.GroupLayout(p);
        p.setLayout(pLayout);
        pLayout.setHorizontalGroup(
            pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pLayout.createSequentialGroup()
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pLayout.createSequentialGroup()
                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pLayout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(pLayout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addGap(79, 79, 79)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pLayout.createSequentialGroup()
                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(39, 39, 39)
                                        .addComponent(incomeRadioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(67, 67, 67)
                                        .addComponent(expenseRadioButton, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(pLayout.createSequentialGroup()
                                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel4))
                                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pLayout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(25, 25, 25))
                                            .addGroup(pLayout.createSequentialGroup()
                                                .addGap(18, 18, 18)
                                                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(jTextField3, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                                                        .addComponent(jTextField2))))))))
                            .addGroup(pLayout.createSequentialGroup()
                                .addGap(34, 34, 34)
                                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pLayout.createSequentialGroup()
                        .addGap(232, 232, 232)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pLayout.createSequentialGroup()
                        .addGap(484, 484, 484)
                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(addTransactionButton)
                            .addComponent(updateTransactionButton))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pLayout.setVerticalGroup(
            pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel1))
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pLayout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(incomeRadioButton)
                            .addComponent(expenseRadioButton))
                        .addGap(40, 40, 40)
                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(99, 99, 99)
                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(72, 72, 72)
                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(62, 62, 62)
                        .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pLayout.createSequentialGroup()
                        .addGap(68, 68, 68)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(15, 15, 15)
                .addComponent(addTransactionButton)
                .addGap(18, 18, 18)
                .addComponent(updateTransactionButton)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        menu.setText("Options");

        lightThemeItem.setText("Light Theme");
        lightThemeItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lightThemeItemActionPerformed(evt);
            }
        });
        menu.add(lightThemeItem);

        darkThemeItem.setText("Dark Theme");
        menu.add(darkThemeItem);
        menu.add(jSeparator1);

        exitItem.setText("Exit");
        menu.add(exitItem);

        jMenuBar2.add(menu);

        setJMenuBar(jMenuBar2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(p, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(p, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lightThemeItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lightThemeItemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lightThemeItemActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
//        System.out.println(new Transactions().mounth);
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Transactions.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Transactions.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Transactions.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Transactions.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Transactions().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JButton addTransactionButton;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.JMenuItem darkThemeItem;
    private javax.swing.JMenuItem exitItem;
    private javax.swing.JRadioButton expenseRadioButton;
    private javax.swing.JRadioButton incomeRadioButton;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    public static javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JMenuItem lightThemeItem;
    private javax.swing.JMenu menu;
    private javax.swing.JPanel p;
    public static javax.swing.JButton updateTransactionButton;
    // End of variables declaration//GEN-END:variables
}
