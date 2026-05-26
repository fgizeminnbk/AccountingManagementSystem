/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package project;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import static project.Admin.table;

/**
 *
 * @author 
 */
public class AddUserFrame extends JFrame {
//private DefaultTableModel table;

    /**
     * Creates new form AddUserFrame
     */
    public AddUserFrame() {

        initComponents();
        p.setBackground(Color.LIGHT_GRAY);

        lightThemeButton.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, KeyEvent.CTRL_DOWN_MASK));

        darkThemeButton.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_K, KeyEvent.CTRL_DOWN_MASK));

        lightThemeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

 GenericClass<JComponent> g=new GenericClass<>(); 
        
 g.changeTheme("Light Theme",jLabel1,jLabel3,jLabel2,jLabel4,jLabel5,jLabel6,jLabel7,jLabel8,p,jCheckBox2,jCheckBox3);
            

            }
        });
        darkThemeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

GenericClass<JComponent> g=new GenericClass<>(); 
        
 g.changeTheme("Dark Theme",jLabel1,jLabel3,jLabel2,jLabel4,jLabel5,jLabel6,jLabel7,jLabel8,p,jCheckBox2,jCheckBox3);
            

            }
        });
        exitButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
             dispose(); 
            }
        });


        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        addRecordButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try{
                String regexPassword = "^[A-ZÇĞİÖŞÜ](?=.*[a-zçğıöşü])(?=.*[@*._])(?=.*[0-9])[A-Za-zÇĞİÖŞÜçğıöşü0-9@*._]{7,}$"; 

                Pattern p1 = Pattern.compile(regexPassword); 
                Matcher m1 = p1.matcher(passwordText.getText()); 
                String regexPhone = "0[5][0-9]{2} [0-9]{3} [0-9]{4}$"; 
                Pattern p2 = Pattern.compile(regexPhone); 
                Matcher m2 = p2.matcher(phoneText.getText()); 
                String regexMail = "^[a-zA-ZÇĞİÖŞÜçğıöşü._+-]+@[a-zA-ZÇĞİÖŞÜçğıöşü0-9.-]+\\.[a-zA-ZÇĞİÖŞÜçğıöşü]{2,}$";  
                Pattern p3 = Pattern.compile(regexMail); 
                Matcher m3 = p3.matcher(mailText.getText()); 
                String regexNameSurname="^([A-ZÇĞİÖŞÜ][a-zçğıöşü]+\\s)+[A-ZÇĞİÖŞÜ][a-zçğıöşü]+$"; 
                Pattern p4=Pattern.compile(regexNameSurname );
               Matcher m4=p4.matcher(nameSurnameText.getText()); 
               if(!m4.matches()){
       JOptionPane.showMessageDialog(null, "First and last name must start with a capital letter and there must be a space between them.", "Error",JOptionPane.ERROR_MESSAGE);
  
                   
               }

                if (!m1.matches()) { 
                    
                    
                    JOptionPane.showMessageDialog(null,"Warning!Password must be at least 8 characters,start with a uppercase letter, and include at least one lowercase letter,one special character,and one digit! ", "Error",JOptionPane.ERROR_MESSAGE);
                }
                if (!m2.matches()) { 
                    JOptionPane.showMessageDialog(null, "Invalid number!The number must start with 0 and follow the 05xxx xxx xxxx format.", "Error",JOptionPane.ERROR_MESSAGE);

                }

                if (!m3.matches()) { 
                    JOptionPane.showMessageDialog(null, "The mail address must contain @ and a domain name(e.g., .com). It cannot start with @ and no spaces are allowedin the email address!"  , "Error",JOptionPane.ERROR_MESSAGE);

                }
               
                if (!jCheckBox2.isSelected() && !jCheckBox3.isSelected()) { 

                    JOptionPane.showMessageDialog(null, "Warning! A contact method must be selected.", "Error",JOptionPane.ERROR_MESSAGE);

                } else if (m1.matches() && m2.matches() && m3.matches() && m4.matches() && (jCheckBox2.isSelected() || jCheckBox3.isSelected())) { 
                    String nameSurname = nameSurnameText.getText(); 
                    String phone = phoneText.getText();
                    String mail = mailText.getText();
                    String password = passwordText.getText();
                    String role = jComboBox1.getSelectedItem().toString();
                    try{
                    new DatabaseManager().insertUserData(nameSurname, phone, mail, password, role); 
//                  
                    dispose();
                    new DatabaseManager().showUserDataInTable(Admin.table); 
                JOptionPane.showMessageDialog(null, "Registiration successful","Information",JOptionPane.INFORMATION_MESSAGE);

                        

               }catch(Exception dbe){
                        System.out.println("Database record error:"+dbe.getMessage()); 
                JOptionPane.showMessageDialog(null, "An unexpected error occurred","Error",JOptionPane.ERROR_MESSAGE); 
   
                            
                }
            }
                
        }catch(Exception e2){
                    System.out.println("An error occured:" +e2.getMessage()); 
              JOptionPane.showMessageDialog(null, "An unexpected error occurred","Error",JOptionPane.ERROR_MESSAGE); 

                    }
            }
        });
        updateRecordButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
