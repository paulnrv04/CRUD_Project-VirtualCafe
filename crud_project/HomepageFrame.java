/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crud_project;

import javax.swing.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class HomepageFrame extends javax.swing.JFrame {
    private Connection conn;
    private DefaultTableModel drinksTableModel;
    private DefaultTableModel pastriesTableModel;
    private DefaultTableModel cartTableModel;
    private DefaultTableModel paymentTableModel;
    private static int userId;
    private String username;
    private int orderID, drinkCount, pastryCount;
    private double change, totalPrice, payment;
    
    public HomepageFrame(int user_id) {
        this.userId = user_id;
        initComponents();
        conn = DatabaseConnection.connect();
        loadTables();        
    }
    
    private void loadTables() {
        drinksTableModel = (DefaultTableModel) tblDrinks.getModel();
        pastriesTableModel = (DefaultTableModel) tblPastries.getModel();
        cartTableModel = (DefaultTableModel) tblCart.getModel();
        paymentTableModel = (DefaultTableModel) tblPayment.getModel();
        
        loadDrinksTable(); loadPastriesTable();
        loadCartTable(); loadPaymentTable();
    }
    
    private void loadDrinksTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblDrinks.getModel();
            model.setRowCount(0);

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM inventory where category = 'Drinks'");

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
            
            tblDrinks.getColumnModel().getColumn(0).setCellRenderer(new ImageRenderer());
            tblDrinks.setRowHeight(90);
        } catch (SQLException e) {
            e.printStackTrace();
        }        
    }
    
    private void loadPastriesTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblPastries.getModel();
            model.setRowCount(0);

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM inventory where category = 'Pastries'");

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
            
            tblPastries.getColumnModel().getColumn(0).setCellRenderer(new ImageRenderer());
            tblPastries.setRowHeight(90);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadCartTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblCart.getModel();
            model.setRowCount(0);

            String query = "SELECT * FROM cart_payment WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, userId);

                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    int itemId = rs.getInt("item_id");
                    String name = rs.getString("item_name");
                    int quantity = rs.getInt("quantity");
                    double price = rs.getDouble("total_price");

                    String imageQuery = "SELECT item_image FROM inventory WHERE item_name = ?";
                    try (PreparedStatement stmtImage = conn.prepareStatement(imageQuery)) {
                        stmtImage.setString(1, name);

                        ResultSet rsImage = stmtImage.executeQuery();
                        ImageIcon imageIcon = null;
                        if (rsImage.next()) {
                            byte[] imageBytes = rsImage.getBytes("item_image");
                            if (imageBytes != null) {
                                imageIcon = new ImageIcon(imageBytes);
                            }
                        }

                        model.addRow(new Object[]{imageIcon, itemId, name, quantity, price});
                    }
                }
            }

            tblCart.getColumnModel().getColumn(0).setCellRenderer(new ImageRenderer());
            tblCart.setRowHeight(90);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void loadPaymentTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tblPayment.getModel();
            model.setRowCount(0);

            String query = "SELECT * FROM cart_payment WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, userId);

                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    int itemId = rs.getInt("item_id");
                    String name = rs.getString("item_name");
                    int quantity = rs.getInt("quantity");
                    double price = rs.getDouble("total_price");

                    String imageQuery = "SELECT item_image FROM inventory WHERE item_id = ?";
                    try (PreparedStatement stmtImage = conn.prepareStatement(imageQuery)) {
                        stmtImage.setInt(1, itemId);

                        ResultSet rsImage = stmtImage.executeQuery();
                        ImageIcon imageIcon = null;
                        if (rsImage.next()) {
                            byte[] imageBytes = rsImage.getBytes("item_image");
                            if (imageBytes != null) {
                                imageIcon = new ImageIcon(imageBytes);
                            }
                        }

                        model.addRow(new Object[]{imageIcon, itemId, name, quantity, price});
                    }
                }
            }

            tblPayment.getColumnModel().getColumn(0).setCellRenderer(new ImageRenderer());
            tblPayment.setRowHeight(90);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    } 
    
    private void setPaymentInfo(){   
        int orderId = 30001;
        String orderIdQuery = "SELECT MAX(order_id) FROM order_history";
        try (PreparedStatement pstmt = conn.prepareStatement(orderIdQuery)) {
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                int maxOrderId = rs.getInt(1);
                if (maxOrderId > 0) {
                    orderId = maxOrderId + 1;
                }
                txtOrderNum1.setText(String.valueOf(orderId));
                txtOrderNum2.setText(String.valueOf(orderId));
                txtOrderNum3.setText(String.valueOf(orderId));
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error occurred while retrieving the latest order ID.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        
        double totalPrice = 0;
        String priceQuery = "SELECT total_price FROM cart_payment where user_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(priceQuery)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()){
                totalPrice += rs.getDouble("total_price");
                
                txtTotalAmount.setText(String.valueOf(totalPrice));
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error occurred while retrieving total price amount.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        
        String first, last, address;
        String infoQuery = "SELECT username, first_name, last_name, shipping_address FROM login_tbl where user_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(infoQuery)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()){
                this.username = rs.getString("username");
                first = rs.getString("first_name");
                last = rs.getString("last_name");
                String full_name = first + " " + last;
                address = rs.getString("shipping_address");
                 
                txtShippingAddress.setText(address);
                txtShippingAddress1.setText(address);
                txtCustomerName.setText(full_name);
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error occurred while retrieving shipping address.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        
        int drinkCount = 0, pastryCount = 0;
        String countQuery = "SELECT category, SUM(quantity) FROM cart_payment WHERE user_id = ? GROUP BY category";
        try (PreparedStatement pstmt = conn.prepareStatement(countQuery)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String category = rs.getString("category");
                int count = rs.getInt("SUM(quantity)");

                if ("Drinks".equalsIgnoreCase(category)) {
                    drinkCount = count;
                } else if ("Pastries".equalsIgnoreCase(category)) {
                    pastryCount = count;
                }
            }
            rs.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error occurred while retrieving category counts.", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        
        txtOrderStatus.setText("Out for Delivery!");
        this.orderID = orderId; this.totalPrice = totalPrice;
        this.drinkCount = drinkCount; this.pastryCount = pastryCount;
    }
    
    private void updateStock() {
        try {
            String inventoryQuery = "SELECT item_id, quantity, category FROM cart_payment WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(inventoryQuery)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();

                String updateStockQuery = "UPDATE inventory SET stock = stock - ? WHERE item_id = ? AND category = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateStockQuery)) {
                    while (rs.next()) {
                        int itemId = rs.getInt("item_id");
                        int quantity = rs.getInt("quantity");
                        String category = rs.getString("category");

                        updateStmt.setInt(1, quantity);
                        updateStmt.setInt(2, itemId);
                        updateStmt.setString(3, category);
                        updateStmt.executeUpdate();
                    }
                }
            }

            String cartQuery = "DELETE FROM cart_payment WHERE user_id = ?";
            try (PreparedStatement removeCartStmt = conn.prepareStatement(cartQuery)) {
                removeCartStmt.setInt(1, userId);
                removeCartStmt.executeUpdate();
            }
            
            loadDrinksTable(); loadPastriesTable();
            loadCartTable(); loadPaymentTable();
            
            txtOrderNum1.setText(""); txtOrderNum2.setText(""); txtOrderNum3.setText("");
            txtTotalAmount.setText(""); txtEnterAmount.setText("");
            txtShippingAddress.setText(""); txtComments.setText("");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to process cart and update stock. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSplitPane1 = new javax.swing.JSplitPane();
        jLayeredPane1 = new javax.swing.JLayeredPane();
        jPanel1 = new javax.swing.JPanel();
        btnHome = new javax.swing.JButton();
        btnDrinks = new javax.swing.JButton();
        btnPastry = new javax.swing.JButton();
        btnViewCart = new javax.swing.JButton();
        btnSettings = new javax.swing.JButton();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        pnlHome = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        pnlDrink = new javax.swing.JPanel();
        lblDrinks = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblDrinks = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        btnDrinkToCart = new javax.swing.JButton();
        jLabel14 = new javax.swing.JLabel();
        txtDrinkQuantity = new javax.swing.JTextField();
        pnlPastry = new javax.swing.JPanel();
        txtPastryQuantity = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblPastries = new javax.swing.JTable();
        jLabel21 = new javax.swing.JLabel();
        btnPastryToCart = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        pnlViewCart = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        tblCart = new javax.swing.JTable();
        btnRemoveItem = new javax.swing.JButton();
        btnProceedToPayment = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        pnlPayment = new javax.swing.JPanel();
        btnSubmitPayment = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        tblPayment = new javax.swing.JTable();
        txtEnterAmount = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        txtTotalAmount = new javax.swing.JTextField();
        jLabel24 = new javax.swing.JLabel();
        txtOrderNum1 = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        txtShippingAddress1 = new javax.swing.JTextField();
        btnHaventReceived = new javax.swing.JButton();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        txtCustomerName = new javax.swing.JTextField();
        txtOrderNum3 = new javax.swing.JTextField();
        txtOrderStatus = new javax.swing.JTextField();
        btnOrderReceived = new javax.swing.JButton();
        pnlReview = new javax.swing.JPanel();
        btnSkipReview = new javax.swing.JButton();
        btnSubmitReview = new javax.swing.JButton();
        jLabel26 = new javax.swing.JLabel();
        txtOrderNum2 = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        checkRate1 = new javax.swing.JCheckBox();
        checkRate2 = new javax.swing.JCheckBox();
        checkRate3 = new javax.swing.JCheckBox();
        checkRate4 = new javax.swing.JCheckBox();
        checkRate5 = new javax.swing.JCheckBox();
        jLabel28 = new javax.swing.JLabel();
        txtComments = new javax.swing.JTextField();
        jLabel29 = new javax.swing.JLabel();
        txtShippingAddress = new javax.swing.JTextField();

        javax.swing.GroupLayout jLayeredPane1Layout = new javax.swing.GroupLayout(jLayeredPane1);
        jLayeredPane1.setLayout(jLayeredPane1Layout);
        jLayeredPane1Layout.setHorizontalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jLayeredPane1Layout.setVerticalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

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

        btnViewCart.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnViewCart.setForeground(new java.awt.Color(51, 51, 51));
        btnViewCart.setText("View Cart");
        btnViewCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewCartActionPerformed(evt);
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
                    .addComponent(btnViewCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSettings, javax.swing.GroupLayout.DEFAULT_SIZE, 121, Short.MAX_VALUE))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 310, Short.MAX_VALUE)
                .addComponent(btnViewCart, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSettings, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 700));

        jLabel1.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel1.setText("Welcome to");

        jLabel3.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel3.setText("Virtual Cafe");

        jLabel4.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 15)); // NOI18N
        jLabel4.setText("After placing an order, Proceed to 'View Cart'");

        jLabel5.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 14)); // NOI18N
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/crud_project/cap.png"))); // NOI18N
        jLabel5.setText("n");

        jLabel6.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 15)); // NOI18N
        jLabel6.setText("Click 'Drinks' or 'Pastries' button to place an order");

        jLabel7.setFont(new java.awt.Font("Nirmala UI Semilight", 1, 15)); // NOI18N
        jLabel7.setText("Click 'Settings' button to see information or log out");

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
                    .addComponent(jLabel7))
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
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jTabbedPane2.addTab("Home", pnlHome);

        lblDrinks.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        lblDrinks.setText("! Drinks Menu");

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
                "Drink Image", "Drink Number", "Drink Name", "Stock Available", "Price"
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
        tblDrinks.setSelectionBackground(new java.awt.Color(106, 72, 51));
        tblDrinks.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDrinksMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblDrinks);

        jLabel12.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel12.setText("Enter Quantity to Avail :");

        btnDrinkToCart.setBackground(new java.awt.Color(199, 174, 118));
        btnDrinkToCart.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnDrinkToCart.setText("Add to Cart");
        btnDrinkToCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDrinkToCartActionPerformed(evt);
            }
        });

        jLabel14.setText("     [ i ] click the number or name of the drink you want to avail");

        txtDrinkQuantity.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtDrinkQuantity.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDrinkQuantityActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlDrinkLayout = new javax.swing.GroupLayout(pnlDrink);
        pnlDrink.setLayout(pnlDrinkLayout);
        pnlDrinkLayout.setHorizontalGroup(
            pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDrinkLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addGroup(pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                        .addComponent(lblDrinks, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlDrinkLayout.createSequentialGroup()
                            .addComponent(txtDrinkQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnDrinkToCart, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlDrinkLayout.setVerticalGroup(
            pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlDrinkLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lblDrinks)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 128, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlDrinkLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnDrinkToCart, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(txtDrinkQuantity))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Drinks Menu", pnlDrink);

        txtPastryQuantity.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N

        jLabel20.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel20.setText("! Pastries Menu");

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
                "Pastry Image", "Pastry Number", "Pastry Name", "Stock Available", "Price"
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
        jScrollPane4.setViewportView(tblPastries);

        jLabel21.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel21.setText("Enter Quantity to Avail :");

        btnPastryToCart.setBackground(new java.awt.Color(199, 174, 118));
        btnPastryToCart.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnPastryToCart.setText("Add to Cart");
        btnPastryToCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPastryToCartActionPerformed(evt);
            }
        });

        jLabel22.setText("     [ i ] click the number or name of the pastry you want to avail");

        javax.swing.GroupLayout pnlPastryLayout = new javax.swing.GroupLayout(pnlPastry);
        pnlPastry.setLayout(pnlPastryLayout);
        pnlPastryLayout.setHorizontalGroup(
            pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPastryLayout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel22)
                    .addComponent(jLabel21)
                    .addGroup(pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                        .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPastryLayout.createSequentialGroup()
                            .addComponent(txtPastryQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPastryToCart, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlPastryLayout.setVerticalGroup(
            pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlPastryLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel20)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel22)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 128, Short.MAX_VALUE)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPastryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnPastryToCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPastryQuantity, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Pastries Menu", pnlPastry);

        jLabel15.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel15.setText("! Your Cart");

        tblCart.setBackground(new java.awt.Color(199, 174, 118));
        tblCart.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblCart.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        tblCart.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Item Image", "Item Number", "Item Name", "Qty. Avail", "Price"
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
        tblCart.setSelectionBackground(new java.awt.Color(106, 72, 51));
        jScrollPane5.setViewportView(tblCart);

        btnRemoveItem.setBackground(new java.awt.Color(199, 174, 118));
        btnRemoveItem.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnRemoveItem.setText("Remove Item");
        btnRemoveItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveItemActionPerformed(evt);
            }
        });

        btnProceedToPayment.setBackground(new java.awt.Color(199, 174, 118));
        btnProceedToPayment.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnProceedToPayment.setText("Proceed to Payment");
        btnProceedToPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProceedToPaymentActionPerformed(evt);
            }
        });

        jLabel16.setText("     [ i ] click the number or name of the drink / pastry");

        javax.swing.GroupLayout pnlViewCartLayout = new javax.swing.GroupLayout(pnlViewCart);
        pnlViewCart.setLayout(pnlViewCartLayout);
        pnlViewCartLayout.setHorizontalGroup(
            pnlViewCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlViewCartLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlViewCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16)
                    .addGroup(pnlViewCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                        .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlViewCartLayout.createSequentialGroup()
                            .addComponent(btnRemoveItem)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnProceedToPayment))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlViewCartLayout.setVerticalGroup(
            pnlViewCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlViewCartLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel15)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 155, Short.MAX_VALUE)
                .addGroup(pnlViewCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRemoveItem, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnProceedToPayment, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("View Cart", pnlViewCart);

        btnSubmitPayment.setBackground(new java.awt.Color(199, 174, 118));
        btnSubmitPayment.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnSubmitPayment.setText("Submit Payment");
        btnSubmitPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitPaymentActionPerformed(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel17.setText("Total Price :");

        jLabel18.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel18.setText("! Payment");

        tblPayment.setBackground(new java.awt.Color(199, 174, 118));
        tblPayment.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        tblPayment.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        tblPayment.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Item Image", "Item Number", "Item Name", "Qty. Avail", "Price"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Byte.class, java.lang.Byte.class, java.lang.String.class, java.lang.Integer.class, java.lang.Double.class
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
        tblPayment.setSelectionBackground(new java.awt.Color(106, 72, 51));
        jScrollPane6.setViewportView(tblPayment);

        txtEnterAmount.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtEnterAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEnterAmountActionPerformed(evt);
            }
        });

        jLabel19.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel19.setText("Enter Amount to Pay :");

        txtTotalAmount.setEditable(false);
        txtTotalAmount.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtTotalAmount.setText("Php : ");
        txtTotalAmount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTotalAmountActionPerformed(evt);
            }
        });

        jLabel24.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel24.setText("Order #: ");

        txtOrderNum1.setEditable(false);
        txtOrderNum1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtOrderNum1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtOrderNum1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlPaymentLayout = new javax.swing.GroupLayout(pnlPayment);
        pnlPayment.setLayout(pnlPaymentLayout);
        pnlPaymentLayout.setHorizontalGroup(
            pnlPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPaymentLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(pnlPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19)
                    .addGroup(pnlPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 510, Short.MAX_VALUE)
                        .addComponent(jLabel18, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pnlPaymentLayout.createSequentialGroup()
                            .addComponent(txtEnterAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSubmitPayment))
                        .addGroup(pnlPaymentLayout.createSequentialGroup()
                            .addComponent(jLabel24)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtOrderNum1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel17)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(txtTotalAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        pnlPaymentLayout.setVerticalGroup(
            pnlPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlPaymentLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel18)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTotalAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17)
                    .addComponent(jLabel24)
                    .addComponent(txtOrderNum1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 96, Short.MAX_VALUE)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSubmitPayment, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEnterAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Payment", pnlPayment);

        jLabel25.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel25.setText("! Order Status");

        jLabel30.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel30.setText("Order was shipped to this address");

        txtShippingAddress1.setEditable(false);
        txtShippingAddress1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtShippingAddress1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtShippingAddress1ActionPerformed(evt);
            }
        });

        btnHaventReceived.setBackground(new java.awt.Color(199, 174, 118));
        btnHaventReceived.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnHaventReceived.setText("Haven't Receive Yet");
        btnHaventReceived.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHaventReceivedActionPerformed(evt);
            }
        });

        jLabel31.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel31.setText(" Order Status");

        jLabel32.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel32.setText(" Customer Name / Receiver");

        jLabel33.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel33.setText("Order Number");

        txtCustomerName.setEditable(false);
        txtCustomerName.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtCustomerName.setToolTipText("");
        txtCustomerName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCustomerNameActionPerformed(evt);
            }
        });

        txtOrderNum3.setEditable(false);
        txtOrderNum3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtOrderNum3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtOrderNum3ActionPerformed(evt);
            }
        });

        txtOrderStatus.setEditable(false);
        txtOrderStatus.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtOrderStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtOrderStatusActionPerformed(evt);
            }
        });

        btnOrderReceived.setBackground(new java.awt.Color(199, 174, 118));
        btnOrderReceived.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnOrderReceived.setText("Order Received");
        btnOrderReceived.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrderReceivedActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnHaventReceived)
                        .addGap(177, 177, 177)
                        .addComponent(btnOrderReceived, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtOrderNum3, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(19, 19, 19)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtOrderStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(txtCustomerName)
                            .addComponent(jLabel32, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel30, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtShippingAddress1))))
                .addGap(25, 25, 25))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel25)
                .addGap(50, 50, 50)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel33)
                    .addComponent(jLabel31))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtOrderNum3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtOrderStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel32)
                .addGap(18, 18, 18)
                .addComponent(txtCustomerName, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel30)
                .addGap(18, 18, 18)
                .addComponent(txtShippingAddress1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 276, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnOrderReceived, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHaventReceived, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Receive", jPanel2);

        btnSkipReview.setBackground(new java.awt.Color(199, 174, 118));
        btnSkipReview.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnSkipReview.setText("Skip Review");
        btnSkipReview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSkipReviewActionPerformed(evt);
            }
        });

        btnSubmitReview.setBackground(new java.awt.Color(199, 174, 118));
        btnSubmitReview.setFont(new java.awt.Font("Century Gothic", 1, 15)); // NOI18N
        btnSubmitReview.setText("Submit Review");
        btnSubmitReview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitReviewActionPerformed(evt);
            }
        });

        jLabel26.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel26.setText("Order Number");

        txtOrderNum2.setEditable(false);
        txtOrderNum2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtOrderNum2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtOrderNum2ActionPerformed(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("OCR A Extended", 1, 50)); // NOI18N
        jLabel23.setText("! Give a Review");

        jLabel27.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel27.setText("Select Rating");

        checkRate1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkRate1.setText(" 1");
        checkRate1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkRate1ActionPerformed(evt);
            }
        });

        checkRate2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkRate2.setText("2");
        checkRate2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkRate2ActionPerformed(evt);
            }
        });

        checkRate3.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkRate3.setText("3");
        checkRate3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkRate3ActionPerformed(evt);
            }
        });

        checkRate4.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkRate4.setText("4");
        checkRate4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkRate4ActionPerformed(evt);
            }
        });

        checkRate5.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        checkRate5.setText("5");
        checkRate5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkRate5ActionPerformed(evt);
            }
        });

        jLabel28.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel28.setText("Comments / Suggestions");

        txtComments.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtComments.setToolTipText("");
        txtComments.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCommentsActionPerformed(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        jLabel29.setText("Order was shipped to this address");

        txtShippingAddress.setEditable(false);
        txtShippingAddress.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        txtShippingAddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtShippingAddressActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlReviewLayout = new javax.swing.GroupLayout(pnlReview);
        pnlReview.setLayout(pnlReviewLayout);
        pnlReviewLayout.setHorizontalGroup(
            pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlReviewLayout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(pnlReviewLayout.createSequentialGroup()
                            .addComponent(btnSkipReview, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSubmitReview, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(pnlReviewLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(pnlReviewLayout.createSequentialGroup()
                                .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, 155, Short.MAX_VALUE)
                                    .addComponent(txtOrderNum2))
                                .addGap(70, 70, 70)
                                .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnlReviewLayout.createSequentialGroup()
                                        .addComponent(checkRate1)
                                        .addGap(18, 18, 18)
                                        .addComponent(checkRate2)
                                        .addGap(18, 18, 18)
                                        .addComponent(checkRate3)
                                        .addGap(18, 18, 18)
                                        .addComponent(checkRate4)
                                        .addGap(18, 18, 18)
                                        .addComponent(checkRate5))))
                            .addComponent(txtComments)
                            .addComponent(jLabel28, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel29, javax.swing.GroupLayout.DEFAULT_SIZE, 458, Short.MAX_VALUE)
                            .addComponent(txtShippingAddress))))
                .addGap(25, 25, 25))
        );
        pnlReviewLayout.setVerticalGroup(
            pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReviewLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel23)
                .addGap(50, 50, 50)
                .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel26)
                    .addComponent(jLabel27))
                .addGap(18, 18, 18)
                .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(checkRate1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(checkRate2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(checkRate3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(checkRate4, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(checkRate5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtOrderNum2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel28)
                .addGap(18, 18, 18)
                .addComponent(txtComments, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel29)
                .addGap(18, 18, 18)
                .addComponent(txtShippingAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 143, Short.MAX_VALUE)
                .addGroup(pnlReviewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSubmitReview, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSkipReview, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );

        jTabbedPane2.addTab("Review", pnlReview);

        getContentPane().add(jTabbedPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, -40, 560, 740));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtShippingAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtShippingAddressActionPerformed

    }//GEN-LAST:event_txtShippingAddressActionPerformed

    private void txtCommentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCommentsActionPerformed

    }//GEN-LAST:event_txtCommentsActionPerformed

    private void checkRate5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkRate5ActionPerformed

    }//GEN-LAST:event_checkRate5ActionPerformed

    private void checkRate4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkRate4ActionPerformed

    }//GEN-LAST:event_checkRate4ActionPerformed

    private void checkRate3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkRate3ActionPerformed

    }//GEN-LAST:event_checkRate3ActionPerformed

    private void checkRate2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkRate2ActionPerformed

    }//GEN-LAST:event_checkRate2ActionPerformed

    private void checkRate1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkRate1ActionPerformed

    }//GEN-LAST:event_checkRate1ActionPerformed

    private void txtOrderNum2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtOrderNum2ActionPerformed

    }//GEN-LAST:event_txtOrderNum2ActionPerformed
    
    private void btnSubmitReviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitReviewActionPerformed
        String comment = txtComments.getText();
        String status = "Delivered";

        if (comment.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Must write a comment before submit a review.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtComments.requestFocus();
            return;
        }

        String rating = "";
        if (checkRate1.isSelected()) rating = "1";
        if (checkRate2.isSelected()) rating = "2";
        if (checkRate3.isSelected()) rating = "3";
        if (checkRate4.isSelected()) rating = "4";
        if (checkRate5.isSelected()) rating = "5";

        int countRating = 0;
        if (checkRate1.isSelected()) countRating++;
        if (checkRate2.isSelected()) countRating++;
        if (checkRate3.isSelected()) countRating++;
        if (checkRate4.isSelected()) countRating++;
        if (checkRate5.isSelected()) countRating++;

        if (countRating == 0) {
            JOptionPane.showMessageDialog(this, "Please select any rating before submit a review.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        } else if (countRating > 1) {
            JOptionPane.showMessageDialog(this, "Only one rating can be selected.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String query = "INSERT INTO order_history (order_id, username, drink_quantity, pastry_quantity, total_price, `change`, rating, comment_review, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, orderID);
            pstmt.setString(2, username);
            pstmt.setInt(3, drinkCount);
            pstmt.setInt(4, pastryCount);
            pstmt.setDouble(5, totalPrice);
            pstmt.setDouble(6, change);
            pstmt.setString(7, rating);
            pstmt.setString(8, comment);
            pstmt.setString(9, status);
            pstmt.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Order Successful. Please order again next time.");
            
            updateStock();
            checkRate1.setSelected(false); checkRate2.setSelected(false);
            checkRate3.setSelected(false); checkRate4.setSelected(false);
            checkRate5.setSelected(false);
            jTabbedPane2.setSelectedIndex(0);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to order item. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnSubmitReviewActionPerformed
    
    private void btnSkipReviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSkipReviewActionPerformed
        String noRating = "No rating";
        String noComment = "No comment";
        String status = "Delivered";
        
        try {
            String query = "INSERT INTO order_history (order_id, username, drink_quantity, pastry_quantity, total_price, `change`, rating, comment_review, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, orderID);
            pstmt.setString(2, username);
            pstmt.setInt(3, drinkCount);
            pstmt.setInt(4, pastryCount);
            pstmt.setDouble(5, totalPrice);
            pstmt.setDouble(6, change);
            pstmt.setString(7, noRating);
            pstmt.setString(8, noComment);
            pstmt.setString(9, status);
            pstmt.executeUpdate();
            
            JOptionPane.showMessageDialog(this, "Order Successful. Please order again next time.");

            updateStock();
            jTabbedPane2.setSelectedIndex(0);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to order item. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnSkipReviewActionPerformed

    private void txtOrderNum1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtOrderNum1ActionPerformed

    }//GEN-LAST:event_txtOrderNum1ActionPerformed

    private void txtTotalAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalAmountActionPerformed

    }//GEN-LAST:event_txtTotalAmountActionPerformed

    private void txtEnterAmountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEnterAmountActionPerformed

    }//GEN-LAST:event_txtEnterAmountActionPerformed

    private void btnSubmitPaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitPaymentActionPerformed
        String enterAmount = txtEnterAmount.getText().trim();
        String totalAmount = txtTotalAmount.getText().trim();

        if (enterAmount.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please Enter any Amount for Payment.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtEnterAmount.requestFocus();
            return;
        }

        double amount = Double.parseDouble(enterAmount), total = Double.parseDouble(totalAmount);
        try {
            if (amount <= 0 || amount < total) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Your total amount to be paid is ₱" + totalAmount
                    + "\nPayment must be exact or higher than your total.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            txtEnterAmount.requestFocus();
            return;
        }
        
        this.change = amount - total;
        this.payment = Double.parseDouble(enterAmount);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to proceed with payment?", "Confirm Update",
            JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            setPaymentInfo();
            jTabbedPane2.setSelectedIndex(5);
        }
    }//GEN-LAST:event_btnSubmitPaymentActionPerformed

    private void btnProceedToPaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProceedToPaymentActionPerformed
        if (tblCart.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                "Your cart is empty.\nPlease add items to your cart before proceeding to payment.", "Cart Empty",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        
        try {
            StringBuilder deducted = new StringBuilder();
            StringBuilder deleted = new StringBuilder();
            boolean cartUpdated = false;

            for (int i = 0; i < tblCart.getRowCount(); i++) {
                int itemId = Integer.parseInt(tblCart.getValueAt(i, 1).toString());
                String itemName = tblCart.getValueAt(i, 2).toString();
                int cartQuantity = Integer.parseInt(tblCart.getValueAt(i, 3).toString());

                String query = "SELECT stock, price FROM inventory WHERE item_name = ?";
                PreparedStatement pstmt = conn.prepareStatement(query);
                pstmt.setString(1, itemName);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    int currentStock = rs.getInt("stock");
                    double price = rs.getDouble("price");

                    if (currentStock == 0) {
                        deleted.append(itemName);
                    } else if (currentStock < cartQuantity) {
                        deducted.append(itemName).append(" (Stock: ").append(currentStock)
                                .append(", In Cart: ").append(cartQuantity).append(")");
                        tblCart.setValueAt(currentStock, i, 3);
                        
                        double newPrice = price * currentStock;
                        this.totalPrice = newPrice;
                        String updateQuery = "UPDATE cart_payment SET quantity = ? AND total_price = ? WHERE item_id = ? AND user_id = ?";
                        PreparedStatement updatePstmt = conn.prepareStatement(updateQuery);
                        updatePstmt.setInt(1, currentStock);
                        updatePstmt.setDouble(2, totalPrice);
                        updatePstmt.setInt(3, itemId);
                        updatePstmt.setInt(4, userId);
                        updatePstmt.executeUpdate();
                        updatePstmt.close();
                    }
                } else {
                    deleted.append(itemName);
                }

                rs.close();
                pstmt.close();
            }

            if (deleted.length() > 0) {
                JOptionPane.showMessageDialog(this, "The following items are no longer available:\n" +
                    deleted + "\nPlease remove them from your cart.", "Item Unavailable", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (deducted.length() > 0) {
                JOptionPane.showMessageDialog(this, "The following items have insufficient stock:\n" +
                    deducted + "\nYour cart has been updated to reflect the available stock.", "Stock Updated", JOptionPane.INFORMATION_MESSAGE);
                if (cartUpdated) {
                    loadCartTable(); loadPaymentTable();
                    return;
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to validate stock. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return;
        }
        
        int choice = JOptionPane.showConfirmDialog(this,
            "Do you want to proceed with payment?", "Proceed to Payment",
            JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            setPaymentInfo();
            jTabbedPane2.setSelectedIndex(4);
        }
    }//GEN-LAST:event_btnProceedToPaymentActionPerformed

    private void btnRemoveItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveItemActionPerformed
        int selectedRow = tblCart.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a drink to delete.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int item_id = Integer.parseInt(tblCart.getValueAt(selectedRow, 1).toString());
            int quantity = Integer.parseInt(tblCart.getValueAt(selectedRow, 3).toString());

            int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this item?", "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String query = "DELETE FROM cart_payment WHERE item_id = ? AND user_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                pstmt.setInt(1, item_id);
                pstmt.setInt(2, userId);
                int rowsDeleted = pstmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "Item removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);

                loadDrinksTable();loadPastriesTable();
                loadCartTable(); loadPaymentTable();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Failed to remove the item. Please try again.", "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnRemoveItemActionPerformed

    private void btnPastryToCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPastryToCartActionPerformed
        int selectedRow = tblPastries.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to avail.");
            return;
        }
        
        try {
            int pastryId = Integer.parseInt(tblPastries.getValueAt(selectedRow, 1).toString());
            String pastryName = tblPastries.getValueAt(selectedRow, 2).toString();
            int pastryStock = Integer.parseInt(tblPastries.getValueAt(selectedRow, 3).toString());
            double pastryPrice = Double.parseDouble(tblPastries.getValueAt(selectedRow, 4).toString());

            String quantityText = txtPastryQuantity.getText();
            if (quantityText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a quantity.");
                return;
            }

            int quantity = Integer.parseInt(quantityText);

            if (quantity <= 0 || quantity > pastryStock) {
                JOptionPane.showMessageDialog(this,
                    "Invalid quantity. Please enter a value between 1 and " + pastryStock + ".", "Invalid Quantity",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            String quantityQuery = "SELECT quantity FROM cart_payment WHERE user_id = ? AND item_id = ?";
            try (PreparedStatement checkStmt = conn.prepareStatement(quantityQuery)) {
                checkStmt.setInt(1, userId);
                checkStmt.setInt(2, pastryId);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    int existingQuantity = rs.getInt("quantity");
                    int newQuantity = existingQuantity + quantity;
                    double totalPrice = pastryPrice * newQuantity;
                    
                    int totalQuantity = existingQuantity + quantity;
                    if (totalQuantity > pastryStock) {
                        JOptionPane.showMessageDialog(this, "You already " + existingQuantity + " of this item in cart.\n" +
                            "The total quantity (" + totalQuantity + ") exceeds the available stock (" + pastryStock + ").", "Stock Exceeded",
                            JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    int choice = JOptionPane.showConfirmDialog(this,
                        "The item is already in the cart.\nDo you want to add " + quantity + " more " + pastryName + "(s)?", "Item Already in Cart",
                        JOptionPane.YES_NO_OPTION);

                    if (choice == JOptionPane.YES_OPTION) {
                        String updateQuery = "UPDATE cart_payment SET quantity = ?, total_price = ? WHERE user_id = ? AND item_id = ?";
                        try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                            updateStmt.setInt(1, newQuantity);
                            updateStmt.setDouble(2, totalPrice);
                            updateStmt.setInt(3, userId);
                            updateStmt.setInt(4, pastryId);
                            updateStmt.executeUpdate();
                        }

                        JOptionPane.showMessageDialog(this,
                            "Updated " + pastryName + " quantity to " + newQuantity + " in your cart!", "Cart Updated",
                            JOptionPane.INFORMATION_MESSAGE);

                        loadCartTable(); loadPaymentTable();
                        txtPastryQuantity.setText("");
                    }
                    rs.close();
                    return;
                }
            }

            double totalPrice = pastryPrice * quantity;

            int num = 1;
            String maxNumQuery = "SELECT MAX(num) FROM cart_payment WHERE user_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(maxNumQuery)) {
                pstmt.setInt(1, userId);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    int maxNum = rs.getInt(1);
                    if (maxNum > 0) {
                        num = maxNum + 1;
                    }
                }
                rs.close();
            }

            String query = "INSERT INTO cart_payment (user_id, num, item_id, item_name, quantity, total_price, category) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, userId);
                stmt.setInt(2, num);
                stmt.setInt(3, pastryId);
                stmt.setString(4, pastryName);
                stmt.setInt(5, quantity);
                stmt.setDouble(6, totalPrice);
                stmt.setString(7, "Pastries");
                stmt.executeUpdate();
            }

            JOptionPane.showMessageDialog(this,
                "Added " + quantity + " " + pastryName + "(s) to your cart!", "Success",
                JOptionPane.INFORMATION_MESSAGE);

            loadCartTable(); loadPaymentTable();
            txtPastryQuantity.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Non-numeric character is not allowed for quantity.", "Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Database error occurred while adding the item to the cart.", "Error",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnPastryToCartActionPerformed

    private void txtDrinkQuantityActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDrinkQuantityActionPerformed

    }//GEN-LAST:event_txtDrinkQuantityActionPerformed

    private void btnDrinkToCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDrinkToCartActionPerformed
        int selectedRow = tblDrinks.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to avail.");
            return;
        }
        
        try {
            int drinkId = Integer.parseInt(tblDrinks.getValueAt(selectedRow, 1).toString());
            String drinkName = tblDrinks.getValueAt(selectedRow, 2).toString();
            int drinkStock = Integer.parseInt(tblDrinks.getValueAt(selectedRow, 3).toString());
            double drinkPrice = Double.parseDouble(tblDrinks.getValueAt(selectedRow, 4).toString());

            String quantityText = txtDrinkQuantity.getText();
            if (quantityText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a quantity.");
                return;
            }

            int quantity = Integer.parseInt(quantityText);

            if (quantity <= 0 || quantity > drinkStock) {
                JOptionPane.showMessageDialog(this,
                    "Invalid quantity. Please enter a value between 1 and " + drinkStock + ".", "Invalid Quantity",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            String quantityQuery = "SELECT quantity FROM cart_payment WHERE user_id = ? AND item_id = ?";
            try (PreparedStatement checkStmt = conn.prepareStatement(quantityQuery)) {
                checkStmt.setInt(1, userId);
                checkStmt.setInt(2, drinkId);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    int existingQuantity = rs.getInt("quantity");
                    int newQuantity = existingQuantity + quantity;
                    double totalPrice = drinkPrice * newQuantity;
                    
                    int totalQuantity = existingQuantity + quantity;
                    if (totalQuantity > drinkStock) {
                        JOptionPane.showMessageDialog(this, "You already " + existingQuantity + " of this item in cart.\n" +
                            "The total quantity (" + totalQuantity + ") exceeds the available stock (" + drinkStock + ").", "Stock Exceeded",
                            JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    int choice = JOptionPane.showConfirmDialog(this,
                        "The item is already in the cart.\nDo you want to add " + quantity + " more " + drinkName + "(s)?", "Item Already in Cart",
                        JOptionPane.YES_NO_OPTION);

                    if (choice == JOptionPane.YES_OPTION) {
                        String updateQuery = "UPDATE cart_payment SET quantity = ?, total_price = ? WHERE user_id = ? AND item_id = ?";
                        try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                            updateStmt.setInt(1, newQuantity);
                            updateStmt.setDouble(2, totalPrice);
                            updateStmt.setInt(3, userId);
                            updateStmt.setInt(4, drinkId);
                            updateStmt.executeUpdate();
                        }

                        JOptionPane.showMessageDialog(this,
                            "Updated " + drinkName + " quantity to " + newQuantity + " in your cart!", "Cart Updated",
                            JOptionPane.INFORMATION_MESSAGE);

                        loadCartTable(); loadPaymentTable();
                        txtDrinkQuantity.setText("");
                    }
                    rs.close();
                    return;
                }
            }

            double totalPrice = drinkPrice * quantity;

            int num = 1;
            String maxNumQuery = "SELECT MAX(num) FROM cart_payment WHERE user_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(maxNumQuery)) {
                pstmt.setInt(1, userId);
                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    int maxNum = rs.getInt(1);
                    if (maxNum > 0) {
                        num = maxNum + 1;
                    }
                }
                rs.close();
            }

            String query = "INSERT INTO cart_payment (user_id, num, item_id, item_name, quantity, total_price, category) VALUES (?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, userId);
                stmt.setInt(2, num);
                stmt.setInt(3, drinkId);
                stmt.setString(4, drinkName);
                stmt.setInt(5, quantity);
                stmt.setDouble(6, totalPrice);
                stmt.setString(7, "Drinks");
                stmt.executeUpdate();
            }

            JOptionPane.showMessageDialog(this,
                "Added " + quantity + " " + drinkName + "(s) to your cart!", "Success",
                JOptionPane.INFORMATION_MESSAGE);

            loadCartTable(); loadPaymentTable();
            txtDrinkQuantity.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Non-numeric character is not allowed for quantity.", "Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Database error occurred while adding the item to the cart.", "Error",
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnDrinkToCartActionPerformed

    private void tblDrinksMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDrinksMouseClicked

    }//GEN-LAST:event_tblDrinksMouseClicked

    private void btnSettingsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSettingsActionPerformed
        SettingsFrame customer = new SettingsFrame(userId);
        customer.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSettingsActionPerformed

    private void btnViewCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewCartActionPerformed
        jTabbedPane2.setSelectedIndex(3);
    }//GEN-LAST:event_btnViewCartActionPerformed

    private void btnPastryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPastryActionPerformed
        jTabbedPane2.setSelectedIndex(2);
    }//GEN-LAST:event_btnPastryActionPerformed

    private void btnDrinksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDrinksActionPerformed
        jTabbedPane2.setSelectedIndex(1);
    }//GEN-LAST:event_btnDrinksActionPerformed

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        jTabbedPane2.setSelectedIndex(0);
    }//GEN-LAST:event_btnHomeActionPerformed

    private void txtShippingAddress1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtShippingAddress1ActionPerformed

    }//GEN-LAST:event_txtShippingAddress1ActionPerformed

    private void btnHaventReceivedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHaventReceivedActionPerformed
        String message = 
            "----------------------------------------------------------------\n" +
            "                        ORDER STATUS             \n" +
            "----------------------------------------------------------------\n" +
            "Order ID: " + orderID + "\n" +
            "User ID: " + userId + "\n" +
            "----------------------------------------------------------------\n" +
            "Order Status: Out for Delivery\n" +
            "Your rider is on the way to your address.\n\n" +
            "We have contacted your rider for faster delivery.\n" +
            "We appreciate you for patiently waiting.\n" +
            "Please wait 'till it arrived. Thank you!\n" +
            "----------------------------------------------------------------";

        JOptionPane.showMessageDialog(this, message, "Order Status", JOptionPane.PLAIN_MESSAGE);
    }//GEN-LAST:event_btnHaventReceivedActionPerformed

    private void txtCustomerNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCustomerNameActionPerformed

    }//GEN-LAST:event_txtCustomerNameActionPerformed

    private void txtOrderNum3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtOrderNum3ActionPerformed

    }//GEN-LAST:event_txtOrderNum3ActionPerformed

    private void txtOrderStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtOrderStatusActionPerformed

    }//GEN-LAST:event_txtOrderStatusActionPerformed

    private void btnOrderReceivedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrderReceivedActionPerformed
        String receipt = 
            "----------------------------------------------------------------\n" +
            "                        ORDER RECEIPT              \n" +
            "----------------------------------------------------------------\n" +
            "Order ID: " + orderID + "\n" +
            "User ID: " + userId + "\n" +
            "----------------------------------------------------------------\n" +
            "Item(s) Quantity Ordered:\n" +
            "  - Drinks: " + drinkCount + "\n" +
            "  - Pastries: " + pastryCount + "\n" +
            "----------------------------------------------------------------\n" +
            String.format("Total Price:   %.2f\n", totalPrice) +
            String.format("Payment:      %.2f\n", payment) +
            String.format("Change:        %.2f\n", change) +
            "----------------------------------------------------------------\n" +
            "                   Thank you for your order!   \n" +
            "----------------------------------------------------------------";

        JOptionPane.showMessageDialog(this, receipt, "Order Receipt", JOptionPane.PLAIN_MESSAGE);
        jTabbedPane2.setSelectedIndex(6);
    }//GEN-LAST:event_btnOrderReceivedActionPerformed
     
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
            java.util.logging.Logger.getLogger(HomepageFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HomepageFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HomepageFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HomepageFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HomepageFrame(userId).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDrinkToCart;
    private javax.swing.JButton btnDrinks;
    private javax.swing.JButton btnHaventReceived;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnOrderReceived;
    private javax.swing.JButton btnPastry;
    private javax.swing.JButton btnPastryToCart;
    private javax.swing.JButton btnProceedToPayment;
    private javax.swing.JButton btnRemoveItem;
    private javax.swing.JButton btnSettings;
    private javax.swing.JButton btnSkipReview;
    private javax.swing.JButton btnSubmitPayment;
    private javax.swing.JButton btnSubmitReview;
    private javax.swing.JButton btnViewCart;
    private javax.swing.JCheckBox checkRate1;
    private javax.swing.JCheckBox checkRate2;
    private javax.swing.JCheckBox checkRate3;
    private javax.swing.JCheckBox checkRate4;
    private javax.swing.JCheckBox checkRate5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JSplitPane jSplitPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JLabel lblDrinks;
    private javax.swing.JPanel pnlDrink;
    private javax.swing.JPanel pnlHome;
    private javax.swing.JPanel pnlPastry;
    private javax.swing.JPanel pnlPayment;
    private javax.swing.JPanel pnlReview;
    private javax.swing.JPanel pnlViewCart;
    private javax.swing.JTable tblCart;
    private javax.swing.JTable tblDrinks;
    private javax.swing.JTable tblPastries;
    private javax.swing.JTable tblPayment;
    private javax.swing.JTextField txtComments;
    private javax.swing.JTextField txtCustomerName;
    private javax.swing.JTextField txtDrinkQuantity;
    private javax.swing.JTextField txtEnterAmount;
    private javax.swing.JTextField txtOrderNum1;
    private javax.swing.JTextField txtOrderNum2;
    private javax.swing.JTextField txtOrderNum3;
    private javax.swing.JTextField txtOrderStatus;
    private javax.swing.JTextField txtPastryQuantity;
    private javax.swing.JTextField txtShippingAddress;
    private javax.swing.JTextField txtShippingAddress1;
    private javax.swing.JTextField txtTotalAmount;
    // End of variables declaration//GEN-END:variables
}
