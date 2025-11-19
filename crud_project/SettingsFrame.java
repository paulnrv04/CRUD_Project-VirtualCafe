/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crud_project;

import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;


public class SettingsFrame extends javax.swing.JFrame {
    private Connection conn;
    private static int userId;
    private String newPassword;

    public SettingsFrame(int user_id) {
        this.userId = user_id;
        conn = DatabaseConnection.connect();
        initComponents();
        setCustomerInfo();
    }
    
    private void setCustomerInfo(){
        try {
            String query = "SELECT first_name, last_name, username, password, contact_num, shipping_address, question FROM login_tbl WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    String username = rs.getString("username");
                    String password = rs.getString("password");
                    String contactNum = rs.getString("contact_num");
                    String address = rs.getString("shipping_address");
                    String question = rs.getString("question");

                    txtFirstName.setText(firstName); txtFirstName1.setText(firstName);
                    txtLastName.setText(lastName); txtLastName1.setText(lastName);
                    txtUsername.setText(username); txtUsername1.setText(username);
                    txtPassword1.setText(password); txtPassword3.setText(password);
                    txtPassword2.setText(password); txtPassword4.setText(password);
                    txtContactNum.setText(contactNum); txtContactNum1.setText(contactNum);
                    txtAddress.setText(address); txtAddress1.setText(address);
                    lbl2FAQuestion.setText(question);
                } else {
                    JOptionPane.showMessageDialog(this, "User not found in the database.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while fetching the user details.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        btnHome = new javax.swing.JButton();
        btnSettings = new javax.swing.JButton();
        btnLogOut = new javax.swing.JButton();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        pnlSettings = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        btnUpdateInfo = new javax.swing.JButton();
        btnDeleteAcc = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtFirstName = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtLastName = new javax.swing.JTextField();
        txtUsername = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtContactNum = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        txtAddress = new javax.swing.JTextField();
        txtPassword1 = new javax.swing.JPasswordField();
        txtPassword2 = new javax.swing.JPasswordField();
        jPanel2 = new javax.swing.JPanel();
        txtContactNum1 = new javax.swing.JTextField();
        txtPassword3 = new javax.swing.JPasswordField();
        txtPassword4 = new javax.swing.JPasswordField();
        jLabel12 = new javax.swing.JLabel();
        txtFirstName1 = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtLastName1 = new javax.swing.JTextField();
        txtUsername1 = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        txtAddress1 = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        btnChange = new javax.swing.JButton();
        btnSubmitUpdate = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        lblUsername3 = new javax.swing.JLabel();
        txtChangeUsername = new javax.swing.JTextField();
        txtChangePassword1 = new javax.swing.JPasswordField();
        btnGoBack = new javax.swing.JButton();
        jLabel20 = new javax.swing.JLabel();
        lblPassword5 = new javax.swing.JLabel();
        lblFirstName2 = new javax.swing.JLabel();
        txtChangeLastName = new javax.swing.JTextField();
        txtChangeFirstName = new javax.swing.JTextField();
        lblLastName2 = new javax.swing.JLabel();
        btnChangePass = new javax.swing.JButton();
        lblPassword7 = new javax.swing.JLabel();
        txtChangePassword3 = new javax.swing.JPasswordField();
        lblPassword8 = new javax.swing.JLabel();
        txtChangePassword2 = new javax.swing.JPasswordField();
        jPanel4 = new javax.swing.JPanel();
        lblForgotMessage = new javax.swing.JLabel();
        lbl2FAQuestion = new javax.swing.JLabel();
        lblFirstName3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt2Factor = new javax.swing.JTextField();
        btnTwoFactor = new javax.swing.JButton();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(199, 174, 118));
        jPanel1.setForeground(new java.awt.Color(51, 51, 0));
        jPanel1.setPreferredSize(new java.awt.Dimension(133, 600));

        btnHome.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnHome.setForeground(new java.awt.Color(51, 51, 51));
        btnHome.setText("Home");
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeActionPerformed(evt);
            }
        });

        btnSettings.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnSettings.setForeground(new java.awt.Color(51, 51, 51));
        btnSettings.setText("Settings");
        btnSettings.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSettingsActionPerformed(evt);
            }
        });

        btnLogOut.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnLogOut.setForeground(new java.awt.Color(51, 51, 51));
        btnLogOut.setText("Log Out");
        btnLogOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogOutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnHome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSettings, javax.swing.GroupLayout.DEFAULT_SIZE, 121, Short.MAX_VALUE)
                    .addComponent(btnLogOut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addComponent(btnHome, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 416, Short.MAX_VALUE)
                .addComponent(btnLogOut, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSettings, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 700));

        jLabel13.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel13.setText("! Customer Info");

        btnUpdateInfo.setBackground(new java.awt.Color(199, 174, 118));
        btnUpdateInfo.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnUpdateInfo.setText("Update Info");
        btnUpdateInfo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateInfoActionPerformed(evt);
            }
        });

        btnDeleteAcc.setBackground(new java.awt.Color(199, 174, 118));
        btnDeleteAcc.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnDeleteAcc.setText("Delete Account");
        btnDeleteAcc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteAccActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel2.setText(" First Name");

        jLabel8.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel8.setText(" Username");

        txtFirstName.setEditable(false);
        txtFirstName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel7.setText(" Last Name");

        txtLastName.setEditable(false);
        txtLastName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtUsername.setEditable(false);
        txtUsername.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel9.setText(" Password");

        jLabel10.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel10.setText(" Confirm Password");

        jLabel11.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel11.setText(" Contact Number");

        txtContactNum.setEditable(false);
        txtContactNum.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel25.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel25.setText(" Shipping Address");

        txtAddress.setEditable(false);
        txtAddress.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtPassword1.setEditable(false);
        txtPassword1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtPassword2.setEditable(false);
        txtPassword2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        javax.swing.GroupLayout pnlSettingsLayout = new javax.swing.GroupLayout(pnlSettings);
        pnlSettings.setLayout(pnlSettingsLayout);
        pnlSettingsLayout.setHorizontalGroup(
            pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSettingsLayout.createSequentialGroup()
                .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnlSettingsLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlSettingsLayout.createSequentialGroup()
                                .addComponent(btnUpdateInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnDeleteAcc, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(pnlSettingsLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(pnlSettingsLayout.createSequentialGroup()
                                    .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                        .addComponent(txtPassword1))
                                    .addGap(40, 40, 40)
                                    .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                        .addComponent(txtPassword2)))
                                .addComponent(txtUsername)
                                .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtContactNum)
                                .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtAddress)
                                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(pnlSettingsLayout.createSequentialGroup()
                                .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                    .addComponent(txtFirstName))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(15, 15, 15)))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlSettingsLayout.setVerticalGroup(
            pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSettingsLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel13)
                .addGap(50, 50, 50)
                .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlSettingsLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(txtFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSettingsLayout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(18, 18, 18)
                        .addComponent(txtLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlSettingsLayout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addGap(18, 18, 18)
                        .addComponent(txtPassword2))
                    .addGroup(pnlSettingsLayout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(18, 18, 18)
                        .addComponent(txtPassword1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtContactNum, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel25)
                .addGap(18, 18, 18)
                .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 108, Short.MAX_VALUE)
                .addGroup(pnlSettingsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUpdateInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteAcc, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Settings", pnlSettings);

        txtContactNum1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtPassword3.setEditable(false);
        txtPassword3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtPassword4.setEditable(false);
        txtPassword4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel12.setText(" Username");

        txtFirstName1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel14.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel14.setText(" Last Name");

        txtLastName1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtUsername1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel15.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel15.setText(" Password");

        txtAddress1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel16.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel16.setText("! Update Info");

        jLabel17.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel17.setText(" Confirm Password");

        jLabel26.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel26.setText(" Shipping Address");

        btnChange.setBackground(new java.awt.Color(199, 174, 118));
        btnChange.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnChange.setText("Change Pass");
        btnChange.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChangeActionPerformed(evt);
            }
        });

        btnSubmitUpdate.setBackground(new java.awt.Color(199, 174, 118));
        btnSubmitUpdate.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnSubmitUpdate.setText("Proceed to Next");
        btnSubmitUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitUpdateActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel18.setText(" Contact Number");

        jLabel3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel3.setText(" First Name");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(btnChange, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSubmitUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                        .addComponent(txtPassword4))
                                    .addGap(40, 40, 40)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel17, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                        .addComponent(txtPassword3)))
                                .addComponent(txtUsername1)
                                .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtContactNum1)
                                .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtAddress1)
                                .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                                    .addComponent(txtFirstName1))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtLastName1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(15, 15, 15)))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel16)
                .addGap(50, 50, 50)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(txtFirstName1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(18, 18, 18)
                        .addComponent(txtLastName1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel12)
                .addGap(18, 18, 18)
                .addComponent(txtUsername1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addGap(18, 18, 18)
                        .addComponent(txtPassword3))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel15)
                        .addGap(18, 18, 18)
                        .addComponent(txtPassword4, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtContactNum1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel26)
                .addGap(18, 18, 18)
                .addComponent(txtAddress1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 108, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnChange, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSubmitUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Update Info", jPanel2);

        lblUsername3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblUsername3.setText(" Enter Username");

        txtChangeUsername.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtChangePassword1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        btnGoBack.setBackground(new java.awt.Color(199, 174, 118));
        btnGoBack.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnGoBack.setText("Go Back");
        btnGoBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGoBackActionPerformed(evt);
            }
        });

        jLabel20.setBackground(new java.awt.Color(51, 51, 0));
        jLabel20.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(51, 51, 51));
        jLabel20.setText("! Change Pass");
        jLabel20.setAlignmentY(0.0F);
        jLabel20.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        lblPassword5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblPassword5.setText(" Enter Old Password");

        lblFirstName2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblFirstName2.setText(" Enter First Name");

        txtChangeLastName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txtChangeLastName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtChangeLastNameActionPerformed(evt);
            }
        });

        txtChangeFirstName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txtChangeFirstName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtChangeFirstNameActionPerformed(evt);
            }
        });

        lblLastName2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblLastName2.setText(" Enter Last Name");

        btnChangePass.setBackground(new java.awt.Color(199, 174, 118));
        btnChangePass.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnChangePass.setText("Proceed to Next");
        btnChangePass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChangePassActionPerformed(evt);
            }
        });

        lblPassword7.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblPassword7.setText(" Confirm New Password");

        txtChangePassword3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        lblPassword8.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblPassword8.setText(" Enter New Password");

        txtChangePassword2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txtChangePassword2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtChangePassword2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(btnGoBack, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnChangePass, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addContainerGap()
                            .addComponent(lblPassword5, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                            .addGap(40, 40, 40)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtChangeFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblUsername3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(lblFirstName2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(40, 40, 40)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtChangeLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblLastName2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addComponent(txtChangeUsername)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                    .addComponent(lblPassword8, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(40, 40, 40)
                                    .addComponent(lblPassword7, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(txtChangePassword2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(40, 40, 40)
                                    .addComponent(txtChangePassword3, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(txtChangePassword1)))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel20)
                .addGap(50, 50, 50)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFirstName2)
                    .addComponent(lblLastName2))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtChangeLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(txtChangeFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(1, 1, 1)))
                .addGap(18, 18, 18)
                .addComponent(lblUsername3)
                .addGap(18, 18, 18)
                .addComponent(txtChangeUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPassword5)
                .addGap(18, 18, 18)
                .addComponent(txtChangePassword1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPassword8)
                    .addComponent(lblPassword7))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtChangePassword3, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE)
                    .addComponent(txtChangePassword2, javax.swing.GroupLayout.DEFAULT_SIZE, 27, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnChangePass, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGoBack, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Change Password", jPanel3);

        lblForgotMessage.setText("     [ i ] type answer exactly to avoid error in saving new password");

        lbl2FAQuestion.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lbl2FAQuestion.setText(" What's the name of your first pet?");

        lblFirstName3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblFirstName3.setText(" [ i ] Answer the question for Two-Factor Authentication");

        jLabel4.setBackground(new java.awt.Color(51, 51, 0));
        jLabel4.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("! Confirmation");
        jLabel4.setAlignmentY(0.0F);
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        txt2Factor.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt2Factor.setToolTipText("");

        btnTwoFactor.setBackground(new java.awt.Color(199, 174, 118));
        btnTwoFactor.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnTwoFactor.setText("Submit");
        btnTwoFactor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTwoFactorActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTwoFactor, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbl2FAQuestion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt2Factor)
                            .addComponent(lblFirstName3, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
                            .addComponent(lblForgotMessage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(15, 15, 15)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel4)
                .addGap(50, 50, 50)
                .addComponent(lblFirstName3)
                .addGap(18, 18, 18)
                .addComponent(lbl2FAQuestion)
                .addGap(18, 18, 18)
                .addComponent(txt2Factor, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblForgotMessage)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 310, Short.MAX_VALUE)
                .addComponent(btnTwoFactor, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("2 Factor", jPanel4);

        getContentPane().add(jTabbedPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, -40, 560, 740));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        if (userId == 11111){
            AdminServerFrame admin = new AdminServerFrame();
            admin.setVisible(true);
            this.dispose();
        } else {
            HomepageFrame home = new HomepageFrame(userId);
            home.setVisible(true);
            this.dispose();    
        }
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnSettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSettingsActionPerformed
        jTabbedPane2.setSelectedIndex(0);
    }//GEN-LAST:event_btnSettingsActionPerformed

    private void txtChangePassword2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtChangePassword2ActionPerformed

    }//GEN-LAST:event_txtChangePassword2ActionPerformed

    private void btnChangePassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChangePassActionPerformed
        String enteredFirstName = txtChangeFirstName.getText().trim();
        String enteredLastName = txtChangeLastName.getText().trim();
        String enteredUsername = txtChangeUsername.getText().trim();
        String currentPassword = new String(txtChangePassword1.getPassword()).trim();
        String newPassword = new String(txtChangePassword2.getPassword()).trim();
        String confirmPassword = new String(txtChangePassword3.getPassword()).trim();

        if (enteredFirstName.isEmpty() || enteredLastName.isEmpty() || enteredUsername.isEmpty() ||
            currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String query = "SELECT first_name, last_name, username, password FROM login_tbl WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    String dbFirstName = rs.getString("first_name");
                    String dbLastName = rs.getString("last_name");
                    String dbUsername = rs.getString("username");
                    String dbPassword = rs.getString("password");

                    if (!enteredFirstName.equals(dbFirstName) || !enteredLastName.equals(dbLastName) || 
                            !enteredUsername.equals(dbUsername) || !currentPassword.equals(dbPassword)) {
                        JOptionPane.showMessageDialog(this, "The provided details do not match your current account information.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (newPassword.equals(currentPassword)) {
                        JOptionPane.showMessageDialog(this, "New password cannot be the same as the current password.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (!newPassword.equals(confirmPassword)) {
                        JOptionPane.showMessageDialog(this, "New password and confirm password do not match.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (!newPassword.matches(".*[A-Z].*") || !newPassword.matches(".*\\d.*")) {
                        JOptionPane.showMessageDialog(this, "Password must contain at least one uppercase letter and one number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        txtPassword1.setText("");
                        return;
                    }

                    int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to change your password?", "Confirm Update",
                        JOptionPane.YES_NO_OPTION);
                    if (confirm != JOptionPane.YES_OPTION) {
                        return;
                    }

                    this.newPassword = newPassword;
                    jTabbedPane2.setSelectedIndex(3);
                } else {
                    JOptionPane.showMessageDialog(this, "User not found. Please contact support.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while updating the password.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnChangePassActionPerformed

    private void txtChangeFirstNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtChangeFirstNameActionPerformed

    }//GEN-LAST:event_txtChangeFirstNameActionPerformed

    private void txtChangeLastNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtChangeLastNameActionPerformed

    }//GEN-LAST:event_txtChangeLastNameActionPerformed

    private void btnGoBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGoBackActionPerformed
        jTabbedPane2.setSelectedIndex(1);
    }//GEN-LAST:event_btnGoBackActionPerformed

    private void btnDeleteAccActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteAccActionPerformed
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete your account?", "Confirmation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            String password = JOptionPane.showInputDialog(this,
                "Please enter your password:", "Password Required",
                JOptionPane.PLAIN_MESSAGE
            );

            if (password != null && !password.isEmpty()) {
                try {
                    String validateQuery = "SELECT user_id FROM login_tbl WHERE user_id = ? AND password = ?";
                    try (PreparedStatement pstmt = conn.prepareStatement(validateQuery)) {
                        pstmt.setInt(1, userId);
                        pstmt.setString(2, password);
                        ResultSet rs = pstmt.executeQuery();
                        
                        if (rs.next()) {
                            String deleteCartQuery = "DELETE FROM cart_payment WHERE user_id = ?";
                            try (PreparedStatement deleteCartStmt = conn.prepareStatement(deleteCartQuery)) {
                                deleteCartStmt.setInt(1, userId);
                                deleteCartStmt.executeUpdate();
                            }

                            String deleteLoginQuery = "DELETE FROM login_tbl WHERE user_id = ?";
                            try (PreparedStatement deleteLoginStmt = conn.prepareStatement(deleteLoginQuery)) {
                                deleteLoginStmt.setInt(1, userId);
                                deleteLoginStmt.executeUpdate();
                            }

                            JOptionPane.showMessageDialog(this,
                                "Account deleted successfully.", "Success",
                                JOptionPane.INFORMATION_MESSAGE
                            );

                            PortalPageFrame portal = new PortalPageFrame();
                            portal.setVisible(true);
                            this.dispose();
                        } else {
                            JOptionPane.showMessageDialog(this, "Invalid password. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this,"Operation canceled. Password is required to delete the account.", "Canceled", JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDeleteAccActionPerformed

    private void btnUpdateInfoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateInfoActionPerformed
        jTabbedPane2.setSelectedIndex(1);
    }//GEN-LAST:event_btnUpdateInfoActionPerformed
    
    private void btnTwoFactorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTwoFactorActionPerformed
        String answer = txt2Factor.getText().trim();

        if (answer.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
                    
        String updateQuery = "UPDATE login_tbl SET password = ? WHERE user_id = ? AND answer = ?";
        try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
            updateStmt.setString(1, newPassword);
            updateStmt.setInt(2, userId);
            updateStmt.setString(3, answer);

            int rowsAffected = updateStmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Password updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                setCustomerInfo();
                jTabbedPane2.setSelectedIndex(0);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update the password. Please ensure your Two-Factor code is correct.", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
            txtChangeFirstName.setText(""); txtChangeLastName.setText("");
            txtChangePassword1.setText(""); txtChangePassword2.setText("");
            txtChangePassword3.setText(""); txt2Factor.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnTwoFactorActionPerformed

    private void btnLogOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogOutActionPerformed
        PortalPageFrame portal = new PortalPageFrame();
        portal.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogOutActionPerformed

    private void btnChangeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChangeActionPerformed
        jTabbedPane2.setSelectedIndex(2);
    }//GEN-LAST:event_btnChangeActionPerformed

    private void btnSubmitUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitUpdateActionPerformed
        String query = "SELECT first_name, last_name, username, password, contact_num, shipping_address FROM login_tbl WHERE user_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String currFirstName = rs.getString("first_name");
                String currLastName = rs.getString("last_name");
                String currUsername = rs.getString("username");
                String currPassword = rs.getString("password");
                String currContactNum = rs.getString("contact_num");
                String currAddress = rs.getString("shipping_address");

                String newFirstName = txtFirstName1.getText().trim();
                String newLastName = txtLastName1.getText().trim();
                String newUsername = txtUsername1.getText().trim();
                String newContactNum = txtContactNum1.getText().trim();
                String newAddress = txtAddress1.getText().trim();

                txtPassword3.setEditable(false);
                txtPassword4.setEditable(false);

                if (newFirstName.isEmpty() || newLastName.isEmpty() || newUsername.isEmpty() || newContactNum.isEmpty() || newAddress.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (!newFirstName.matches("[A-Z][a-z]*")) {
                    JOptionPane.showMessageDialog(this, "First name must start with a capital letter.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    txtFirstName1.requestFocus();
                    return;
                }

                if (!newLastName.matches("[A-Z][a-z]*")) {
                    JOptionPane.showMessageDialog(this, "Last name must start with a capital letter.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    txtLastName1.requestFocus();
                    return;
                }
                
                String checkUsernameQuery = "SELECT COUNT(*) AS count FROM login_tbl WHERE username = ? AND user_id != ?";
                try (PreparedStatement checkStmt = conn.prepareStatement(checkUsernameQuery)) {
                    checkStmt.setString(1, newUsername);
                    checkStmt.setInt(2, userId);

                    ResultSet checkRs = checkStmt.executeQuery();
                    if (checkRs.next() && checkRs.getInt("count") > 0) {
                        JOptionPane.showMessageDialog(this, "Username is already taken. Please choose a different one.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        txtUsername1.requestFocus();
                        return;
                    }
                }

                if (newUsername.length() < 8) {
                    JOptionPane.showMessageDialog(this, "Username must be at least 8 characters long.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    txtUsername1.requestFocus();
                    return;
                }

                if (!newContactNum.matches("09\\d{9}")) {
                    JOptionPane.showMessageDialog(this, "Contact number must be 11 characters long and start with '09'.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    txtContactNum1.requestFocus();
                    return;
                }

                if (newFirstName.equals(currFirstName) && newLastName.equals(currLastName) && newUsername.equals(currUsername) && 
                        newContactNum.equals(currContactNum) && newAddress.equals(currAddress)) {
                    JOptionPane.showMessageDialog(this, "No changes detected. Please modify at least one field.", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to update your account information?", "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

                if (confirm == JOptionPane.YES_OPTION) {
                    String password = JOptionPane.showInputDialog( this,
                        "Please enter your password to confirm changes:", "Password Required",
                        JOptionPane.PLAIN_MESSAGE
                    );

                    if (password != null && !password.isEmpty()) {
                        if (password.equals(currPassword)) {
                            String updateQuery = "UPDATE login_tbl SET first_name = ?, last_name = ?, username = ?, contact_num = ?, shipping_address = ? WHERE user_id = ?";
                            try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                                updateStmt.setString(1, newFirstName);
                                updateStmt.setString(2, newLastName);
                                updateStmt.setString(3, newUsername);
                                updateStmt.setString(4, newContactNum);
                                updateStmt.setString(5, newAddress);
                                updateStmt.setInt(6, userId);

                                int rowsAffected = updateStmt.executeUpdate();
                                if (rowsAffected > 0) {
                                    JOptionPane.showMessageDialog(this, "Account updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                                    setCustomerInfo();
                                    jTabbedPane2.setSelectedIndex(0);
                                } else {
                                    JOptionPane.showMessageDialog(this, "Failed to update account.", "Error", JOptionPane.ERROR_MESSAGE);
                                }
                            }
                        } else {
                            JOptionPane.showMessageDialog(this, "Incorrect password. Update canceled.", "Authentication Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Operation canceled. Password is required to update the account.", "Canceled", JOptionPane.WARNING_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "User not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while fetching user data.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnSubmitUpdateActionPerformed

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
            java.util.logging.Logger.getLogger(SettingsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(SettingsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(SettingsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(SettingsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SettingsFrame(userId).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnChange;
    private javax.swing.JButton btnChangePass;
    private javax.swing.JButton btnDeleteAcc;
    private javax.swing.JButton btnGoBack;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogOut;
    private javax.swing.JButton btnSettings;
    private javax.swing.JButton btnSubmitUpdate;
    private javax.swing.JButton btnTwoFactor;
    private javax.swing.JButton btnUpdateInfo;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JLabel lbl2FAQuestion;
    private javax.swing.JLabel lblFirstName2;
    private javax.swing.JLabel lblFirstName3;
    private javax.swing.JLabel lblForgotMessage;
    private javax.swing.JLabel lblLastName2;
    private javax.swing.JLabel lblPassword5;
    private javax.swing.JLabel lblPassword7;
    private javax.swing.JLabel lblPassword8;
    private javax.swing.JLabel lblUsername3;
    private javax.swing.JPanel pnlSettings;
    private javax.swing.JTextField txt2Factor;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtAddress1;
    private javax.swing.JTextField txtChangeFirstName;
    private javax.swing.JTextField txtChangeLastName;
    private javax.swing.JPasswordField txtChangePassword1;
    private javax.swing.JPasswordField txtChangePassword2;
    private javax.swing.JPasswordField txtChangePassword3;
    private javax.swing.JTextField txtChangeUsername;
    private javax.swing.JTextField txtContactNum;
    private javax.swing.JTextField txtContactNum1;
    private javax.swing.JTextField txtFirstName;
    private javax.swing.JTextField txtFirstName1;
    private javax.swing.JTextField txtLastName;
    private javax.swing.JTextField txtLastName1;
    private javax.swing.JPasswordField txtPassword1;
    private javax.swing.JPasswordField txtPassword2;
    private javax.swing.JPasswordField txtPassword3;
    private javax.swing.JPasswordField txtPassword4;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JTextField txtUsername1;
    // End of variables declaration//GEN-END:variables
}
