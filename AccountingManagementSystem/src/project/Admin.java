/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package project;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;
import static project.Accountant.id;
import static project.Accountant.list2;

/**
 *
 * @author 
 */
public class Admin extends JFrame {

    public static int no;
    public static int userId;
    public static int transactionId;
    public static float income;

    public Admin() {

        initComponents();
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        jLabel4.setText("id:" + DatabaseManager.findingUserId(LoginFrame.mail, LoginFrame.password)); 

        incomeLabel.setText(" ");
        expenseLabel.setText(" ");
        balanceLabel.setText("");

        ligthThemeItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, KeyEvent.CTRL_DOWN_MASK));

        darkThemeItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_K, KeyEvent.CTRL_DOWN_MASK));

        nameLabel.setText(" ");

        viewGraphButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedMonth = (String) jSpinner2.getValue(); 
                no = 0;
                switch (selectedMonth) {
                    case "January":
                        no = 1;
                        break;
                    case "February":
                        no = 2;
                        break;
                    case "March":
                        no = 3;
                        break;
                    case "April":
                        no = 4;
                        break;
                    case "May":
                        no = 5;
                        break;
                    case "June":
                        no = 6;
                        break;
                    case "July":
                        no = 7;
                        break;
                    case "August":
                        no = 8;
                        break;
                    case "September":
                        no = 9;
                        break;
                    case "October":
                        no = 10;
                        break;
                    case "November":
                        no = 11;
                        break;
                    case "December":
                        no = 12;
                        break;

                }

                incomeLabel.setText(String.valueOf(DatabaseManager.incomeCalculation(no)));
                expenseLabel.setText(String.valueOf(+DatabaseManager.expensesCalculation(no)));
                balanceLabel.setText(String.valueOf(+DatabaseManager.balanceCalculation(no)));
                float[] data = {DatabaseManager.incomeCalculation(no), DatabaseManager.expensesCalculation(no), DatabaseManager.balanceCalculation(no)};

                GraphDrawer g1 = new GraphDrawer(data); 

                reportPanel.add(g1);
                g1.setBounds(200, 100, 500, 300);
            }

        });

        new DatabaseManager().showUserDataInTable(table); 

        addAccountantButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                AddUserFrame f = new AddUserFrame();
                f.setVisible(true);
                AddUserFrame.updateRecordButton.setEnabled(false); 

            }
        });

        deleteAccountantButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int selected = table.getSelectedRow(); 
                if (selected == -1) {
                    JOptionPane.showMessageDialog(null, "Please select the user to the deleted", "Error", JOptionPane.ERROR_MESSAGE);
                } else { 


                    int userId = Integer.parseInt(table.getValueAt(selected, 0).toString());
                    DatabaseManager.deleteUser(userId); 

                    new DatabaseManager().showUserDataInTable(table); 
          JOptionPane.showMessageDialog(null, "Deletion successful", "Information", JOptionPane.INFORMATION_MESSAGE);


                }
            }
        });

        editAccountantButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selected = table.getSelectedRow();

                if (selected == -1) {
                    JOptionPane.showMessageDialog(null, "Please select the user to be corrected", "Error", JOptionPane.ERROR_MESSAGE);
                } else {

                    userId = Integer.parseInt(table.getValueAt(selected, 0).toString()); 

                    String nameSurname = table.getValueAt(selected, 1).toString(); 
                    String phone = table.getValueAt(selected, 2).toString();
                    String mail = table.getValueAt(selected, 3).toString();
                    String password = table.getValueAt(selected, 4).toString();
                    String role = table.getValueAt(selected, 5).toString();

                    AddUserFrame a = new AddUserFrame();
                    a.setVisible(true);
                    AddUserFrame.addRecordButton.setEnabled(false);
                    AddUserFrame.jCheckBox2.setEnabled(false);
                    AddUserFrame.jCheckBox3.setEnabled(false);
           
                    a.writingDataOnTheForm(nameSurname, phone, mail, password, role); 


                }
            }
        });
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                JOptionPane.showMessageDialog(null, "Logout successful.You are being redirected to the login screen", "Information", JOptionPane.INFORMATION_MESSAGE);
                new LoginFrame().setVisible(true);
            }
        });

        new DatabaseManager().showAllTransactionsInTable(table2); 

        addTransactionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Transactions t = new Transactions();
                t.setVisible(true);
                t.updateName(nameLabel.getText());
                Transactions.updateTransactionButton.setEnabled(false);
                t.jTextField1.setEditable(false);

            }
        });
        deleteTransactionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selected = table2.getSelectedRow(); 
                if (selected == -1) {

                    JOptionPane.showMessageDialog(null, "Please select the transaction to be deleted", "Error", JOptionPane.ERROR_MESSAGE);
                } else {

                    int transactionId = Integer.parseInt(table2.getValueAt(selected, 0).toString());  

                    DatabaseManager.deleteTransactions(transactionId); 

                    DatabaseManager.showAllTransactionsInTable(table2);

                }
            }
        });
        editTransactionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int selected = table2.getSelectedRow();
                if (selected == -1) {

                    JOptionPane.showMessageDialog(null, "Please select a transaction to be corrected", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    transactionId = Integer.parseInt(table2.getValueAt(selected, 0).toString()); 
                    String nameSurname = table2.getValueAt(selected, 1).toString();
                    String type = table2.getValueAt(selected, 2).toString();
                    String category = table2.getValueAt(selected, 3).toString();
                    String amount = table2.getValueAt(selected, 4).toString();
                    Float floatAmount = Float.parseFloat(amount);
                    String description = table2.getValueAt(selected, 5).toString();
                    String currency = table2.getValueAt(selected, 6).toString();
                    String date = table2.getValueAt(selected, 7).toString();

                    Transactions t = new Transactions();
                    t.setVisible(true);
                    Transactions.addTransactionButton.setEnabled(false);

                    t.writeDataToTransactionPage(nameSurname, type, category, floatAmount, description, currency, date); 
                    t.jTextField1.setEnabled(false);


                }

            }
        });
        viewAllTransactionsButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                DatabaseManager.showAllTransactionsInTable(table2);
            }
        });
        ligthThemeItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                GenericClass<JComponent> g = new GenericClass<>();

                g.changeTheme("Light Theme",table, table2, jPanel1, jPanel3, jLabel1,  jLabel3, reportPanel, incomeLabel, expenseLabel, balanceLabel);

            }
        });
        darkThemeItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                GenericClass<JComponent> g = new GenericClass<>();

                g.changeTheme("Dark Theme", table, table2, jPanel1, jPanel3, jLabel3, reportPanel, incomeLabel, expenseLabel, balanceLabel);
            }
        });
        reportButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Admin.txtTable();  
            }
        });
        viewSpecificTransactionButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String result = JOptionPane.showInputDialog(null, "Please enter the Id of the user whose transactions you want to access", "Specific search", JOptionPane.QUESTION_MESSAGE);
                int idConversion = Integer.parseInt(result); 
                DatabaseManager.specificUserTransactionsForTable(idConversion, table2);

            }
        });

    }

    public void updateName(String nameSurname) {
        nameLabel.setText(nameSurname);

    }

    public static void txtTable() {


        SpinnerListModel model = (SpinnerListModel) jSpinner2.getModel(); 
        int sayi = model.getList().size(); 

        try {
            File file = new File("MonthlyReport.txt"); 
            BufferedWriter b = new BufferedWriter(new FileWriter(file));
             String system="%-20s%-20s%-20s%-20s%n"; 

      b.write(String.format(system, "Month","Income","Expense","Balance")); 
    
            for (int i = 0; i < sayi; i++) { 
                  int no=i+1;
                String month = model.getList().get(i).toString();
                String income = String.valueOf(DatabaseManager.incomeCalculation(no));
                String expense =  String.valueOf(DatabaseManager.expensesCalculation(no));
                String balance = String.valueOf(DatabaseManager.balanceCalculation(no));


                  b.write(String.format(system, month,income,expense,balance));  
            }
            b.close();
            JOptionPane.showMessageDialog(null, "The successful report has been prepared. You can access it as  MonthlyReport.txt","Information",JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            System.out.println(e.getMessage());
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

        jLabel1 = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        addAccountantButton = new javax.swing.JButton();
        deleteAccountantButton = new javax.swing.JButton();
        editAccountantButton = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        addTransactionButton = new javax.swing.JButton();
        editTransactionButton = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jScrollPane3 = new javax.swing.JScrollPane();
        table2 = new javax.swing.JTable();
        viewSpecificTransactionButton = new javax.swing.JButton();
        deleteTransactionButton = new javax.swing.JButton();
        viewAllTransactionsButton = new javax.swing.JButton();
        reportPanel = new javax.swing.JPanel();
        jSpinner2 = new javax.swing.JSpinner();
        viewGraphButton = new javax.swing.JButton();
        l1 = new javax.swing.JLabel();
        l2 = new javax.swing.JLabel();
        l3 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        reportButton = new javax.swing.JButton();
        incomeLabel = new javax.swing.JLabel();
        expenseLabel = new javax.swing.JLabel();
        balanceLabel = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        themeMenu = new javax.swing.JMenu();
        ligthThemeItem = new javax.swing.JMenuItem();
        darkThemeItem = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        exitItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Imprint MT Shadow", 2, 18)); // NOI18N
        jLabel1.setText("WELCOME");

        nameLabel.setFont(new java.awt.Font("Imprint MT Shadow", 2, 14)); // NOI18N
        nameLabel.setText("jLabel2");

        jLabel4.setText("id");

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "nameSurname", "phone", "mail", "password", "role"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(table);

        addAccountantButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon2.jpg"))); // NOI18N
        addAccountantButton.setText("Add Accountant");

        deleteAccountantButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon3.png"))); // NOI18N
        deleteAccountantButton.setText("Delete Accountant");

        editAccountantButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon4.png"))); // NOI18N
        editAccountantButton.setText("Edit Accountant");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(124, 124, 124)
                .addComponent(addAccountantButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 209, Short.MAX_VALUE)
                .addComponent(deleteAccountantButton)
                .addGap(209, 209, 209)
                .addComponent(editAccountantButton)
                .addGap(156, 156, 156))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addAccountantButton)
                    .addComponent(deleteAccountantButton)
                    .addComponent(editAccountantButton))
                .addContainerGap())
        );

        jTabbedPane1.addTab("User Management", jPanel1);

        addTransactionButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon2.jpg"))); // NOI18N
        addTransactionButton.setText("Add Transaction");
        addTransactionButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addTransactionButtonActionPerformed(evt);
            }
        });

        editTransactionButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon4.png"))); // NOI18N
        editTransactionButton.setText("Edit Transaciton");
        editTransactionButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editTransactionButtonActionPerformed(evt);
            }
        });

        table2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "nameSurname", "type", "category", "amount", "description", "currency", "date", "userId"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane3.setViewportView(table2);

        jScrollPane4.setViewportView(jScrollPane3);

        viewSpecificTransactionButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon1.png"))); // NOI18N
        viewSpecificTransactionButton.setText("View Only The Transactions  Of A Specific User");

        deleteTransactionButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon3.png"))); // NOI18N
        deleteTransactionButton.setText("Delete Transaction");

        viewAllTransactionsButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/buttonicon1.png"))); // NOI18N
        viewAllTransactionsButton.setText("View All Transacitons");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane4)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(addTransactionButton)
                        .addGap(49, 49, 49)
                        .addComponent(deleteTransactionButton)
                        .addGap(61, 61, 61)
                        .addComponent(editTransactionButton)
                        .addGap(49, 49, 49)
                        .addComponent(viewSpecificTransactionButton)
                        .addGap(41, 41, 41)
                        .addComponent(viewAllTransactionsButton)
                        .addGap(0, 4, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addTransactionButton)
                    .addComponent(editTransactionButton)
                    .addComponent(viewSpecificTransactionButton)
                    .addComponent(viewAllTransactionsButton)
                    .addComponent(deleteTransactionButton))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Transactions", jPanel3);

        jSpinner2.setModel(new javax.swing.SpinnerListModel(new String[] {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"}));

        viewGraphButton.setText("View Income/Expense/Balance Graph ");
        viewGraphButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viewGraphButtonActionPerformed(evt);
            }
        });

        l1.setForeground(new java.awt.Color(255, 0, 51));
        l1.setText("Income:");

        l2.setForeground(new java.awt.Color(51, 51, 255));
        l2.setText("Expense:");

        l3.setForeground(new java.awt.Color(255, 102, 102));
        l3.setText("Balance:");

        jLabel3.setFont(new java.awt.Font("Imprint MT Shadow", 0, 18)); // NOI18N
        jLabel3.setText("INCOME/EXPENSE GRAPH");

        reportButton.setText("Download monthly report");

        incomeLabel.setText("jLabel5");

        expenseLabel.setText("jLabel6");

        balanceLabel.setText("jLabel7");

        javax.swing.GroupLayout reportPanelLayout = new javax.swing.GroupLayout(reportPanel);
        reportPanel.setLayout(reportPanelLayout);
        reportPanelLayout.setHorizontalGroup(
            reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, reportPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewGraphButton)
                    .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(reportPanelLayout.createSequentialGroup()
                        .addGroup(reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(l2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(l1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(32, 32, 32)
                        .addGroup(reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(expenseLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(incomeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(reportPanelLayout.createSequentialGroup()
                        .addComponent(l3)
                        .addGap(27, 27, 27)
                        .addComponent(balanceLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(86, 86, 86))
            .addGroup(reportPanelLayout.createSequentialGroup()
                .addGroup(reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(reportPanelLayout.createSequentialGroup()
                        .addGap(287, 287, 287)
                        .addComponent(reportButton))
                    .addGroup(reportPanelLayout.createSequentialGroup()
                        .addGap(199, 199, 199)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 317, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(612, Short.MAX_VALUE))
        );
        reportPanelLayout.setVerticalGroup(
            reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(reportPanelLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel3)
                .addGap(31, 31, 31)
                .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(viewGraphButton)
                .addGap(18, 18, 18)
                .addGroup(reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l1)
                    .addComponent(incomeLabel))
                .addGap(36, 36, 36)
                .addGroup(reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l2)
                    .addComponent(expenseLabel))
                .addGap(31, 31, 31)
                .addGroup(reportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l3)
                    .addComponent(balanceLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 165, Short.MAX_VALUE)
                .addComponent(reportButton)
                .addGap(35, 35, 35))
        );

        jTabbedPane1.addTab("Report", reportPanel);

        themeMenu.setText("Options");

        ligthThemeItem.setText("Light Theme");
        ligthThemeItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ligthThemeItemActionPerformed(evt);
            }
        });
        themeMenu.add(ligthThemeItem);

        darkThemeItem.setText("Dark  Theme");
        themeMenu.add(darkThemeItem);
        themeMenu.add(jSeparator1);

        exitItem.setText("Exit");
        themeMenu.add(exitItem);

        jMenuBar1.add(themeMenu);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(97, 97, 97)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(65, 65, 65)
                        .addComponent(nameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(83, 83, 83)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1128, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(nameLabel))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel4)))
                .addGap(18, 18, 18)
                .addComponent(jTabbedPane1)
                .addGap(37, 37, 37))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void viewGraphButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viewGraphButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_viewGraphButtonActionPerformed

    private void ligthThemeItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ligthThemeItemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ligthThemeItemActionPerformed

    private void addTransactionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addTransactionButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_addTransactionButtonActionPerformed

    private void editTransactionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editTransactionButtonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_editTransactionButtonActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

