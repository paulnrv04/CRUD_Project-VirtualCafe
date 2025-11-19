/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crud_project;

import java.awt.Image;
import javax.swing.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.ImageIcon;
import javax.swing.filechooser.FileNameExtensionFilter;

public class AdminServerFrame extends javax.swing.JFrame {
    private Connection conn;
    private DefaultTableModel drinksTableModel;
    private DefaultTableModel pastriesTableModel;
    private DefaultTableModel orderHistoryTableModel;
    private DefaultTableModel reviewsTableModel;
    private byte[] selectedImageBytes = null;
    private int userId = 11111, updateItemId;
    private String setCategory, updateCategory;
    
    public AdminServerFrame() {
        initComponents();
        conn = DatabaseConnection.connect();
        loadTables();        
    }
    
    private void loadTables() {
        drinksTableModel = (DefaultTableModel) tblDrinks.getModel();
        pastriesTableModel = (DefaultTableModel) tblPastries.getModel();
        orderHistoryTableModel = (DefaultTableModel) tblOrderHistory.getModel();
        reviewsTableModel = (DefaultTableModel) tblReviews.getModel();
        
        loadDrinksTable();
        loadPastriesTable();
        loadOrderHistoryTable();
        loadReviewsTable();
    }
    
    private void loadDrinksTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblDrinks.getModel();
            model.setRowCount(0);

            String query = "SELECT item_image, item_id, item_name, stock, price, category FROM inventory WHERE category = 'Drinks'";
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                byte[] imageBytes = rs.getBytes("item_image");
                ImageIcon imageIcon = null;

                if (imageBytes != null) {
                    imageIcon = new ImageIcon(imageBytes);
                }
                int id = rs.getInt("item_id");
                String name = rs.getString("item_name");
                int stock = rs.getInt("stock");
                double price = rs.getDouble("price");
                String category = rs.getString("category");

