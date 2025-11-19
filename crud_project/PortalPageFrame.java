/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crud_project;

import javax.swing.*;
import java.sql.*;

public class PortalPageFrame extends javax.swing.JFrame {
    private Connection conn;
    private String firstName, lastName, signUser, signPass, newPassword, contact_num, address;
    private int id = 0;

    public PortalPageFrame() {
        initComponents();
        conn = DatabaseConnection.connect();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        pnlLogIn = new javax.swing.JPanel();
        btnSignUp = new javax.swing.JButton();
        btnLogInSubmit = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        jLabel8 = new javax.swing.JLabel();
        btnForgotPass = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        pnlSignUp = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblContactNum = new javax.swing.JLabel();
        lblFirstName = new javax.swing.JLabel();
        txtContactNum = new javax.swing.JTextField();
        txtFirstName = new javax.swing.JTextField();
        lblPassword2 = new javax.swing.JLabel();
        lblUsername1 = new javax.swing.JLabel();
        txtPassword1 = new javax.swing.JPasswordField();
        btnSignUp2FA = new javax.swing.JButton();
        lblAddress = new javax.swing.JLabel();
        txtAddress = new javax.swing.JTextField();
        lblPassword1 = new javax.swing.JLabel();
        txtPassword2 = new javax.swing.JPasswordField();
        txtLastName = new javax.swing.JTextField();
        lblLastName = new javax.swing.JLabel();
        txtUsername1 = new javax.swing.JTextField();
        pnlForgotPass = new javax.swing.JPanel();
        txtForgotUsername = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        lblFirstName1 = new javax.swing.JLabel();
        txtForgotFirstName = new javax.swing.JTextField();
        lblPassword3 = new javax.swing.JLabel();
        lblUsername2 = new javax.swing.JLabel();
        txtForgotPassword1 = new javax.swing.JPasswordField();
        btnForgot2FA = new javax.swing.JButton();
        lblPassword4 = new javax.swing.JLabel();
        txtForgotPassword2 = new javax.swing.JPasswordField();
        txtForgotLastName = new javax.swing.JTextField();
        lblLastName1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        txt2Factor = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        lblFirstName2 = new javax.swing.JLabel();
        btn2FASignUp = new javax.swing.JButton();
        cmbQuestions = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        lblFirstName3 = new javax.swing.JLabel();
        lblForgotQuestion = new javax.swing.JLabel();
        lblForgotMessage = new javax.swing.JLabel();
        btn2FAForgot = new javax.swing.JButton();
        txt2Factor1 = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(199, 174, 118));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 133, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 700));

        btnSignUp.setBackground(new java.awt.Color(199, 174, 118));
        btnSignUp.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnSignUp.setText("Sign Up");
        btnSignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignUpActionPerformed(evt);
            }
        });

        btnLogInSubmit.setBackground(new java.awt.Color(199, 174, 118));
        btnLogInSubmit.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnLogInSubmit.setText("Submit");
        btnLogInSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogInSubmitActionPerformed(evt);
            }
        });

        jLabel1.setBackground(new java.awt.Color(51, 51, 0));
        jLabel1.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 51, 51));
        jLabel1.setText("! Log In");
        jLabel1.setAlignmentY(0.0F);
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        lblUsername.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblUsername.setText(" Enter Username");

        txtUsername.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        lblPassword.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblPassword.setText(" Enter Password");

        txtPassword.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txtPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPasswordActionPerformed(evt);
            }
        });

        jLabel8.setText("Haven't Registered Yet?");

        btnForgotPass.setBackground(new java.awt.Color(199, 174, 118));
        btnForgotPass.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnForgotPass.setText("Forgot Password");
        btnForgotPass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnForgotPassActionPerformed(evt);
            }
        });

        jLabel9.setText("Forgot Password?");

        javax.swing.GroupLayout pnlLogInLayout = new javax.swing.GroupLayout(pnlLogIn);
        pnlLogIn.setLayout(pnlLogInLayout);
        pnlLogInLayout.setHorizontalGroup(
            pnlLogInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLogInLayout.createSequentialGroup()
                .addGroup(pnlLogInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlLogInLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(pnlLogInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlLogInLayout.createSequentialGroup()
                                .addGap(15, 15, 15)
                                .addGroup(pnlLogInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 481, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 481, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 481, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 481, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(pnlLogInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(pnlLogInLayout.createSequentialGroup()
                                    .addGroup(pnlLogInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(btnForgotPass, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(btnSignUp, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnLogInSubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(pnlLogInLayout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jLabel8))
                    .addGroup(pnlLogInLayout.createSequentialGroup()
                        .addGap(53, 53, 53)
                        .addComponent(jLabel9)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        pnlLogInLayout.setVerticalGroup(
            pnlLogInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLogInLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addGap(50, 50, 50)
                .addComponent(lblUsername)
                .addGap(18, 18, 18)
                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPassword)
                .addGap(18, 18, 18)
                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addComponent(btnSignUp, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 257, Short.MAX_VALUE)
                .addGroup(pnlLogInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLogInSubmit, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnForgotPass, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addGap(13, 13, 13))
        );

        jTabbedPane1.addTab("Log In", pnlLogIn);

        jLabel3.setBackground(new java.awt.Color(51, 51, 0));
        jLabel3.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 51));
        jLabel3.setText("! Sign Up");
        jLabel3.setAlignmentY(0.0F);
        jLabel3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        lblContactNum.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblContactNum.setText(" Enter Contact Number");

        lblFirstName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblFirstName.setText(" Enter First Name");

        txtContactNum.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtFirstName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txtFirstName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFirstNameActionPerformed(evt);
            }
        });

        lblPassword2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblPassword2.setText(" Confirm Password");

        lblUsername1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblUsername1.setText(" Enter Username");

        txtPassword1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        btnSignUp2FA.setBackground(new java.awt.Color(199, 174, 118));
        btnSignUp2FA.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnSignUp2FA.setText("Proceed to Next");
        btnSignUp2FA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignUp2FAActionPerformed(evt);
            }
        });

        lblAddress.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblAddress.setText(" Enter Address");

        txtAddress.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        lblPassword1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblPassword1.setText(" Enter Password");

        txtPassword2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtLastName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        lblLastName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblLastName.setText(" Enter Last Name");

        txtUsername1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        javax.swing.GroupLayout pnlSignUpLayout = new javax.swing.GroupLayout(pnlSignUp);
        pnlSignUp.setLayout(pnlSignUpLayout);
        pnlSignUpLayout.setHorizontalGroup(
            pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSignUpLayout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnSignUp2FA, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(pnlSignUpLayout.createSequentialGroup()
                            .addGap(15, 15, 15)
                            .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblUsername1, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(pnlSignUpLayout.createSequentialGroup()
                                    .addComponent(lblFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(40, 40, 40)
                                    .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(lblLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtUsername1, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnlSignUpLayout.createSequentialGroup()
                                        .addComponent(lblPassword1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(40, 40, 40)
                                        .addComponent(lblPassword2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(lblContactNum, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnlSignUpLayout.createSequentialGroup()
                                        .addComponent(txtPassword1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(40, 40, 40)
                                        .addComponent(txtPassword2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(txtContactNum, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(15, 15, 15))))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        pnlSignUpLayout.setVerticalGroup(
            pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSignUpLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel3)
                .addGap(50, 50, 50)
                .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFirstName)
                    .addComponent(lblLastName))
                .addGap(18, 18, 18)
                .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblUsername1)
                .addGap(18, 18, 18)
                .addComponent(txtUsername1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPassword1)
                    .addComponent(lblPassword2))
                .addGap(18, 18, 18)
                .addGroup(pnlSignUpLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPassword1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPassword2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblContactNum)
                .addGap(18, 18, 18)
                .addComponent(txtContactNum, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblAddress)
                .addGap(18, 18, 18)
                .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 108, Short.MAX_VALUE)
                .addComponent(btnSignUp2FA, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        jTabbedPane1.addTab("Sign Up", pnlSignUp);

        txtForgotUsername.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel5.setBackground(new java.awt.Color(51, 51, 0));
        jLabel5.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 51));
        jLabel5.setText("! Forgot Pass");
        jLabel5.setAlignmentY(0.0F);
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        lblFirstName1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblFirstName1.setText(" Enter First Name");

        txtForgotFirstName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txtForgotFirstName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtForgotFirstNameActionPerformed(evt);
            }
        });

        lblPassword3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblPassword3.setText(" Confirm New Password");

        lblUsername2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblUsername2.setText(" Enter Username");

        txtForgotPassword1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txtForgotPassword1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtForgotPassword1ActionPerformed(evt);
            }
        });

        btnForgot2FA.setBackground(new java.awt.Color(199, 174, 118));
        btnForgot2FA.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnForgot2FA.setText("Proceed to Next");
        btnForgot2FA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnForgot2FAActionPerformed(evt);
            }
        });

        lblPassword4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblPassword4.setText(" Enter New Password");

        txtForgotPassword2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtForgotLastName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        lblLastName1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblLastName1.setText(" Enter Last Name");

        javax.swing.GroupLayout pnlForgotPassLayout = new javax.swing.GroupLayout(pnlForgotPass);
        pnlForgotPass.setLayout(pnlForgotPassLayout);
        pnlForgotPassLayout.setHorizontalGroup(
            pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlForgotPassLayout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlForgotPassLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtForgotFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblUsername2, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(pnlForgotPassLayout.createSequentialGroup()
                                .addComponent(lblFirstName1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addGroup(pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtForgotLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblLastName1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(txtForgotUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(pnlForgotPassLayout.createSequentialGroup()
                                    .addComponent(lblPassword4, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(40, 40, 40)
                                    .addComponent(lblPassword3, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(pnlForgotPassLayout.createSequentialGroup()
                                .addComponent(txtForgotPassword1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)
                                .addComponent(txtForgotPassword2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(btnForgot2FA, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        pnlForgotPassLayout.setVerticalGroup(
            pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlForgotPassLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel5)
                .addGap(50, 50, 50)
                .addGroup(pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFirstName1)
                    .addComponent(lblLastName1))
                .addGap(18, 18, 18)
                .addGroup(pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtForgotFirstName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtForgotLastName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(lblUsername2)
                .addGap(18, 18, 18)
                .addComponent(txtForgotUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPassword4)
                    .addComponent(lblPassword3))
                .addGap(18, 18, 18)
                .addGroup(pnlForgotPassLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtForgotPassword1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtForgotPassword2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 276, Short.MAX_VALUE)
                .addComponent(btnForgot2FA, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        jTabbedPane1.addTab("Forgot Password", pnlForgotPass);

        txt2Factor.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt2Factor.setToolTipText("");

        jLabel4.setBackground(new java.awt.Color(51, 51, 0));
        jLabel4.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("! Confirmation");
        jLabel4.setAlignmentY(0.0F);
        jLabel4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        lblFirstName2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblFirstName2.setText(" [ i ] Answer the question for Two-Factor Authentication");

        btn2FASignUp.setBackground(new java.awt.Color(199, 174, 118));
        btn2FASignUp.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btn2FASignUp.setText("Submit");
        btn2FASignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2FASignUpActionPerformed(evt);
            }
        });

        cmbQuestions.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        cmbQuestions.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "What’s the name of your first pet?", "What was your childhood nickname?", "What was the name of your first school?", "What is the name of the street where you grew up?", "What was your dream job as a child?", "Who is your favorite author?", "What was your first job title?" }));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn2FASignUp, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt2Factor)
                            .addComponent(lblFirstName2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cmbQuestions, 0, 480, Short.MAX_VALUE))
                        .addGap(15, 15, 15)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel4)
                .addGap(50, 50, 50)
                .addComponent(lblFirstName2)
                .addGap(17, 17, 17)
                .addComponent(cmbQuestions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txt2Factor, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 327, Short.MAX_VALUE)
                .addComponent(btn2FASignUp, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        jTabbedPane1.addTab("Sign Up 2FA", jPanel2);

        jLabel7.setBackground(new java.awt.Color(51, 51, 0));
        jLabel7.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setText("! Confirmation");
        jLabel7.setAlignmentY(0.0F);
        jLabel7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        lblFirstName3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblFirstName3.setText(" [ i ] Answer the question for Two-Factor Authentication");

        lblForgotQuestion.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        lblForgotQuestion.setText(" What's the name of your first pet?");

        lblForgotMessage.setText("     [ i ] type answer exactly to avoid error in saving new password");

        btn2FAForgot.setBackground(new java.awt.Color(199, 174, 118));
        btn2FAForgot.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btn2FAForgot.setText("Submit");
        btn2FAForgot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2FAForgotActionPerformed(evt);
            }
        });

        txt2Factor1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txt2Factor1.setToolTipText("");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn2FAForgot, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lblForgotQuestion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txt2Factor1)
                            .addComponent(lblFirstName3, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
                            .addComponent(lblForgotMessage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(15, 15, 15)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel7)
                .addGap(50, 50, 50)
                .addComponent(lblFirstName3)
                .addGap(18, 18, 18)
                .addComponent(lblForgotQuestion)
                .addGap(18, 18, 18)
                .addComponent(txt2Factor1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblForgotMessage)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 310, Short.MAX_VALUE)
                .addComponent(btn2FAForgot, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        jTabbedPane1.addTab("Forgot 2FA", jPanel3);

        getContentPane().add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(139, -40, -1, 740));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnForgot2FAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnForgot2FAActionPerformed
        String enteredFirstName = txtForgotFirstName.getText().trim();
        String enteredLastName = txtForgotLastName.getText().trim();
        String enteredUsername = txtForgotUsername.getText().trim();
        String newPassword = new String(txtForgotPassword1.getPassword()).trim();
        String confirmPassword = new String(txtForgotPassword2.getPassword()).trim();

        if (enteredFirstName.isEmpty() || enteredLastName.isEmpty() || enteredUsername.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String userIdQuery = "SELECT user_id, first_name, last_name, username, password, question FROM login_tbl WHERE username = ?";
            try (PreparedStatement stmt = conn.prepareStatement(userIdQuery)){
                stmt.setString(1, enteredUsername);
                ResultSet rs = stmt.executeQuery();
 
                if (rs.next()) {
                    int userId = rs.getInt("user_id");
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    String username = rs.getString("username");
                    String password = rs.getString("password");
                    String question = rs.getString("question");

                    if (!enteredFirstName.equals(firstName) || !enteredLastName.equals(lastName) || !enteredUsername.equals(username)) {
                        JOptionPane.showMessageDialog(this, "Invalid input name or username.\n"
                                + "The provided details do not match your current account information.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    if (newPassword.equals(password)) {
                        JOptionPane.showMessageDialog(this, "This is one of your old password. Try different Password", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    if (!newPassword.matches(".*[A-Z].*") || !newPassword.matches(".*\\d.*")) {
                        JOptionPane.showMessageDialog(this, "Password must contain at least one uppercase letter and one number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        txtPassword1.setText("");
                        return;
                    }
                    
                    if (!newPassword.equals(confirmPassword)) {
                        JOptionPane.showMessageDialog(this, "New password and confirm password do not match.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    
                    int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure with the new password?", "Confirm Password Update",
                        JOptionPane.YES_NO_OPTION);
                    if (confirm != JOptionPane.YES_OPTION) {
                        return;
                    }

                    this.id = userId;
                    this.newPassword = newPassword;
                    lblForgotQuestion.setText(question);
                    jTabbedPane1.setSelectedIndex(4);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while updating the password.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnForgot2FAActionPerformed

    private void txtForgotFirstNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtForgotFirstNameActionPerformed

    }//GEN-LAST:event_txtForgotFirstNameActionPerformed

    private void btnSignUp2FAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignUp2FAActionPerformed
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String username = txtUsername1.getText().trim();
        String password = new String(txtPassword1.getPassword()).trim();
        String confirmPass = new String(txtPassword2.getPassword()).trim();
        String contactNum = txtContactNum.getText().trim();
        String address = txtAddress.getText().trim();

        if (firstName.trim().isEmpty() || lastName.trim().isEmpty() || username.trim().isEmpty() || password.trim().isEmpty() || 
                confirmPass.trim().isEmpty() || contactNum.trim().isEmpty() || address.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!firstName.matches("[A-Z][a-z]*")) {
            JOptionPane.showMessageDialog(this, "First name must start with a capital letter.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtFirstName.requestFocus();
            return;
        }

        if (!lastName.matches("[A-Z][a-z]*")) {
            JOptionPane.showMessageDialog(this, "Last name must start with a capital letter.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtLastName.requestFocus();
            return;
        }
        
        try {
            String query = "SELECT COUNT(*) FROM login_tbl WHERE username = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(this, "Username is already taken. Please choose a different one.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                txtUsername1.setText("");
                rs.close();
                pstmt.close();
                return;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error checking username: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }

        if (username.length() < 8) {
            JOptionPane.showMessageDialog(this, "Username must be at least 8 characters.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtUsername1.setText("");
            return;
        }

        if (!password.matches(".*[A-Z].*") || !password.matches(".*\\d.*")) {
            JOptionPane.showMessageDialog(this, "Password must contain at least one uppercase letter and one number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtPassword1.setText("");
            return;
        }

        if (!confirmPass.equals(password)) {
            JOptionPane.showMessageDialog(this, "Confirm Password doesn't match with Password.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtPassword2.setText("");
            return;
        }

        if (!contactNum.matches("09\\d{9}")) {
            JOptionPane.showMessageDialog(this, "Contact number must be 11 digits long.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtContactNum.setText("09");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to sign up?", "Confirm Sign Up",
            JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        this.firstName = firstName;
        this.lastName = lastName;
        this.signUser = username;
        this.signPass = password;
        this.contact_num = contactNum;
        this.address = address;
        jTabbedPane1.setSelectedIndex(3);
    }//GEN-LAST:event_btnSignUp2FAActionPerformed
   
    private void txtFirstNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFirstNameActionPerformed

    }//GEN-LAST:event_txtFirstNameActionPerformed

    private void btnLogInSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogInSubmitActionPerformed
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Enter login name or password", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/it2a?zeroDateTimeBehavior=CONVERT_TO_NULL", "root", "PValena1101");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM login_tbl WHERE username='" + username + "' AND password='" + password + "'");

            String uname = "", pass = "", role = "";
            if (rs.next()) {
                uname = rs.getString("username");
                pass = rs.getString("password");
                role = rs.getString("role");
            }

            if (username.equals(uname) && password.equals(pass)) {
                int user_id = rs.getInt("user_id");
                
                JOptionPane.showMessageDialog(this, "Log In successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                txtUsername.setText(""); txtPassword.setText("");

                if ("admin".equalsIgnoreCase(role)) {
                    new AdminServerFrame().setVisible(true);
                } else if ("customer".equalsIgnoreCase(role)) {
                    new HomepageFrame(user_id).setVisible(true);
                }
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid login name or password.\n"
                        + "The provided details do not match your current account information.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnLogInSubmitActionPerformed

    private void btnSignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignUpActionPerformed
        jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_btnSignUpActionPerformed

    private void btnForgotPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnForgotPassActionPerformed
        jTabbedPane1.setSelectedIndex(2);
    }//GEN-LAST:event_btnForgotPassActionPerformed
    
    private void btn2FASignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2FASignUpActionPerformed
        String question = (String) cmbQuestions.getSelectedItem();
        String answer = txt2Factor.getText().trim();
        String role = "customer";

        if (answer.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT MAX(user_id) FROM login_tbl");
            int user_id = 1;
            if (rs.next()) {
                user_id = rs.getInt(1) + 1;
            }

            String query = "INSERT INTO login_tbl (user_id, first_name, last_name, username, password, contact_num, shipping_address, role, question,"
                    + "answer) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, user_id);
            pstmt.setString(2, firstName);
            pstmt.setString(3, lastName);
            pstmt.setString(4, signUser);
            pstmt.setString(5, signPass);
            pstmt.setString(6, contact_num);
            pstmt.setString(7, address);
            pstmt.setString(8, role);
            pstmt.setString(9, question);
            pstmt.setString(10, answer);

            int rowsInserted = pstmt.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);

                HomepageFrame homepage = new HomepageFrame(user_id);
                homepage.setVisible(true);
                this.dispose();
            }
            
            txtFirstName.setText(""); txtLastName.setText("");
            txtUsername1.setText(""); txtPassword1.setText(""); txtPassword2.setText("");
            txtContactNum.setText(""); txtAddress.setText(""); txt2Factor.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }    
    }//GEN-LAST:event_btn2FASignUpActionPerformed

    private void txtForgotPassword1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtForgotPassword1ActionPerformed

    }//GEN-LAST:event_txtForgotPassword1ActionPerformed

    private void txtPasswordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPasswordActionPerformed

    }//GEN-LAST:event_txtPasswordActionPerformed

    private void btn2FAForgotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2FAForgotActionPerformed
        String twoFactor = txt2Factor1.getText().trim();

        if (twoFactor.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (id <= 0) {
            JOptionPane.showMessageDialog(this, "User ID is not set.\n"
                    + "Please verify your input.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String updateQuery = "UPDATE login_tbl SET password = ? WHERE user_id = ? AND answer = ?";
        try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
            updateStmt.setString(1, newPassword);
            updateStmt.setInt(2, id);
            updateStmt.setString(3, twoFactor);

            int rowsAffected = updateStmt.executeUpdate();
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Password Updated Successful!.", "Success", JOptionPane.INFORMATION_MESSAGE);
                jTabbedPane1.setSelectedIndex(0);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update the password.\n"
                        + "Please ensure your Two-Factor code is correct.", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
            txtForgotFirstName.setText(""); txtForgotLastName.setText(""); txtForgotUsername.setText("");
            txtForgotPassword1.setText(""); txtForgotPassword2.setText(""); txt2Factor.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error saving data: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn2FAForgotActionPerformed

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
            java.util.logging.Logger.getLogger(PortalPageFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PortalPageFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PortalPageFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PortalPageFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PortalPageFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn2FAForgot;
    private javax.swing.JButton btn2FASignUp;
    private javax.swing.JButton btnForgot2FA;
    private javax.swing.JButton btnForgotPass;
    private javax.swing.JButton btnLogInSubmit;
    private javax.swing.JButton btnSignUp;
    private javax.swing.JButton btnSignUp2FA;
    private javax.swing.JComboBox<String> cmbQuestions;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblAddress;
    private javax.swing.JLabel lblContactNum;
    private javax.swing.JLabel lblFirstName;
    private javax.swing.JLabel lblFirstName1;
    private javax.swing.JLabel lblFirstName2;
    private javax.swing.JLabel lblFirstName3;
    private javax.swing.JLabel lblForgotMessage;
    private javax.swing.JLabel lblForgotQuestion;
    private javax.swing.JLabel lblLastName;
    private javax.swing.JLabel lblLastName1;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPassword1;
    private javax.swing.JLabel lblPassword2;
    private javax.swing.JLabel lblPassword3;
    private javax.swing.JLabel lblPassword4;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblUsername1;
    private javax.swing.JLabel lblUsername2;
    private javax.swing.JPanel pnlForgotPass;
    private javax.swing.JPanel pnlLogIn;
    private javax.swing.JPanel pnlSignUp;
    private javax.swing.JTextField txt2Factor;
    private javax.swing.JTextField txt2Factor1;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtContactNum;
    private javax.swing.JTextField txtFirstName;
    private javax.swing.JTextField txtForgotFirstName;
    private javax.swing.JTextField txtForgotLastName;
    private javax.swing.JPasswordField txtForgotPassword1;
    private javax.swing.JPasswordField txtForgotPassword2;
    private javax.swing.JTextField txtForgotUsername;
    private javax.swing.JTextField txtLastName;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JPasswordField txtPassword1;
    private javax.swing.JPasswordField txtPassword2;
    private javax.swing.JTextField txtUsername;
    private javax.swing.JTextField txtUsername1;
    // End of variables declaration//GEN-END:variables
}
