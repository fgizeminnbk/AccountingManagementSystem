/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package project;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import static java.awt.image.ImageObserver.HEIGHT;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author 
 */
public class Accountant extends JFrame {

    public static int id;

    /**
     * Creates new form Accountant
     */
    public Accountant() {
        initComponents();
        incomeLabel.setText(" ");
        expenseLabel.setText(" ");
        balanceLabel.setText(" ");
 
        chooseColor.setText("Choose Color");
        chooseColor.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Color initialColor = Color.WHITE; 
                Color color = JColorChooser.showDialog(null, "Choose color", initialColor); 
                list2.setBackground(color); 

            }
        });
      
 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setLayout(new BorderLayout());
        JPanel rightPanel = new JPanel();
          
        JPanel leftPanel = new JPanel();
        nameLabel.setText(" ");
        idLabel.setText("id           " + DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password));   
//
        JSplitPane p = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
        setTitle("Accountant");

        p.setDividerLocation(500);

        add(p, BorderLayout.CENTER);

        addTransactionButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                Transactions t = new Transactions(); 
                t.setVisible(true);
                t.updateName(nameLabel.getText()); 
                t.updateTransactionButton.setEnabled(false); 
               t.jTextField1.setEnabled(false); 
            }
        });

        currencyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                CurrencyCalculater d = new CurrencyCalculater(); 
                d.setVisible(true);
            }
        });

       rightPanel.setBackground(Color.LIGHT_GRAY);
        leftPanel.setBackground(Color.LIGHT_GRAY);
        jPanel1.setBackground(Color.LIGHT_GRAY);
        leftPanel.setLayout(null);

        DatabaseManager.specificUserTransacitonsForList(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password), list2); 

        jScrollPane2.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        jScrollPane2.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        lightThemeItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {


 GenericClass<JComponent> g=new GenericClass<>();
        
               g.changeTheme("Light Theme",jLabel1,nameLabel,idLabel,rightPanel,leftPanel,jLabel10,jLabel11,accountHolderLabel,incomeLabel,expenseLabel,balanceLabel); 
            
        
          
            
            }

        });

        darkThemeItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

 GenericClass<JComponent> g=new GenericClass<>(); 
        
               g.changeTheme("Dark Theme",jLabel1,nameLabel,idLabel,jLabel11,accountHolderLabel,incomeLabel,expenseLabel,balanceLabel,rightPanel,leftPanel,jLabel10);
           
           
            }

        });
          listColorItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

 JOptionPane.showMessageDialog(null, "You can right-click on the list and choose any color you like for it","Information",JOptionPane.INFORMATION_MESSAGE); 
           
           
            }

        });
        
        
        deleteTransactionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedIndex=list2.getSelectedIndex();
                if(selectedIndex==-1){  
                     JOptionPane.showMessageDialog(null,"Please select a transaction to delete!","Error",JOptionPane.ERROR_MESSAGE);
                }else{
               
                String selectedItem = (String) list2.getSelectedValue(); 
               
                if (selectedItem != null) { 
                    String[] data = selectedItem.split(","); 
                    String id = data[0].trim(); 
                    int id2 = Integer.parseInt(id); 
                    DatabaseManager.deleteTransactions(id2); 
                    DatabaseManager.specificUserTransacitonsForList(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password), list2); 

                    

                }

            }
        }
        });
         exitItem.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
             dispose();
             JOptionPane.showMessageDialog(null,"Logout successful.You are being redirected to the login screen","Information",JOptionPane.INFORMATION_MESSAGE);

             new LoginFrame().setVisible(true);
            }
        });


        editTransactionButton.addActionListener(new ActionListener() {
            
            public void actionPerformed(ActionEvent e) {
                int selectedIndex=list2.getSelectedIndex();
     if(selectedIndex==-1){
         JOptionPane.showMessageDialog(null,"Please select the user of view for editing","Error",JOptionPane.ERROR_MESSAGE);
     }else{
            
       
                String selected = (String) list2.getSelectedValue(); 
                String[] data = selected.split(","); 
                String id2 = data[0].trim(); 
                id = Integer.parseInt(id2); 
                String nameSurname = data[1].trim(); 
                String type = data[2].trim();  
                String category = data[3].trim();  
                String amount = data[4].trim(); 
                Float floatAmount= Float.parseFloat(amount);
                String description = data[5].trim(); 
                String currency = data[6].trim(); 
                String date= data[7].trim(); 

                Transactions t = new Transactions();
                t.setVisible(true);
                t.updateName(nameLabel.getText());

                t.addTransactionButton.setEnabled(false); 
               t.jTextField1.setEnabled(false); 

                t.writeDataToTransactionPage(nameSurname, type, category, floatAmount, description, currency, date); 

            }
        }
        });
        
    viewGraphButton.addActionListener(new ActionListener(){
        public void actionPerformed(ActionEvent e){
            
            float[]data={DatabaseManager. specificUserIncomeCalculation(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password)),DatabaseManager. specificUserExpensesCalculation(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password)),DatabaseManager.specificUserProfitAndLossCalculation(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password))}; 
                     GraphDrawer g=new GraphDrawer(data);  
                    leftPanel.add(g);
                     g.setBounds(10,500,300,250);
                     incomeLabel.setText(String.valueOf(DatabaseManager. specificUserIncomeCalculation(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password)))); 
                expenseLabel.setText(String.valueOf(DatabaseManager. specificUserExpensesCalculation(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password)))); 

                balanceLabel.setText(String.valueOf(DatabaseManager.specificUserProfitAndLossCalculation(DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password)))); 


                     
        }
  
    });
}

    public void updateName(String nameSurname) {
        nameLabel.setText(nameSurname); 

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPopupMenu1 = new javax.swing.JPopupMenu();
        chooseColor = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        accountHolderLabel = new javax.swing.JLabel();
        addTransactionButton = new javax.swing.JButton();
        deleteTransactionButton = new javax.swing.JButton();
        currencyButton = new javax.swing.JButton();
        editTransactionButton = new javax.swing.JButton();
        nameLabel = new javax.swing.JLabel();
        idLabel = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        list2 = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        viewGraphButton = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        incomeLabel = new javax.swing.JLabel();
        expenseLabel = new javax.swing.JLabel();
        balanceLabel = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        lightThemeItem = new javax.swing.JMenuItem();
        darkThemeItem = new javax.swing.JMenuItem();
        listColorItem = new javax.swing.JMenuItem();
        jSeparator2 = new javax.swing.JPopupMenu.Separator();
        exitItem = new javax.swing.JMenuItem();

        chooseColor.setText("jMenuItem1");
        jPopupMenu1.add(chooseColor);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setPreferredSize(new java.awt.Dimension(180, 180));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/accountantimage.png"))); // NOI18N
        jLabel2.setText("jLabel2");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE))
        );

        accountHolderLabel.setText("Accountant:");

        addTransactionButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon2.jpg"))); // NOI18N
        addTransactionButton.setText("Add Transaction");

        deleteTransactionButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon3.png"))); // NOI18N
        deleteTransactionButton.setText("Delete Transaction");

        currencyButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon5.png"))); // NOI18N
        currencyButton.setText("Currency");

        editTransactionButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon4.png"))); // NOI18N
        editTransactionButton.setText("Edit Transaction");

        nameLabel.setText("jLabel1");

        idLabel.setText("jLabel3");

        list2.setComponentPopupMenu(jPopupMenu1);
        jScrollPane2.setViewportView(list2);

        jLabel1.setFont(new java.awt.Font("Imprint MT Shadow", 0, 14)); // NOI18N
        jLabel1.setText("VIEW AND MANAGE TRANSACTIONS");

        viewGraphButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon1.png"))); // NOI18N
        viewGraphButton.setText("view graph");

        jLabel4.setForeground(new java.awt.Color(255, 51, 51));
        jLabel4.setText("Income:");

        jLabel5.setForeground(new java.awt.Color(0, 0, 255));
        jLabel5.setText("Expense:");

        jLabel6.setForeground(new java.awt.Color(255, 153, 153));
        jLabel6.setText("Balance:");

        incomeLabel.setText("jLabel7");

        expenseLabel.setText("jLabel8");

        balanceLabel.setText("jLabel9");

        jLabel10.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        jLabel10.setText(" List Form> TransactionId,name, type,category,description,amount,currency,date ");

        jLabel11.setFont(new java.awt.Font("Imprint MT Shadow", 2, 18)); // NOI18N
        jLabel11.setText("Options:");

        jMenu1.setText("Options");

        lightThemeItem.setText("Light Theme");
        jMenu1.add(lightThemeItem);

        darkThemeItem.setText("Dark Theme");
        darkThemeItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                darkThemeItemActionPerformed(evt);
            }
        });
        jMenu1.add(darkThemeItem);

        listColorItem.setText("List Color");
        jMenu1.add(listColorItem);
        jMenu1.add(jSeparator2);

        exitItem.setText("Exit");
        jMenu1.add(exitItem);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 48, Short.MAX_VALUE)))
                        .addGap(21, 21, 21)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(expenseLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(incomeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(balanceLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(6, 6, 6))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(55, 55, 55)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 347, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(143, 143, 143)
                                .addComponent(viewGraphButton))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(jLabel10)))
                        .addGap(0, 64, Short.MAX_VALUE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(editTransactionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(currencyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(deleteTransactionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(addTransactionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(108, 108, 108))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(idLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(accountHolderLabel)
                                .addGap(18, 18, 18)
                                .addComponent(nameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(27, 27, 27))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(viewGraphButton)
                        .addGap(22, 22, 22))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(accountHolderLabel)
                            .addComponent(nameLabel))
                        .addGap(18, 18, 18)
                        .addComponent(idLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11)
                        .addGap(26, 26, 26)
                        .addComponent(addTransactionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(deleteTransactionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(48, 48, 48)))
                .addComponent(editTransactionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(incomeLabel))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(expenseLabel))
                        .addGap(31, 31, 31))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(currencyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(balanceLabel))
                .addContainerGap(79, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void darkThemeItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_darkThemeItemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_darkThemeItemActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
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
            java.util.logging.Logger.getLogger(Accountant.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Accountant.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Accountant.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Accountant.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Accountant().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel accountHolderLabel;
    private javax.swing.JButton addTransactionButton;
    private javax.swing.JLabel balanceLabel;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JMenuItem chooseColor;
    private javax.swing.JButton currencyButton;
    private javax.swing.JMenuItem darkThemeItem;
    private javax.swing.JButton deleteTransactionButton;
    private javax.swing.JButton editTransactionButton;
    private javax.swing.JMenuItem exitItem;
    private javax.swing.JLabel expenseLabel;
    private javax.swing.JLabel idLabel;
    private javax.swing.JLabel incomeLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPopupMenu.Separator jSeparator2;
    private javax.swing.JMenuItem lightThemeItem;
    public static javax.swing.JList<String> list2;
    private javax.swing.JMenuItem listColorItem;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JButton viewGraphButton;
    // End of variables declaration//GEN-END:variables
}