                model.addRow(new Object[]{imageIcon, id, name, stock, price, category});
            }

            rs.close();
            pstmt.close();

            tblDrinks.getColumnModel().getColumn(0).setCellRenderer(new ImageRenderer());
            tblDrinks.setRowHeight(90);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to load Drinks table.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadPastriesTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblPastries.getModel();
            model.setRowCount(0);

            String query = "SELECT item_image, item_id, item_name, stock, price, category FROM inventory WHERE category = 'Pastries'";
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                byte[] imageBytes = rs.getBytes("item_image");
                ImageIcon imageIcon = null;

                if (imageBytes != null) {
                    imageIcon = new ImageIcon(imageBytes);
                }
                int id = rs.getInt("item_id");
                String name = rs.getString("item_name");
                int stock = rs.getInt("stock");
                double price = rs.getDouble("price");
                String category = rs.getString("category");

                model.addRow(new Object[]{imageIcon, id, name, stock, price, category});
            }

            rs.close();
            pstmt.close();

            tblPastries.getColumnModel().getColumn(0).setCellRenderer(new ImageRenderer());
            tblPastries.setRowHeight(90);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to load Drinks table.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void loadOrderHistoryTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblOrderHistory.getModel();
            model.setRowCount(0);
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM order_history");
            
            while (rs.next()) {
                String username = rs.getString("username");
                int id = rs.getInt("order_id");
                int drink_qty = rs.getInt("drink_quantity");
                int pastry_qty = rs.getInt("pastry_quantity");
                double price = rs.getDouble("total_price");
                String status = rs.getString("status");
                
                model.addRow(new Object[]{username, id, drink_qty, pastry_qty, price, status});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void loadReviewsTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblReviews.getModel();
            model.setRowCount(0);
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM order_history");
            
            while (rs.next()) {
                int id = rs.getInt("order_id");
                String rating = rs.getString("rating");
                String comment = rs.getString("comment_review");
                
                model.addRow(new Object[]{id, rating, comment});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void setCreateCategory(String category){
        this.setCategory = category;
        
        if ("Drinks".equalsIgnoreCase(setCategory)) {
            checkCreateDrink.setSelected(true);
            checkCreatePastry.setSelected(false);
        } else if ("Pastries".equalsIgnoreCase(setCategory)) {
            checkCreateDrink.setSelected(false);
            checkCreatePastry.setSelected(true);
        }
    }
    
    private void setUpdateItemData(int itemId, String category) {
        this.updateItemId = itemId;
        this.updateCategory = category;
        
        try {
            String query = "SELECT item_name, stock, price, category, item_image FROM inventory WHERE item_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, itemId);
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    String itemName = rs.getString("item_name");
                    int stock = rs.getInt("stock");
                    double price = rs.getDouble("price");
                    String itemCategory = rs.getString("category");
                    byte[] itemImage = rs.getBytes("item_image"); 

                    txtUpdateItem.setText(itemName);
                    txtUpdateStock.setText(String.valueOf(stock));
                    txtUpdatePrice.setText(String.format("%.2f", price));

                    if ("Drinks".equalsIgnoreCase(itemCategory)) {
                        checkUpdateDrink.setSelected(true);
                        checkUpdatePastry.setSelected(false);
                    } else if ("Pastries".equalsIgnoreCase(itemCategory)) {
                        checkUpdateDrink.setSelected(false);
                        checkUpdatePastry.setSelected(true);
                    }
                    
                    if (itemImage != null) {
                        ImageIcon imageIcon = new ImageIcon(itemImage);
                        Image resizedImage = imageIcon.getImage().getScaledInstance(
                            lblUpdateImage.getWidth(), lblUpdateImage.getHeight(), Image.SCALE_SMOOTH
                        );
                        lblUpdateImage.setIcon(new ImageIcon(resizedImage));
                    } else {
                        lblUpdateImage.setIcon(null);
                        JOptionPane.showMessageDialog(this, "No image found for this item.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Item not found in the database.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while fetching the item details.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jPanel1 = new javax.swing.JPanel();
        btnHome = new javax.swing.JButton();
        btnDrinks = new javax.swing.JButton();
        btnPastry = new javax.swing.JButton();
        btnViewOrder = new javax.swing.JButton();
        btnSettings = new javax.swing.JButton();
        btnReviews = new javax.swing.JButton();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        pnlHome = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        pnlDrink = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        tblDrinks = new javax.swing.JTable();
        btnCreateDrink = new javax.swing.JButton();
        btnDeleteDrink = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        btnUpdateDrink = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        pnlPastry = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblPastries = new javax.swing.JTable();
        btnCreatePastry = new javax.swing.JButton();
        btnDeletePastry = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        btnUpdatePastry = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        pnlViewOrder = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblOrderHistory = new javax.swing.JTable();
        pnlReview = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        tblReviews = new javax.swing.JTable();
        jLabel15 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        btnCreateItem = new javax.swing.JButton();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        txtCreateItem = new javax.swing.JTextField();
        jLabel21 = new javax.swing.JLabel();
        txtCreateStock = new javax.swing.JTextField();
        txtCreatePrice = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        checkCreateDrink = new javax.swing.JCheckBox();
        jLabel18 = new javax.swing.JLabel();
        checkCreatePastry = new javax.swing.JCheckBox();
        btnGoBack1 = new javax.swing.JButton();
        lblCreateImage = new javax.swing.JLabel();
        btnCreateImage = new javax.swing.JButton();
        jLabel23 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        pnlCreate1 = new javax.swing.JPanel();
        pnlUpdate = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        btnGoBack2 = new javax.swing.JButton();
        btnUpdateItem = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtUpdateItem = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtUpdateStock = new javax.swing.JTextField();
        txtUpdatePrice = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        checkUpdateDrink = new javax.swing.JCheckBox();
        checkUpdatePastry = new javax.swing.JCheckBox();
        jLabel24 = new javax.swing.JLabel();
        btnUpdateImage = new javax.swing.JButton();
        lblUpdateImage = new javax.swing.JLabel();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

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

        btnDrinks.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnDrinks.setForeground(new java.awt.Color(51, 51, 51));
        btnDrinks.setText("Drinks");
        btnDrinks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDrinksActionPerformed(evt);
            }
        });

        btnPastry.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnPastry.setForeground(new java.awt.Color(51, 51, 51));
        btnPastry.setText("Pastries");
        btnPastry.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPastryActionPerformed(evt);
            }
        });

        btnViewOrder.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnViewOrder.setForeground(new java.awt.Color(51, 51, 51));
        btnViewOrder.setText("View Orders");
        btnViewOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewOrderActionPerformed(evt);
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

        btnReviews.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnReviews.setForeground(new java.awt.Color(51, 51, 51));
        btnReviews.setText("Reviews");
        btnReviews.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReviewsActionPerformed(evt);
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
                    .addComponent(btnDrinks, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnPastry, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnViewOrder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSettings, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnReviews, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(134, 134, 134)
                .addComponent(btnHome, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnDrinks, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnPastry, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 257, Short.MAX_VALUE)
                .addComponent(btnViewOrder, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnReviews, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSettings, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 700));

        jLabel4.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 15)); // NOI18N
        jLabel4.setText("Click 'View Orders' button to see list of orders");

        jLabel5.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 14)); // NOI18N
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/crud_project/cap.png"))); // NOI18N
        jLabel5.setText("n");

        jLabel6.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 15)); // NOI18N
        jLabel6.setText("Click 'Drinks' or 'Pastries' button to modify the menu");

        jLabel1.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel1.setText("Welcome to");

        jLabel3.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel3.setText("Virtual Cafe");

        jLabel17.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 15)); // NOI18N
        jLabel17.setText("Click 'Reviews' button to see list of rating and comments");

        jLabel25.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 15)); // NOI18N
        jLabel25.setText("Click 'Settings' button to see information or log out");

        javax.swing.GroupLayout pnlHomeLayout = new javax.swing.GroupLayout(pnlHome);
        pnlHome.setLayout(pnlHomeLayout);
        pnlHomeLayout.setHorizontalGroup(
            pnlHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlHomeLayout.createSequentialGroup()
                .addContainerGap(138, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(40, 40, 40))
            .addGroup(pnlHomeLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(pnlHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel1)
                    .addComponent(jLabel6)
                    .addComponent(jLabel17)
                    .addComponent(jLabel25))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlHomeLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        pnlHomeLayout.setVerticalGroup(
            pnlHomeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHomeLayout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(73, 73, 73)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel25)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jTabbedPane2.addTab("Home", pnlHome);

        tblDrinks.setBackground(new java.awt.Color(199, 174, 118));
        tblDrinks.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblDrinks.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        tblDrinks.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Drink Image", "Drink Number", "Drink Name", "Qty. Available", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Byte.class, java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDrinks.setToolTipText("");
        tblDrinks.setSelectionBackground(new java.awt.Color(106, 72, 51));
        jScrollPane6.setViewportView(tblDrinks);

        btnCreateDrink.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnCreateDrink.setText("CREATE");
        btnCreateDrink.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateDrinkActionPerformed(evt);
            }
        });

        btnDeleteDrink.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnDeleteDrink.setText("DELETE");
        btnDeleteDrink.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteDrinkActionPerformed(evt);
            }
        });

        jLabel10.setText("     [ i ] click the number or name of the pastry");

        btnUpdateDrink.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnUpdateDrink.setText("UPDATE");
        btnUpdateDrink.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateDrinkActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel11.setText("! Drinks Menu");

        javax.swing.GroupLayout pnlDrinkLayout = new javax.swing.GroupLayout(pnlDrink);
        pnlDrink.setLayout(pnlDrinkLayout);
        pnlDrinkLayout.setHorizontalGroup(
            pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDrinkLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addGroup(pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                        .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlDrinkLayout.createSequentialGroup()
                            .addComponent(btnCreateDrink, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(84, 84, 84)
                            .addComponent(btnUpdateDrink, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnDeleteDrink, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlDrinkLayout.setVerticalGroup(
            pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDrinkLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 155, Short.MAX_VALUE)
                .addGroup(pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreateDrink, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdateDrink, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeleteDrink, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Drinks Menu", pnlDrink);

        tblPastries.setBackground(new java.awt.Color(199, 174, 118));
        tblPastries.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblPastries.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        tblPastries.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Pastry Image", "Pastry Number", "Pastry Name", "Qty. Available", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Byte.class, java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.Double.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblPastries.setSelectionBackground(new java.awt.Color(106, 72, 51));
        jScrollPane5.setViewportView(tblPastries);

        btnCreatePastry.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnCreatePastry.setText("CREATE");
        btnCreatePastry.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreatePastryActionPerformed(evt);
            }
        });

        btnDeletePastry.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnDeletePastry.setText("DELETE");
        btnDeletePastry.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletePastryActionPerformed(evt);
            }
        });

        jLabel9.setText("     [ i ] click the number or name of the pastry");

        btnUpdatePastry.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnUpdatePastry.setText("UPDATE");
        btnUpdatePastry.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdatePastryActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel8.setText("! Pastries Menu");

        javax.swing.GroupLayout pnlPastryLayout = new javax.swing.GroupLayout(pnlPastry);
        pnlPastry.setLayout(pnlPastryLayout);
        pnlPastryLayout.setHorizontalGroup(
            pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPastryLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addGroup(pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane5)
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                        .addGroup(pnlPastryLayout.createSequentialGroup()
                            .addComponent(btnCreatePastry, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(84, 84, 84)
                            .addComponent(btnUpdatePastry, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnDeletePastry, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlPastryLayout.setVerticalGroup(
            pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPastryLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreatePastry, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdatePastry, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDeletePastry, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Pastries Menu", pnlPastry);

        jLabel13.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel13.setText("! Order History");

        tblOrderHistory.setBackground(new java.awt.Color(199, 174, 118));
        tblOrderHistory.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblOrderHistory.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        tblOrderHistory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Username", "Order Number", "Drink Qty.", "Pastry Qty.", "Total Price", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.Double.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblOrderHistory.setSelectionBackground(new java.awt.Color(106, 72, 51));
        jScrollPane4.setViewportView(tblOrderHistory);

        javax.swing.GroupLayout pnlViewOrderLayout = new javax.swing.GroupLayout(pnlViewOrder);
        pnlViewOrder.setLayout(pnlViewOrderLayout);
        pnlViewOrderLayout.setHorizontalGroup(
            pnlViewOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlViewOrderLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlViewOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlViewOrderLayout.setVerticalGroup(
            pnlViewOrderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlViewOrderLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel13)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(112, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("View Orders", pnlViewOrder);

        tblReviews.setBackground(new java.awt.Color(199, 174, 118));
        tblReviews.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblReviews.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        tblReviews.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Order Number", "Rating", "Comments / Suggestions"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblReviews.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tblReviews.setSelectionBackground(new java.awt.Color(106, 72, 51));
        jScrollPane7.setViewportView(tblReviews);

        jLabel15.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel15.setText("! Reviews");

        javax.swing.GroupLayout pnlReviewLayout = new javax.swing.GroupLayout(pnlReview);
        pnlReview.setLayout(pnlReviewLayout);
        pnlReviewLayout.setHorizontalGroup(
            pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReviewLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane7)
                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlReviewLayout.setVerticalGroup(
            pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReviewLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel15)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(112, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("Reviews", pnlReview);

        btnCreateItem.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnCreateItem.setText("Create Item");
        btnCreateItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateItemActionPerformed(evt);
            }
        });

        jLabel19.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel19.setText("Select a Category");

        jLabel20.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel20.setText("Enter Item Name");

        txtCreateItem.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel21.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel21.setText("Enter Stock Available");

        txtCreateStock.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        txtCreateStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCreateStockActionPerformed(evt);
            }
        });

        txtCreatePrice.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel22.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel22.setText("Enter Item Price");

        checkCreateDrink.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkCreateDrink.setText(" Drink Category");
        checkCreateDrink.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkCreateDrinkActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel18.setText("! Create Item");

        checkCreatePastry.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkCreatePastry.setText(" Pastry Category");
        checkCreatePastry.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkCreatePastryActionPerformed(evt);
            }
        });

        btnGoBack1.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnGoBack1.setText("Go Back");
        btnGoBack1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGoBack1ActionPerformed(evt);
            }
        });

        lblCreateImage.setBackground(new java.awt.Color(199, 174, 118));
        lblCreateImage.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        btnCreateImage.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnCreateImage.setText("Upload Image");
        btnCreateImage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateImageActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel23.setText(" Insert Image");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                        .addGroup(jPanel7Layout.createSequentialGroup()
                            .addComponent(btnGoBack1, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnCreateItem, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel19)
                                .addGroup(jPanel7Layout.createSequentialGroup()
                                    .addComponent(checkCreateDrink)
                                    .addGap(18, 18, 18)
                                    .addComponent(checkCreatePastry))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel21)
                                        .addComponent(txtCreateStock, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(40, 40, 40)
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txtCreatePrice, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel22)))
                                .addComponent(txtCreateItem)
                                .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(lblCreateImage, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel23)
                                    .addComponent(btnCreateImage, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel18)
                .addGap(60, 60, 60)
                .addComponent(jLabel19)
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(checkCreateDrink)
                    .addComponent(checkCreatePastry))
                .addGap(18, 18, 18)
                .addComponent(jLabel20)
                .addGap(18, 18, 18)
                .addComponent(txtCreateItem, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCreatePrice, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCreateStock, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel23)
                        .addGap(18, 18, 18)
                        .addComponent(btnCreateImage, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(lblCreateImage, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCreateItem, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGoBack1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Create", jPanel7);

        jLabel16.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel16.setText("! Update Item");

        btnGoBack2.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnGoBack2.setText("Go Back");
        btnGoBack2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGoBack2ActionPerformed(evt);
            }
        });

        btnUpdateItem.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnUpdateItem.setText("Update Item");
        btnUpdateItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateItemActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel2.setText("Select a Category");

        jLabel7.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel7.setText("Enter Item Name");

        txtUpdateItem.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel12.setText("Enter Stock Available");

        txtUpdateStock.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        txtUpdatePrice.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        jLabel14.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel14.setText("Enter Item Price");

        checkUpdateDrink.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkUpdateDrink.setText(" Drink Category");
        checkUpdateDrink.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkUpdateDrinkActionPerformed(evt);
            }
        });

        checkUpdatePastry.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkUpdatePastry.setText(" Pastry Category");
        checkUpdatePastry.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkUpdatePastryActionPerformed(evt);
            }
        });

        jLabel24.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel24.setText(" Insert Image");

        btnUpdateImage.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnUpdateImage.setText("Upload Image");
        btnUpdateImage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateImageActionPerformed(evt);
            }
        });

        lblUpdateImage.setBackground(new java.awt.Color(199, 174, 118));
        lblUpdateImage.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout pnlUpdateLayout = new javax.swing.GroupLayout(pnlUpdate);
        pnlUpdate.setLayout(pnlUpdateLayout);
        pnlUpdateLayout.setHorizontalGroup(
            pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUpdateLayout.createSequentialGroup()
                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlUpdateLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel16, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                            .addGroup(pnlUpdateLayout.createSequentialGroup()
                                .addComponent(btnGoBack2, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnUpdateItem, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(pnlUpdateLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlUpdateLayout.createSequentialGroup()
                                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel12)
                                    .addComponent(txtUpdateStock, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(40, 40, 40)
                                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel14)
                                    .addComponent(txtUpdatePrice, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(pnlUpdateLayout.createSequentialGroup()
                                .addComponent(checkUpdateDrink)
                                .addGap(18, 18, 18)
                                .addComponent(checkUpdatePastry))
                            .addComponent(txtUpdateItem)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(pnlUpdateLayout.createSequentialGroup()
                                .addComponent(lblUpdateImage, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel24)
                                    .addComponent(btnUpdateImage, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlUpdateLayout.setVerticalGroup(
            pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUpdateLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel16)
                .addGap(60, 60, 60)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(checkUpdateDrink)
                    .addComponent(checkUpdatePastry))
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(txtUpdateItem, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel12)
                    .addGroup(pnlUpdateLayout.createSequentialGroup()
                        .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(1, 1, 1)))
                .addGap(18, 18, 18)
                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtUpdateStock, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUpdatePrice, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlUpdateLayout.createSequentialGroup()
                        .addComponent(jLabel24)
                        .addGap(18, 18, 18)
                        .addComponent(btnUpdateImage, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlUpdateLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblUpdateImage, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                .addGroup(pnlUpdateLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGoBack2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdateItem, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        javax.swing.GroupLayout pnlCreate1Layout = new javax.swing.GroupLayout(pnlCreate1);
        pnlCreate1.setLayout(pnlCreate1Layout);
        pnlCreate1Layout.setHorizontalGroup(
            pnlCreate1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 560, Short.MAX_VALUE)
            .addGroup(pnlCreate1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnlUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlCreate1Layout.setVerticalGroup(
            pnlCreate1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 705, Short.MAX_VALUE)
            .addGroup(pnlCreate1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnlUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 560, Short.MAX_VALUE)
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnlCreate1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 705, Short.MAX_VALUE)
            .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnlCreate1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("Update", jPanel8);

        getContentPane().add(jTabbedPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, -40, 560, 740));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSettingsActionPerformed
        SettingsFrame customer = new SettingsFrame(userId);
        customer.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSettingsActionPerformed

    private void btnViewOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewOrderActionPerformed
        jTabbedPane2.setSelectedIndex(3);
    }//GEN-LAST:event_btnViewOrderActionPerformed

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        jTabbedPane2.setSelectedIndex(0);
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnDrinksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDrinksActionPerformed
        try {
            String query = "SELECT item_name, stock FROM inventory WHERE category = 'Drinks' AND stock <= 2";
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();

            StringBuilder lowStock = new StringBuilder();

            while (rs.next()) {
                String itemName = rs.getString("item_name");
                int stock = rs.getInt("stock");
                lowStock.append(itemName).append(" (Stock: ").append(stock).append(")\n");
            }

            rs.close();
            pstmt.close();

            if (lowStock.length() > 0) {
                JOptionPane.showMessageDialog(this,
                    "The following items are low in stock:\n\n" + lowStock.toString() + "\n\nPlease update the stocks.",
                    "Low Stock Alert", JOptionPane.WARNING_MESSAGE);
            }

            jTabbedPane2.setSelectedIndex(1);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to check stock for Drinks items.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnDrinksActionPerformed

    private void btnPastryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPastryActionPerformed
        try {
            String query = "SELECT item_name, stock FROM inventory WHERE category = 'Pastries' AND stock <= 2";
            PreparedStatement pstmt = conn.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery();

            StringBuilder lowStock = new StringBuilder();

            while (rs.next()) {
                String itemName = rs.getString("item_name");
                int stock = rs.getInt("stock");
                lowStock.append(itemName).append(" (Stock: ").append(stock).append(")\n");
            }

            rs.close();
            pstmt.close();

            if (lowStock.length() > 0) {
                JOptionPane.showMessageDialog(this,
                    "The following items are low in stock:\n\n" + lowStock.toString() + "\n\nPlease update the stocks.",
                    "Low Stock Alert", JOptionPane.WARNING_MESSAGE);
            }

            jTabbedPane2.setSelectedIndex(2);
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Failed to check stock for Drinks items.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnPastryActionPerformed

    private void btnCreatePastryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreatePastryActionPerformed
        setCreateCategory("Pastries");
        jTabbedPane2.setSelectedIndex(5);
    }//GEN-LAST:event_btnCreatePastryActionPerformed

    private void btnDeletePastryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletePastryActionPerformed
        int selectedRow = tblPastries.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a pastry to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int id = (int) pastriesTableModel.getValueAt(selectedRow, 1);
        String category = "Pastries";
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this item?","Confirm Delete",
            JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        try {
            String deleteItemQuery = "DELETE FROM inventory WHERE item_id = ?";
            PreparedStatement itemPstmt = conn.prepareStatement(deleteItemQuery);
            itemPstmt.setInt(1, id);
            itemPstmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Item deleted successfully.");
            
            String updateQuery = "UPDATE inventory SET item_id = item_id - 1 WHERE category = ? AND item_id > ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
            updateStmt.setString(1, category);
            updateStmt.setInt(2, id);
            updateStmt.executeUpdate();

            loadPastriesTable();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to delete the item. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnDeletePastryActionPerformed

    private void btnUpdatePastryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdatePastryActionPerformed
        int selectedRow = tblPastries.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a drink to update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int itemId = Integer.parseInt(tblPastries.getValueAt(selectedRow, 1).toString());
        String category = "Pastries";
        
        jTabbedPane2.setSelectedIndex(6);
        setUpdateItemData(itemId, category);
    }//GEN-LAST:event_btnUpdatePastryActionPerformed

    private void btnCreateDrinkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateDrinkActionPerformed
        setCreateCategory("Drinks");
        jTabbedPane2.setSelectedIndex(5);
    }//GEN-LAST:event_btnCreateDrinkActionPerformed

    private void btnDeleteDrinkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteDrinkActionPerformed
        int selectedRow = tblDrinks.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a drink to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int id = (int) drinksTableModel.getValueAt(selectedRow, 1);
        String category = "Drinks";
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this item?","Confirm Delete",
            JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        try {
            String deleteItemQuery = "DELETE FROM inventory WHERE item_id = ?";
            PreparedStatement itemPstmt = conn.prepareStatement(deleteItemQuery);
            itemPstmt.setInt(1, id);
            itemPstmt.executeUpdate();
            
            String deleteCartQuery = "DELETE FROM cart_payment WHERE item_id = ?";
            PreparedStatement cartPstmt = conn.prepareStatement(deleteItemQuery);
            cartPstmt.setInt(1, id);
            cartPstmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Item deleted successfully.");
            
            String updateQuery = "UPDATE inventory SET item_id = item_id - 1 WHERE category = ? AND item_id > ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
            updateStmt.setString(1, category);
            updateStmt.setInt(2, id);
            updateStmt.executeUpdate();

            loadDrinksTable();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to delete the item. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnDeleteDrinkActionPerformed

    private void btnUpdateDrinkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateDrinkActionPerformed
        int selectedRow = tblDrinks.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a drink to update.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int itemId = Integer.parseInt(tblDrinks.getValueAt(selectedRow, 1).toString());
        String category = "Drinks";

        jTabbedPane2.setSelectedIndex(6);
        setUpdateItemData(itemId, category);
    }//GEN-LAST:event_btnUpdateDrinkActionPerformed
 
    private void btnUpdateItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateItemActionPerformed
        String query = "SELECT item_name, stock, price, item_image FROM inventory WHERE item_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, updateItemId);
            ResultSet rs = stmt.executeQuery();
            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "Item not found in the database.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String currentItemName = rs.getString("item_name");
            int currentStock = rs.getInt("stock");
            double currentPrice = rs.getDouble("price");
            byte[] currentImage = rs.getBytes("item_image");

            if ((updateCategory.equals("Drinks") && !checkUpdateDrink.isSelected()) ||
                (updateCategory.equals("Pastries") && !checkUpdatePastry.isSelected())) {
                JOptionPane.showMessageDialog(this, "Category mismatch. Please verify the category.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            } else if (checkUpdateDrink.isSelected() && checkUpdatePastry.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please select only one category.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            } else if (!checkUpdateDrink.isSelected() && !checkUpdatePastry.isSelected()) {
                JOptionPane.showMessageDialog(this, "Please select a category.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String newItemName = txtUpdateItem.getText().trim();
            String newStock = txtUpdateStock.getText().trim();
            String newPrice = txtUpdatePrice.getText().trim();
            
            boolean isImageChanged = selectedImageBytes != null && !java.util.Arrays.equals(selectedImageBytes, currentImage);
            
            if (newItemName.equals(currentItemName.trim()) && Integer.parseInt(newStock) == currentStock && Double.parseDouble(newPrice) == currentPrice
                    && !isImageChanged) {
                JOptionPane.showMessageDialog(this, "No changes detected. Please modify at least one field.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (newItemName.isEmpty() || newStock.isEmpty() || newPrice.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                txtUpdateItem.requestFocus();
                return;
            }

            int updatedStock;
            try {
                updatedStock = Integer.parseInt(newStock);
                if (updatedStock < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Stock must be a non-negative integer.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double updatedPrice;
            try {
                updatedPrice = Double.parseDouble(newPrice);
                if (updatedPrice <= 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Price must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to update this item?", "Confirm Update",
                JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String updateQuery = "UPDATE inventory SET item_name = ?, stock = ?, price = ? WHERE item_id = ?";
            try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                updateStmt.setString(1, newItemName);
                updateStmt.setInt(2, updatedStock);
                updateStmt.setDouble(3, updatedPrice);
                updateStmt.setInt(4, updateItemId);
                
                if (selectedImageBytes != null) {
                    String imageQuery = "UPDATE inventory SET item_image = ? WHERE item_id = ?";
                    try (PreparedStatement psImage = conn.prepareStatement(imageQuery)) {
                        psImage.setBytes(1, selectedImageBytes);
                        psImage.setInt(2, updateItemId);
                        psImage.executeUpdate();
                    } catch (SQLException e) {
                        e.printStackTrace();
                        JOptionPane.showMessageDialog(this, "Error updating the item image.", "Database Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                
                selectedImageBytes = null;
                
                int rowsAffected = updateStmt.executeUpdate();
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Item updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);

                    if (updateCategory.equals("Drinks")) {
                        loadDrinksTable();
                        jTabbedPane2.setSelectedIndex(1);
                    } else if (updateCategory.equals("Pastries")) {
                        loadPastriesTable();
                        jTabbedPane2.setSelectedIndex(2);
                    }
                
                txtUpdateItem.setText("");
                txtUpdateStock.setText("");
                txtUpdatePrice.setText("");
                lblUpdateImage.setIcon(null);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update the item.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "An error occurred while updating the item.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnUpdateItemActionPerformed

    private void btnGoBack2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGoBack2ActionPerformed
        txtUpdateItem.setText("");
        txtUpdateStock.setText("");
        txtUpdatePrice.setText("");
        
        if (updateCategory.equals("Drinks")) {
            jTabbedPane2.setSelectedIndex(1);
        } else if (updateCategory.equals("Pastries")) {
            jTabbedPane2.setSelectedIndex(2);
        }
    }//GEN-LAST:event_btnGoBack2ActionPerformed

    private void checkUpdateDrinkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkUpdateDrinkActionPerformed

    }//GEN-LAST:event_checkUpdateDrinkActionPerformed

    private void checkUpdatePastryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkUpdatePastryActionPerformed

    }//GEN-LAST:event_checkUpdatePastryActionPerformed

    private void btnGoBack1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGoBack1ActionPerformed
        txtCreateItem.setText("");
        txtCreateStock.setText("");
        txtCreatePrice.setText("");
        
        if (setCategory.equals("Drinks")) {
            jTabbedPane2.setSelectedIndex(1);
        } else if (setCategory.equals("Pastries")) {
            jTabbedPane2.setSelectedIndex(2);
        }
    }//GEN-LAST:event_btnGoBack1ActionPerformed

    private void checkCreatePastryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkCreatePastryActionPerformed

    }//GEN-LAST:event_checkCreatePastryActionPerformed

    private void checkCreateDrinkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkCreateDrinkActionPerformed

    }//GEN-LAST:event_checkCreateDrinkActionPerformed

    private void txtCreateStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCreateStockActionPerformed
        jTabbedPane2.setSelectedIndex(4);
    }//GEN-LAST:event_txtCreateStockActionPerformed
   
    private void btnCreateItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateItemActionPerformed
        String itemName = txtCreateItem.getText();
        String stock = txtCreateStock.getText();
        String price = txtCreatePrice.getText();

        if (itemName.isEmpty() || stock.isEmpty() || price.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtCreateItem.requestFocus();
            return;
        }

        if (lblCreateImage.getIcon() == null || selectedImageBytes == null) {
            JOptionPane.showMessageDialog(this, "Please attach an image for the item.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String query = "SELECT COUNT(*) FROM inventory WHERE item_name = ? AND category = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, itemName);
            pstmt.setString(2, setCategory);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int count = rs.getInt(1);
                if (count > 0) {
                    JOptionPane.showMessageDialog(this, "Item with the same name already exists in this category.", "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to check for existing item. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return;
        }

        if ((setCategory.equals("Drinks") && !checkCreateDrink.isSelected()) ||
            (setCategory.equals("Pastries") && !checkCreatePastry.isSelected())) {
            JOptionPane.showMessageDialog(this, "Category mismatch. Please verify the category.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int itemStock;
        try {
            itemStock = Integer.parseInt(stock);
            if (itemStock < 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Stock must be a non-negative integer.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double itemPrice;
        try {
            itemPrice = Double.parseDouble(price);
            if (itemPrice <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Price must be a positive number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int itemId = 0;
        try {
            String query = "SELECT MAX(item_id) FROM inventory WHERE category = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1, setCategory);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int maxId = rs.getInt(1);
                if (maxId == 0) {
                    itemId = setCategory.equals("Drinks") ? 1001 : 2001;
                } else {
                    itemId = maxId + 1;
                }
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to determine item ID. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to add this item?\n" +
            "Name: " + itemName + "\nCategory: " + setCategory + "\nQuantity: " + itemStock + "\nPrice: " + itemPrice,
            "Confirm Item Creation", JOptionPane.YES_NO_OPTION);
        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            String query = "INSERT INTO inventory (item_id, item_name, stock, price, category) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, itemId);
            pstmt.setString(2, itemName);
            pstmt.setInt(3, itemStock);
            pstmt.setDouble(4, itemPrice);
            pstmt.setString(5, setCategory);
            pstmt.executeUpdate();

            if (selectedImageBytes != null) {
                String imageQuery = "UPDATE inventory SET item_image = ? WHERE item_id = ?";
                PreparedStatement psImage = conn.prepareStatement(imageQuery);
                psImage.setBytes(1, selectedImageBytes);
                psImage.setInt(2, itemId);
                psImage.executeUpdate();
                psImage.close();
            }
            
            selectedImageBytes = null;

            JOptionPane.showMessageDialog(this, "Item successfully added to " + setCategory + " category with ID: " + itemId);

            if (setCategory.equals("Drinks")) {
                loadDrinksTable();
                jTabbedPane2.setSelectedIndex(1);
            } else if (setCategory.equals("Pastries")) {
                loadPastriesTable();
                jTabbedPane2.setSelectedIndex(2);
            }

            txtCreateItem.setText("");
            txtCreateStock.setText("");
            txtCreatePrice.setText("");
            lblCreateImage.setIcon(null); 
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to add the item. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnCreateItemActionPerformed

    private void btnCreateImageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateImageActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Image");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "png", "gif", "bmp"));

        if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try (FileInputStream fis = new FileInputStream(selectedFile)) {
                selectedImageBytes = fis.readAllBytes();

                ImageIcon imageIcon = new ImageIcon(selectedImageBytes);
                Image resizedImage = imageIcon.getImage().getScaledInstance(lblCreateImage.getWidth(), lblCreateImage.getHeight(), Image.SCALE_SMOOTH);
                lblCreateImage.setIcon(new ImageIcon(resizedImage));

                JOptionPane.showMessageDialog(this, "Image loaded successfully.");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error reading the image file.", "File Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "No file selected.", "File Selection", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnCreateImageActionPerformed

    private void btnUpdateImageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateImageActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select Image");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.addChoosableFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "png", "gif", "bmp"));

        if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try (FileInputStream fis = new FileInputStream(selectedFile)) {
                selectedImageBytes = fis.readAllBytes();

                ImageIcon imageIcon = new ImageIcon(selectedImageBytes);
                Image resizedImage = imageIcon.getImage().getScaledInstance(lblUpdateImage.getWidth(), lblUpdateImage.getHeight(), Image.SCALE_SMOOTH);
                lblUpdateImage.setIcon(new ImageIcon(resizedImage));

                JOptionPane.showMessageDialog(this, "Image loaded successfully.");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error reading the image file.", "File Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "No file selected.", "File Selection", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnUpdateImageActionPerformed

    private void btnReviewsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReviewsActionPerformed
        jTabbedPane2.setSelectedIndex(4);
    }//GEN-LAST:event_btnReviewsActionPerformed
        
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
            java.util.logging.Logger.getLogger(AdminServerFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminServerFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminServerFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminServerFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminServerFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCreateDrink;
    private javax.swing.JButton btnCreateImage;
    private javax.swing.JButton btnCreateItem;
    private javax.swing.JButton btnCreatePastry;
    private javax.swing.JButton btnDeleteDrink;
    private javax.swing.JButton btnDeletePastry;
    private javax.swing.JButton btnDrinks;
    private javax.swing.JButton btnGoBack1;
    private javax.swing.JButton btnGoBack2;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnPastry;
    private javax.swing.JButton btnReviews;
    private javax.swing.JButton btnSettings;
    private javax.swing.JButton btnUpdateDrink;
    private javax.swing.JButton btnUpdateImage;
    private javax.swing.JButton btnUpdateItem;
    private javax.swing.JButton btnUpdatePastry;
    private javax.swing.JButton btnViewOrder;
    private javax.swing.JCheckBox checkCreateDrink;
    private javax.swing.JCheckBox checkCreatePastry;
    private javax.swing.JCheckBox checkUpdateDrink;
    private javax.swing.JCheckBox checkUpdatePastry;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JLabel lblCreateImage;
    private javax.swing.JLabel lblUpdateImage;
    private javax.swing.JPanel pnlCreate1;
    private javax.swing.JPanel pnlDrink;
    private javax.swing.JPanel pnlHome;
    private javax.swing.JPanel pnlPastry;
    private javax.swing.JPanel pnlReview;
    private javax.swing.JPanel pnlUpdate;
    private javax.swing.JPanel pnlViewOrder;
    private javax.swing.JTable tblDrinks;
    private javax.swing.JTable tblOrderHistory;
    private javax.swing.JTable tblPastries;
    private javax.swing.JTable tblReviews;
    private javax.swing.JTextField txtCreateItem;
    private javax.swing.JTextField txtCreatePrice;
    private javax.swing.JTextField txtCreateStock;
    private javax.swing.JTextField txtUpdateItem;
    private javax.swing.JTextField txtUpdatePrice;
    private javax.swing.JTextField txtUpdateStock;
    // End of variables declaration//GEN-END:variables
}