//               

                DatabaseManager.updateUserInformation(Admin.userId, nameSurnameText.getText(), phoneText.getText(), mailText.getText(), passwordText.getText(), jComboBox1.getSelectedItem().toString()); 

                DatabaseManager.showUserDataInTable(table); 
  JOptionPane.showMessageDialog(null, "User update successful","Information",JOptionPane.INFORMATION_MESSAGE);
            }

        });

    }



    public void writingDataOnTheForm(String nameSurname, String phone, String mail, String password, String role) {

        nameSurnameText.setText(nameSurname); 
        phoneText.setText(phone);
        mailText.setText(mail);
        passwordText.setText(password);
       
    }




    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        p = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        nameSurnameText = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        phoneText = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        mailText = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        addRecordButton = new javax.swing.JButton();
        updateRecordButton = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        passwordText = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jCheckBox3 = new javax.swing.JCheckBox();
        jCheckBox2 = new javax.swing.JCheckBox();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        lightThemeButton = new javax.swing.JMenuItem();
        darkThemeButton = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        exitButton = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Imprint MT Shadow", 2, 18)); // NOI18N
        jLabel1.setText("Add Accountant");

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/project/images/addUserimage.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        jLabel3.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        jLabel3.setText("Name Surname");

        jLabel4.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        jLabel4.setText("Phone number");

        jLabel5.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        jLabel5.setText("E mail");

        jLabel6.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        jLabel6.setText("Role");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Accountant", "Admin" }));

        addRecordButton.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        addRecordButton.setText("Add new record");

        updateRecordButton.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        updateRecordButton.setText("Complete the update");

        jLabel7.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        jLabel7.setText("Password");

        jLabel8.setFont(new java.awt.Font("Imprint MT Shadow", 2, 12)); // NOI18N
        jLabel8.setText("Please select your preffered method(s) of communication");

        jCheckBox3.setText("Mail");

        jCheckBox2.setText("SMS");

        javax.swing.GroupLayout pLayout = new javax.swing.GroupLayout(p);
        p.setLayout(pLayout);
        pLayout.setHorizontalGroup(
            pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pLayout.createSequentialGroup()
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pLayout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(jCheckBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(updateRecordButton)
                        .addGroup(pLayout.createSequentialGroup()
                            .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(pLayout.createSequentialGroup()
                                    .addGap(49, 49, 49)
                                    .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(pLayout.createSequentialGroup()
                                    .addGap(23, 23, 23)
                                    .addComponent(addRecordButton)))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(passwordText, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(nameSurnameText, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(phoneText, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(mailText, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(pLayout.createSequentialGroup()
                                    .addGap(12, 12, 12)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(pLayout.createSequentialGroup()
                                    .addGap(10, 10, 10)
                                    .addComponent(jCheckBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(pLayout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pLayout.createSequentialGroup()
                            .addGap(91, 91, 91)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pLayout.setVerticalGroup(
            pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(nameSurnameText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(phoneText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(mailText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(passwordText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jCheckBox3)
                    .addComponent(jCheckBox2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addRecordButton)
                    .addComponent(updateRecordButton))
                .addGap(8, 8, 8))
        );

        jMenu1.setText("Options");

        lightThemeButton.setText("Light Theme");
        jMenu1.add(lightThemeButton);

        darkThemeButton.setText("Dark Theme");
        jMenu1.add(darkThemeButton);
        jMenu1.add(jSeparator1);

        exitButton.setText("Exit");
        jMenu1.add(exitButton);

        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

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
            java.util.logging.Logger.getLogger(AddUserFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddUserFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddUserFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddUserFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddUserFrame().setVisible(true);

            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JButton addRecordButton;
    private javax.swing.JMenuItem darkThemeButton;
    private javax.swing.JMenuItem exitButton;
    public static javax.swing.JCheckBox jCheckBox2;
    public static javax.swing.JCheckBox jCheckBox3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    public static javax.swing.JLabel jLabel8;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JMenuItem lightThemeButton;
    private javax.swing.JTextField mailText;
    private javax.swing.JTextField nameSurnameText;
    private javax.swing.JPanel p;
    private javax.swing.JTextField passwordText;
    private javax.swing.JTextField phoneText;
    public static javax.swing.JButton updateRecordButton;
    // End of variables declaration//GEN-END:variables
}