//        System.out.println(gelirHesabi());
//       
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
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Admin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Admin().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addAccountantButton;
    private javax.swing.JButton addTransactionButton;
    public static javax.swing.JLabel balanceLabel;
    private javax.swing.JMenuItem darkThemeItem;
    private javax.swing.JButton deleteAccountantButton;
    private javax.swing.JButton deleteTransactionButton;
    private javax.swing.JButton editAccountantButton;
    private javax.swing.JButton editTransactionButton;
    private javax.swing.JMenuItem exitItem;
    public static javax.swing.JLabel expenseLabel;
    public static javax.swing.JLabel incomeLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    public static javax.swing.JSpinner jSpinner2;
    private javax.swing.JTabbedPane jTabbedPane1;
    public static javax.swing.JLabel l1;
    public static javax.swing.JLabel l2;
    public static javax.swing.JLabel l3;
    private javax.swing.JMenuItem ligthThemeItem;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JButton reportButton;
    private javax.swing.JPanel reportPanel;
    public static javax.swing.JTable table;
    public static javax.swing.JTable table2;
    private javax.swing.JMenu themeMenu;
    private javax.swing.JButton viewAllTransactionsButton;
    private javax.swing.JButton viewGraphButton;
    private javax.swing.JButton viewSpecificTransactionButton;
    // End of variables declaration//GEN-END:variables
}
