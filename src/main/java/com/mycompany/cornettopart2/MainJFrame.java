/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.cornettopart2;

import javax.swing.*;
import java.awt.*;

public class MainJFrame extends javax.swing.JFrame {
    private double currentTotal = 0.0;
    private double dailySales = 0.0;
    
    private String[] productNames = new String[20];  //Max 20 items
    private int[] quantities = new int[20];
    private JPanel[] orderPanels = new JPanel[20];
    private int itemCount = 0;  //tig track kung pila ka unique item
    
    //sales tracking:
    private String[] soldProductNames = new String[1000];  //max 1000 sales per day
    private int[] soldQuantities = new int[1000];
    private double[] soldPrices = new double[1000];
    private int salesCount = 0;
    
    public MainJFrame() {
        initComponents();
        setSize(1070, 700);     
        setLocationRelativeTo(null); //i center ang window
        setResizable(false);     
        
        setComponentsState(false);
    }
    
    
    //Helper Methods
    private void addToOrder(String productName, double price) {
        String qtyStr = JOptionPane.showInputDialog(null, "Enter quantity for " + productName + ":");
        if (qtyStr == null){ 
            return;
        }
            
        int qty = Integer.parseInt(qtyStr);
        if (qty <= 0) {
            JOptionPane.showMessageDialog(null, "Quantity must be at least 1!");
            return;
        }

        addNewOrderItem(productName, price, qty);
        updateOrderTotal();
    }
    
    //OrderPanel
    private void addNewOrderItem(String productName, double price, int quantity) {
        boolean found = false;
        int foundIndex = -1;

        //if it already exists || productNames [macha, cookies & cream, chocolate]
        for (int i = 0; i < itemCount; i++) {
            if (productNames[i].equals(productName)) {
                found = true;
                foundIndex = i;
                break;
            }
        }

        if (found) {
            //just update ang existing
            quantities[foundIndex] = quantities[foundIndex] + quantity;
            orderListPanel.remove(orderPanels[foundIndex]);
            orderPanels[foundIndex] = createOrderItemPanel(productName, price, quantities[foundIndex]);
            orderListPanel.add(orderPanels[foundIndex], foundIndex * 2); // *2 because of the rigid areas
        } else {
            //add --- productNames x quantities (Matcha x 3, )
            productNames[itemCount] = productName;
            quantities[itemCount] = quantity;
            JPanel itemPanel = createOrderItemPanel(productName, price, quantity);
            orderPanels[itemCount] = itemPanel;
            itemCount++;

            orderListPanel.add(itemPanel);
            orderListPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        }

        orderListPanel.revalidate();
        orderListPanel.repaint();
        updateOrderTotal();
    }
    
    public void updateOrderTotal() {
        currentTotal = 0.0;

        for (int i = 0; i < itemCount; i++) {
            String productName = productNames[i];
            int quantity = quantities[i];
            double price = getPriceForProduct(productName);
            currentTotal = currentTotal + (price * quantity);
        }

        totalPlaceholder.setText("₱" + String.format("%.2f", currentTotal));
    }
        
    //minus & plus buttons
    private void updateQuantity(String productName, int change) {
        for (int i = 0; i < itemCount; i++) {
            if (productNames[i].equals(productName)) {
                int currentQty = quantities[i];
                int newQty = currentQty + change;

                quantities[i] = newQty;
                updateOrderTotal();
                break;
            }
        }
    }

    private double getPriceForProduct(String productName) {
        if (productName.equals("Chocolate")) return 25.0;
        if (productName.equals("Cookies and Cream")) return 25.0;
        if (productName.equals("Vanilla")) return 25.0;
        if (productName.equals("Ube Caramel")) return 25.0;
        if (productName.equals("Rocky Road")) return 25.0;
        if (productName.equals("Banana Split")) return 30.0;
        if (productName.equals("White Rose")) return 45.0;
        if (productName.equals("White Chocolate Disc")) return 35.0;
        if (productName.equals("Milky Choco Almond Disc")) return 35.0;
        if (productName.equals("Apple Crumble Disc")) return 35.0;
        if (productName.equals("Black Choco Cookie Disc")) return 35.0;
        if (productName.equals("Matcha Crumble Disc")) return 35.0;
        return 0.0;
    }
    
    
    private void setComponentsState(boolean paymentSuccessful) {
        boolean componentsEnabled = !paymentSuccessful;

        //Original flavors
        chocolateButton.setEnabled(componentsEnabled);
        cookiesCreamButton.setEnabled(componentsEnabled);
        vanillaButton.setEnabled(componentsEnabled);
        ubeCaramelButton.setEnabled(componentsEnabled);
        rockyRoadButton.setEnabled(componentsEnabled);
        bananaSplitButton.setEnabled(componentsEnabled);
        whiteRoseButton.setEnabled(componentsEnabled);

        // Disc flavors
        whiteDiscButton.setEnabled(componentsEnabled);
        chocoAlmondDiscButton.setEnabled(componentsEnabled);
        appleDiscButton.setEnabled(componentsEnabled);
        blackDiscButton.setEnabled(componentsEnabled);
        matchaDiscButton.setEnabled(componentsEnabled);

        // Payment section
        payButton.setEnabled(componentsEnabled);
        cashTextField.setEnabled(componentsEnabled);
        cancelButton.setEnabled(componentsEnabled);

        //Next Costumer button (opposite logic)
        nextButton.setEnabled(paymentSuccessful);

        //visual styles (for UI purposes)
        if (paymentSuccessful) {
            nextButton.setBackground(Color.RED);
            nextButton.setForeground(Color.WHITE);
            cashTextField.setBackground(Color.LIGHT_GRAY);
            payButton.setBackground(Color.LIGHT_GRAY);
        } else {
            nextButton.setBackground(null);
            nextButton.setForeground(Color.GRAY);
            cashTextField.setBackground(Color.WHITE);
            payButton.setBackground(Color.RED);
            payButton.setForeground(Color.WHITE);
        }
        

        //feedback
        if (paymentSuccessful) {
            JOptionPane.showMessageDialog(null, 
                "Click 'Next Customer' to start new order");
        }
    }
    
    
    private void disableOrderItems() {
        for (int i = 0; i < itemCount; i++) {
            JPanel itemPanel = orderPanels[i];
            if (itemPanel != null) {
                disableAllComponentsInPanel(itemPanel);
            }
        }
    }

    private void disableAllComponentsInPanel(Container container) {
        //get all stuff in this panel
        Component[] components = container.getComponents();

        for (int i = 0; i < components.length; i++) {
            Component comp = components[i];

            if (comp instanceof JButton) {
                JButton button = (JButton) comp;
                button.setEnabled(false);
                button.setBackground(Color.LIGHT_GRAY);
            } 
            else if (comp instanceof JTextField) {
                JTextField textField = (JTextField) comp;
                textField.setEnabled(false);
                textField.setBackground(Color.LIGHT_GRAY);
            }
            //check inside too
            else if (comp instanceof Container) {
                disableAllComponentsInPanel((Container) comp);
            }
        }
    }
    

    private void trackPaidOrder() {
        for (int i = 0; i < itemCount; i++) {
            soldProductNames[salesCount] = productNames[i];
            soldQuantities[salesCount] = quantities[i];
            soldPrices[salesCount] = getPriceForProduct(productNames[i]);
            salesCount++;
        }
    }
    
    private void generateReceipt() {
        JTextArea receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new java.awt.Font("Monospaced", Font.PLAIN, 12));

        receiptArea.append("============= CORNETTO RECEIPT =============\n");
        receiptArea.append("Date: " + java.time.LocalDateTime.now() + "\n\n");

        for (int i = 0; i < itemCount; i++) {
            String productName = productNames[i];
            int quantity = quantities[i];
            double price = getPriceForProduct(productName);
            double subtotal = price * quantity;

            receiptArea.append(String.format("%-25s x%-2d     ₱%.2f%n", 
                productName, quantity, subtotal));
        }

        receiptArea.append("\n____________________________________________\n");
        receiptArea.append(String.format("TOTAL: %22s     ₱%.2f%n", "", currentTotal));

        double cash = Double.parseDouble(cashTextField.getText());
        double change = cash - currentTotal;

        receiptArea.append(String.format("CASH: %23s     ₱%.2f%n", "", cash));
        receiptArea.append(String.format("CHANGE: %21s     ₱%.2f%n", "", change));

        receiptArea.append("____________________________________________\n");
        receiptArea.append("Thank you for your purchase!");

        JOptionPane.showMessageDialog(null, receiptArea);
    }
    
    private void resetOrder() {
        currentTotal = 0.0;
        totalPlaceholder.setText("₱0.00");
        changePlaceholder.setText("₱0.00");
        cashTextField.setText("");

        for (int i = 0; i < itemCount; i++) {
            productNames[i] = null;
            quantities[i] = 0;
            orderPanels[i] = null;
        }
        itemCount = 0;

        orderListPanel.removeAll();
        orderListPanel.revalidate();
        orderListPanel.repaint();
    }
    
    //=JPanel=
    private JPanel createOrderItemPanel(String productName, double price, int quantity) {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(0, 0));
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.BLACK, 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        mainPanel.setPreferredSize(new Dimension(310, 70));
        mainPanel.setMaximumSize(new Dimension(310, 70));
        
        //panel sa left side sa mainPanel (remove, image, product name & price)
        JPanel leftPanel = new JPanel(new BorderLayout(5, 0));

        JButton removeBtn = new JButton("X");
        removeBtn.setForeground(Color.WHITE);
        removeBtn.setBackground(Color.RED);
        removeBtn.setOpaque(true);
        removeBtn.setBorderPainted(false);
        removeBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        removeBtn.setPreferredSize(new Dimension(25, 50));
        removeBtn.setMinimumSize(new Dimension(25, 50));
        removeBtn.setMaximumSize(new Dimension(25, 50));
        removeBtn.setMargin(new Insets(0, 0, 0, 0));
        
        JPanel imageNamePanel = new JPanel(new BorderLayout(5, 0));
        
        JLabel imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(50, 50));
        if (productName.equals("Chocolate")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Chocolate.jpg"));
        } else if (productName.equals("Cookies and Cream")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Cookies & Cream.jpg"));
        } else if (productName.equals("Vanilla")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Vanilla.jpg"));
        } else if (productName.equals("Ube Caramel")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Ube Caramel.jpg"));
        } else if (productName.equals("Rocky Road")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Rocky Road.jpg"));
        } else if (productName.equals("Banana Split")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Banana Split.jpg"));
        } else if (productName.equals("White Rose")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\White Rose.jpg"));
        } else if (productName.equals("White Chocolate Disc")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\White Chocolate Disc.jpg"));
        } else if (productName.equals("Milky Choco Almond Disc")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Milky Choco Almond Disc.jpg"));
        } else if (productName.equals("Apple Crumble Disc")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Apple Crumble Disc.jpg"));
        } else if (productName.equals("Black Choco Cookie Disc")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Black Choco Cookie.jpg"));
        } else if (productName.equals("Matcha Crumble Disc")) {
            imageLabel.setIcon(new ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\panel_images\\Matcha Crumble Disc.jpg"));
        } else {
            imageLabel.setText("IMG");
            imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            imageLabel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        }

        JLabel nameLabel = new JLabel("<html><b>" + productName + "</b><br>₱" + String.format("%.2f", price) + "</html>");
        
        imageNamePanel.add(imageLabel, BorderLayout.WEST);
        imageNamePanel.add(nameLabel, BorderLayout.CENTER);
        
        leftPanel.add(removeBtn, BorderLayout.WEST);
        leftPanel.add(imageNamePanel, BorderLayout.CENTER);
        
        //panel sa right side (minus, qty, plus, total)
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        
        JPanel quantityPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        
        JButton minusBtn = new JButton("-");
        minusBtn.setPreferredSize(new Dimension(30, 25));
        minusBtn.setMargin(new Insets(0, 0, 0, 0));
        if (quantity <= 1) {
            minusBtn.setEnabled(false);
            minusBtn.setBackground(Color.LIGHT_GRAY);
        } else {
            minusBtn.setEnabled(true);
            minusBtn.setBackground(null);
        }

        JTextField qtyField = new JTextField(String.valueOf(quantity), 3);
        qtyField.setHorizontalAlignment(JTextField.CENTER);
        qtyField.setPreferredSize(new Dimension(40, 25));
        
        JButton plusBtn = new JButton("+");
        plusBtn.setPreferredSize(new Dimension(30, 25));
        plusBtn.setMargin(new Insets(0, 0, 0, 0));
        
        quantityPanel.add(minusBtn);
        quantityPanel.add(qtyField);
        quantityPanel.add(plusBtn);
        
        JLabel totalLabel = new JLabel("₱" + String.format("%.2f", price * quantity));
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        totalLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        rightPanel.add(quantityPanel);
        rightPanel.add(Box.createVerticalStrut(2)); //small space
        rightPanel.add(totalLabel);

        mainPanel.add(leftPanel, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);

        final JTextField finalQtyField = qtyField;
        final JLabel finalTotalLabel = totalLabel;
        
        //-Action Listeners-
        minusBtn.addActionListener(e -> {
            updateQuantity(productName, -1);
            //update the display
            for (int i = 0; i < itemCount; i++) {
                if (productNames[i].equals(productName)) {
                    finalQtyField.setText(String.valueOf(quantities[i]));
                    double newTotal = getPriceForProduct(productName) * quantities[i];
                    finalTotalLabel.setText("₱" + String.format("%.2f", newTotal));

                    //disable minus button if quantity is 1
                    if (quantities[i] <= 1) {
                        minusBtn.setEnabled(false);
                        minusBtn.setBackground(Color.LIGHT_GRAY);
                    } else {
                        minusBtn.setEnabled(true);
                        minusBtn.setBackground(null);
                    }
                    break;
                }
            }
        });
        
        
        qtyField.addActionListener((var e) -> {
            String text = qtyField.getText();

            int newQty = Integer.parseInt(text);

            //validation
            if (newQty < 1){
                newQty = 1;
            }
            if (newQty > 9999) {
                newQty = 9999;
            }

            //update textfield
            qtyField.setText(String.valueOf(newQty));

            //find the item ayha i update ang quantity
            for (int i = 0; i < itemCount; i++) {
                if (productNames[i].equals(productName)) {
                    quantities[i] = newQty;
                    break;
                }
            }

            updateOrderTotal();
            
            minusBtn.setEnabled(newQty > 1);

            //update total label sa each flavors or items
            double newItemTotal = getPriceForProduct(productName) * newQty;
            totalLabel.setText("₱" + String.format("%.2f", newItemTotal));
        });
        

        plusBtn.addActionListener(e -> {
            updateQuantity(productName, 1);
            // Update the display
            for (int i = 0; i < itemCount; i++) {
                if (productNames[i].equals(productName)) {
                    finalQtyField.setText(String.valueOf(quantities[i]));
                    double newTotal = getPriceForProduct(productName) * quantities[i];
                    finalTotalLabel.setText("₱" + String.format("%.2f", newTotal));

                    //Always enable minus button when adding
                    minusBtn.setEnabled(true);
                    minusBtn.setBackground(null);
                    break;
                }
            }
        });
        
        
        removeBtn.addActionListener(e -> {
            for (int i = 0; i < itemCount; i++) {
                if (orderPanels[i] == mainPanel) {
                    for (int j = i; j < itemCount - 1; j++) {
                        productNames[j] = productNames[j + 1];
                        quantities[j] = quantities[j + 1];
                        orderPanels[j] = orderPanels[j + 1];
                    }

                    productNames[itemCount - 1] = null;
                    quantities[itemCount - 1] = 0;
                    orderPanels[itemCount - 1] = null;
                    itemCount--;

                    int panelIndex = i * 2;
                    orderListPanel.remove(panelIndex);
                    orderListPanel.remove(panelIndex);

                    orderListPanel.revalidate();
                    orderListPanel.repaint();
                    updateOrderTotal();
                    break;
                }
            }
        });

        return mainPanel;
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jButton13 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        jTextField2 = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jButton15 = new javax.swing.JButton();
        jButton16 = new javax.swing.JButton();
        jTextField3 = new javax.swing.JTextField();
        leftPanel = new javax.swing.JPanel();
        logoPanel = new javax.swing.JLabel();
        menuTabbedPane1 = new javax.swing.JTabbedPane();
        classicScrollPane = new javax.swing.JScrollPane();
        classicPanel = new javax.swing.JPanel();
        chocolateButton = new javax.swing.JButton();
        cookiesCreamButton = new javax.swing.JButton();
        vanillaButton = new javax.swing.JButton();
        ubeCaramelButton = new javax.swing.JButton();
        rockyRoadButton = new javax.swing.JButton();
        bananaSplitButton = new javax.swing.JButton();
        whiteRoseButton = new javax.swing.JButton();
        discScrollPane = new javax.swing.JScrollPane();
        diskPanel = new javax.swing.JPanel();
        whiteDiscButton = new javax.swing.JButton();
        chocoAlmondDiscButton = new javax.swing.JButton();
        appleDiscButton = new javax.swing.JButton();
        blackDiscButton = new javax.swing.JButton();
        matchaDiscButton = new javax.swing.JButton();
        rightPanel = new javax.swing.JPanel();
        topLabel = new javax.swing.JLabel();
        paymentPanel = new javax.swing.JPanel();
        totalLabel = new javax.swing.JLabel();
        totalPlaceholder = new javax.swing.JLabel();
        cashLabel = new javax.swing.JLabel();
        cashTextField = new javax.swing.JTextField();
        changeLabel = new javax.swing.JLabel();
        changePlaceholder = new javax.swing.JLabel();
        payButton = new javax.swing.JButton();
        cancelButton = new javax.swing.JButton();
        nextButton = new javax.swing.JButton();
        salesButton = new javax.swing.JButton();
        orderListScrollPane = new javax.swing.JScrollPane();
        orderListPanel = new javax.swing.JPanel();

        jPanel3.setMaximumSize(new java.awt.Dimension(339, 102));
        jPanel3.setMinimumSize(new java.awt.Dimension(339, 102));

        jLabel8.setText("IMG");
        jLabel8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel9.setText("Product Name");

        jLabel10.setForeground(new java.awt.Color(255, 0, 0));
        jLabel10.setText("₱0.00");

        jButton13.setText("-");
        jButton13.setIconTextGap(0);
        jButton13.setMargin(new java.awt.Insets(0, 0, 0, 0));

        jButton14.setText("+");
        jButton14.setIconTextGap(0);
        jButton14.setMargin(new java.awt.Insets(0, 0, 0, 0));
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });

        jTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField2.setText("1");

        jPanel4.setMaximumSize(new java.awt.Dimension(339, 102));
        jPanel4.setMinimumSize(new java.awt.Dimension(339, 102));

        jLabel11.setText("IMG");
        jLabel11.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel12.setText("Product Name");

        jLabel13.setForeground(new java.awt.Color(255, 0, 0));
        jLabel13.setText("₱0.00");

        jButton15.setText("-");
        jButton15.setIconTextGap(0);
        jButton15.setMargin(new java.awt.Insets(0, 0, 0, 0));

        jButton16.setText("+");
        jButton16.setIconTextGap(0);
        jButton16.setMargin(new java.awt.Insets(0, 0, 0, 0));
        jButton16.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton16ActionPerformed(evt);
            }
        });

        jTextField3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jTextField3.setText("1");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(0, 89, Short.MAX_VALUE)
                        .addComponent(jButton15, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton16, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton15, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton16, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(0, 89, Short.MAX_VALUE)
                        .addComponent(jButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton13, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton14, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setPreferredSize(new java.awt.Dimension(1200, 650));
        setResizable(false);

        leftPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        leftPanel.setPreferredSize(new java.awt.Dimension(700, 700));
        leftPanel.setLayout(new java.awt.BorderLayout());

        logoPanel.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\logo.jpg")); // NOI18N
        logoPanel.setPreferredSize(new java.awt.Dimension(124, 90));
        leftPanel.add(logoPanel, java.awt.BorderLayout.PAGE_START);

        menuTabbedPane1.setForeground(new java.awt.Color(51, 51, 51));
        menuTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        menuTabbedPane1.setMaximumSize(new java.awt.Dimension(500, 550));
        menuTabbedPane1.setMinimumSize(new java.awt.Dimension(700, 650));
        menuTabbedPane1.setPreferredSize(new java.awt.Dimension(500, 505));

        classicScrollPane.setBackground(new java.awt.Color(204, 204, 204));
        classicScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        classicPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 6, 0, 20));

        chocolateButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Chocolate.jpg")); // NOI18N
        chocolateButton.setPreferredSize(new java.awt.Dimension(215, 220));
        chocolateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chocolateButtonActionPerformed(evt);
            }
        });

        cookiesCreamButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Cookies & Cream.jpg")); // NOI18N
        cookiesCreamButton.setPreferredSize(new java.awt.Dimension(215, 220));
        cookiesCreamButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cookiesCreamButtonActionPerformed(evt);
            }
        });

        vanillaButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Vanilla.jpg")); // NOI18N
        vanillaButton.setPreferredSize(new java.awt.Dimension(215, 220));
        vanillaButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vanillaButtonActionPerformed(evt);
            }
        });

        ubeCaramelButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Ube Caramel.jpg")); // NOI18N
        ubeCaramelButton.setPreferredSize(new java.awt.Dimension(215, 220));
        ubeCaramelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ubeCaramelButtonActionPerformed(evt);
            }
        });

        rockyRoadButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Rocky Road.jpg")); // NOI18N
        rockyRoadButton.setPreferredSize(new java.awt.Dimension(215, 220));
        rockyRoadButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rockyRoadButtonActionPerformed(evt);
            }
        });

        bananaSplitButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Banana Split.jpg")); // NOI18N
        bananaSplitButton.setToolTipText("");
        bananaSplitButton.setPreferredSize(new java.awt.Dimension(215, 220));
        bananaSplitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bananaSplitButtonActionPerformed(evt);
            }
        });

        whiteRoseButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\White Rose.jpg")); // NOI18N
        whiteRoseButton.setPreferredSize(new java.awt.Dimension(215, 220));
        whiteRoseButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                whiteRoseButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout classicPanelLayout = new javax.swing.GroupLayout(classicPanel);
        classicPanel.setLayout(classicPanelLayout);
        classicPanelLayout.setHorizontalGroup(
            classicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(classicPanelLayout.createSequentialGroup()
                .addGroup(classicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(whiteRoseButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(classicPanelLayout.createSequentialGroup()
                        .addComponent(chocolateButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cookiesCreamButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(vanillaButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(classicPanelLayout.createSequentialGroup()
                        .addComponent(ubeCaramelButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(rockyRoadButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(bananaSplitButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        classicPanelLayout.setVerticalGroup(
            classicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(classicPanelLayout.createSequentialGroup()
                .addGroup(classicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(chocolateButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cookiesCreamButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(vanillaButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(classicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ubeCaramelButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rockyRoadButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bananaSplitButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(whiteRoseButton, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        classicScrollPane.setViewportView(classicPanel);

        menuTabbedPane1.addTab("Cornetto Classic", classicScrollPane);

        discScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        diskPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 6, 0, 20));

        whiteDiscButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\White Chocolate Disc.jpg")); // NOI18N
        whiteDiscButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                whiteDiscButtonActionPerformed(evt);
            }
        });

        chocoAlmondDiscButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Milky Choco Almond Disc.jpg")); // NOI18N
        chocoAlmondDiscButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chocoAlmondDiscButtonActionPerformed(evt);
            }
        });

        appleDiscButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Apple Crumble Disc.jpg")); // NOI18N
        appleDiscButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                appleDiscButtonActionPerformed(evt);
            }
        });

        blackDiscButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Black Choco Cookie.jpg")); // NOI18N
        blackDiscButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                blackDiscButtonActionPerformed(evt);
            }
        });

        matchaDiscButton.setIcon(new javax.swing.ImageIcon("C:\\Users\\jabby\\OneDrive\\Desktop\\Chozen\\Codes\\NepoBabiesCornetto\\src\\images\\Matcha Crumble Disc.jpg")); // NOI18N
        matchaDiscButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                matchaDiscButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout diskPanelLayout = new javax.swing.GroupLayout(diskPanel);
        diskPanel.setLayout(diskPanelLayout);
        diskPanelLayout.setHorizontalGroup(
            diskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(diskPanelLayout.createSequentialGroup()
                .addGroup(diskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(diskPanelLayout.createSequentialGroup()
                        .addComponent(whiteDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chocoAlmondDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(appleDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(diskPanelLayout.createSequentialGroup()
                        .addComponent(blackDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(matchaDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        diskPanelLayout.setVerticalGroup(
            diskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(diskPanelLayout.createSequentialGroup()
                .addGroup(diskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(whiteDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chocoAlmondDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(appleDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(diskPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(blackDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(matchaDiscButton, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        discScrollPane.setViewportView(diskPanel);

        menuTabbedPane1.addTab("Cornetto Disc", discScrollPane);

        leftPanel.add(menuTabbedPane1, java.awt.BorderLayout.CENTER);

        rightPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        rightPanel.setForeground(new java.awt.Color(51, 51, 51));
        rightPanel.setPreferredSize(new java.awt.Dimension(344, 700));
        rightPanel.setLayout(new java.awt.BorderLayout());

        topLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        topLabel.setForeground(new java.awt.Color(51, 51, 51));
        topLabel.setText("Order Details ");
        topLabel.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 7, 1, 1));
        topLabel.setName(""); // NOI18N
        topLabel.setPreferredSize(new java.awt.Dimension(41, 50));
        rightPanel.add(topLabel, java.awt.BorderLayout.PAGE_START);

        paymentPanel.setPreferredSize(new java.awt.Dimension(342, 280));

        totalLabel.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        totalLabel.setForeground(new java.awt.Color(255, 0, 0));
        totalLabel.setText("Total:");

        totalPlaceholder.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        totalPlaceholder.setForeground(new java.awt.Color(51, 51, 51));
        totalPlaceholder.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        totalPlaceholder.setText("₱0.00");

        cashLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cashLabel.setForeground(new java.awt.Color(51, 51, 51));
        cashLabel.setText("Cash:");

        cashTextField.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        cashTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cashTextFieldActionPerformed(evt);
            }
        });

        changeLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        changeLabel.setForeground(new java.awt.Color(51, 51, 51));
        changeLabel.setText("Change:");

        changePlaceholder.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        changePlaceholder.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        changePlaceholder.setText("₱0.00");

        payButton.setBackground(new java.awt.Color(255, 0, 0));
        payButton.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        payButton.setForeground(new java.awt.Color(255, 255, 255));
        payButton.setText("PAY");
        payButton.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        payButton.setPreferredSize(new java.awt.Dimension(285, 45));
        payButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                payButtonActionPerformed(evt);
            }
        });

        cancelButton.setBackground(new java.awt.Color(0, 0, 0));
        cancelButton.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 30)); // NOI18N
        cancelButton.setForeground(new java.awt.Color(242, 242, 242));
        cancelButton.setText("X");
        cancelButton.setMargin(new java.awt.Insets(0, 14, 0, 14));
        cancelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });

        nextButton.setBackground(new java.awt.Color(255, 0, 0));
        nextButton.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        nextButton.setForeground(new java.awt.Color(242, 242, 242));
        nextButton.setText("Next Customer");
        nextButton.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        nextButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextButtonActionPerformed(evt);
            }
        });

        salesButton.setBackground(new java.awt.Color(0, 0, 0));
        salesButton.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        salesButton.setForeground(new java.awt.Color(242, 242, 242));
        salesButton.setText("Sales Today");
        salesButton.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        salesButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout paymentPanelLayout = new javax.swing.GroupLayout(paymentPanel);
        paymentPanel.setLayout(paymentPanelLayout);
        paymentPanelLayout.setHorizontalGroup(
            paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nextButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(salesButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(paymentPanelLayout.createSequentialGroup()
                        .addGap(0, 1, Short.MAX_VALUE)
                        .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(paymentPanelLayout.createSequentialGroup()
                                .addComponent(cancelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addComponent(payButton, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(paymentPanelLayout.createSequentialGroup()
                                .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(paymentPanelLayout.createSequentialGroup()
                                        .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(totalLabel)
                                            .addComponent(cashLabel))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paymentPanelLayout.createSequentialGroup()
                                        .addComponent(changeLabel)
                                        .addGap(158, 158, 158)))
                                .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(changePlaceholder)
                                    .addComponent(totalPlaceholder)
                                    .addComponent(cashTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 2, Short.MAX_VALUE)))
                .addContainerGap())
        );
        paymentPanelLayout.setVerticalGroup(
            paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(totalLabel)
                    .addComponent(totalPlaceholder))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cashTextField)
                    .addComponent(cashLabel))
                .addGap(2, 2, 2)
                .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(changeLabel)
                    .addComponent(changePlaceholder))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cancelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(payButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(nextButton, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(salesButton, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3))
        );

        rightPanel.add(paymentPanel, java.awt.BorderLayout.PAGE_END);

        orderListScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        orderListPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(3, 3, 3, 20));
        orderListPanel.setLayout(new javax.swing.BoxLayout(orderListPanel, javax.swing.BoxLayout.Y_AXIS));
        orderListScrollPane.setViewportView(orderListPanel);

        rightPanel.add(orderListScrollPane, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(leftPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rightPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(leftPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rightPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cashTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cashTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cashTextFieldActionPerformed

    private void payButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_payButtonActionPerformed
        if (currentTotal <= 0) {
            JOptionPane.showMessageDialog(null, "Please add items to order first!");
            return;
        }
        
        String cashText = cashTextField.getText();
        if (cashText.equals("")) {
            JOptionPane.showMessageDialog(null, "Please enter cash amount!");
            return;
        }


        double cash = Double.parseDouble(cashTextField.getText());
        double change = cash - currentTotal;

        if (change < 0) {
            JOptionPane.showMessageDialog(null, "Insufficient cash!");
        } else {
            changePlaceholder.setText("₱" + String.format("%.2f", change));

            trackPaidOrder();
            dailySales += currentTotal;

            //Generate receipt
            generateReceipt();

            disableOrderItems(); 
            setComponentsState(true); 
        }
    }//GEN-LAST:event_payButtonActionPerformed

    private void nextButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextButtonActionPerformed
        resetOrder();
        setComponentsState(false);
    }//GEN-LAST:event_nextButtonActionPerformed

    private void salesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesButtonActionPerformed
        // Define all flavors manually with their categories and prices
        String[] flavorNames = {
            "Chocolate", "Cookies and Cream", "Vanilla", "Ube Caramel", "Rocky Road", 
            "Banana Split", "White Rose", "White Chocolate Disc", "Milky Choco Almond Disc", 
            "Apple Crumble Disc", "Black Choco Cookie Disc", "Matcha Crumble Disc"
        };

        String[] categories = {
            "Original", "Original", "Original", "Original", "Original", "Original", "Original",
            "Disc", "Disc", "Disc", "Disc", "Disc"
        };

        double[] prices = {
            25.0, 25.0, 25.0, 25.0, 25.0, 30.0, 45.0,
            35.0, 35.0, 35.0, 35.0, 35.0
        };

        // Initialize quantities for all flavors to zero
        int[] quantities = new int[12];
        for (int i = 0; i < 12; i++) {
            quantities[i] = 0;
        }

        // Fill in actual sales data
        for (int i = 0; i < salesCount; i++) {
            String soldName = soldProductNames[i];
            int soldQty = soldQuantities[i];

            // Find which flavor was sold
            for (int j = 0; j < 12; j++) {
                if (flavorNames[j].equals(soldName)) {
                    quantities[j] = quantities[j] + soldQty;
                    break;
                }
            }
        }

        // Build sales report
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 12));

        textArea.append("           CORNETTO DAILY SALES REPORT\n");
        textArea.append("=====================================================\n");

        double grandTotal = 0.0;
        int totalQty = 0;

        // ORIGINAL FLAVORS SECTION
        textArea.append("ORIGINAL FLAVORS:\n");
        textArea.append(String.format("%-28s %4s   %10s\n", "FLAVOR", "QTY", "SALES"));
        textArea.append("-----------------------------------------------------\n");

        double originalTotal = 0.0;
        int originalQty = 0;

        // Display Original flavors in order (they're already grouped in our arrays)
        for (int i = 0; i < 7; i++) {
            String name = flavorNames[i];
            double price = prices[i];
            int qty = quantities[i];
            double sales = price * qty;

            originalTotal = originalTotal + sales;
            originalQty = originalQty + qty;

            textArea.append(String.format("%-28s %4d     ₱%8.2f\n", name, qty, sales));
        }

        textArea.append(String.format("%-28s %4d     ₱%8.2f\n", "ORIGINAL SUBTOTAL:", originalQty, originalTotal));
        textArea.append("-----------------------------------------------------\n-----------------------------------------------------\n");

        // DISC FLAVORS SECTION
        textArea.append("DISC FLAVORS:\n");
        textArea.append(String.format("%-28s %4s   %10s\n", "FLAVOR", "QTY", "SALES"));
        textArea.append("-----------------------------------------------------\n");

        double discTotal = 0.0;
        int discQty = 0;

        // Display Disc flavors (positions 7-11 in our arrays)
        for (int i = 7; i < 12; i++) {
            String name = flavorNames[i];
            double price = prices[i];
            int qty = quantities[i];
            double sales = price * qty;

            discTotal = discTotal + sales;
            discQty = discQty + qty;

            textArea.append(String.format("%-28s %4d     ₱%8.2f\n", name, qty, sales));
        }

        textArea.append(String.format("%-28s %4d     ₱%8.2f\n", "DISC SUBTOTAL:", discQty, discTotal));
        textArea.append("\n");

        // GRAND TOTAL
        grandTotal = originalTotal + discTotal;
        totalQty = originalQty + discQty;

        textArea.append("=====================================================\n");
        textArea.append(String.format("%-28s %4d\n", "TOTAL ITEMS SOLD:", totalQty));
        textArea.append(String.format("%-33s     ₱%8.2f\n", "GRAND TOTAL:", grandTotal));
        textArea.append("=====================================================\n");

        JOptionPane.showMessageDialog(null, textArea);
    }//GEN-LAST:event_salesButtonActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        //ghost button ma'am
    }//GEN-LAST:event_jButton14ActionPerformed

    private void jButton16ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton16ActionPerformed
        //dili namo ma tanggal (gray area)
    }//GEN-LAST:event_jButton16ActionPerformed

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelButtonActionPerformed
        resetOrder();
    }//GEN-LAST:event_cancelButtonActionPerformed

    private void chocolateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chocolateButtonActionPerformed
        addToOrder("Chocolate", 25.0);
    }//GEN-LAST:event_chocolateButtonActionPerformed

    private void cookiesCreamButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cookiesCreamButtonActionPerformed
        addToOrder("Cookies and Cream", 25.0);
    }//GEN-LAST:event_cookiesCreamButtonActionPerformed

    private void vanillaButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vanillaButtonActionPerformed
        addToOrder("Vanilla", 25.0);
    }//GEN-LAST:event_vanillaButtonActionPerformed

    private void ubeCaramelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ubeCaramelButtonActionPerformed
        addToOrder("Ube Caramel", 25.0);
    }//GEN-LAST:event_ubeCaramelButtonActionPerformed

    private void rockyRoadButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rockyRoadButtonActionPerformed
        addToOrder("Rocky Road", 25.0);
    }//GEN-LAST:event_rockyRoadButtonActionPerformed

    private void bananaSplitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bananaSplitButtonActionPerformed
        addToOrder("Banana Split", 30.0);
    }//GEN-LAST:event_bananaSplitButtonActionPerformed

    private void whiteRoseButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_whiteRoseButtonActionPerformed
        addToOrder("White Rose", 45.0);
    }//GEN-LAST:event_whiteRoseButtonActionPerformed

    private void whiteDiscButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_whiteDiscButtonActionPerformed
        addToOrder("White Chocolate Disc", 35.0);
    }//GEN-LAST:event_whiteDiscButtonActionPerformed

    private void chocoAlmondDiscButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chocoAlmondDiscButtonActionPerformed
        addToOrder("Milky Choco Almond Disc", 35.0);
    }//GEN-LAST:event_chocoAlmondDiscButtonActionPerformed

    private void appleDiscButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_appleDiscButtonActionPerformed
        addToOrder("Apple Crumble Disc", 35.0);
    }//GEN-LAST:event_appleDiscButtonActionPerformed

    private void blackDiscButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_blackDiscButtonActionPerformed
        addToOrder("Black Choco Cookie Disc", 35.0);
    }//GEN-LAST:event_blackDiscButtonActionPerformed

    private void matchaDiscButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_matchaDiscButtonActionPerformed
        addToOrder("Matcha Crumble Disc", 35.0);
    }//GEN-LAST:event_matchaDiscButtonActionPerformed

    //launches main window
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Windows Classic".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            System.out.println("Error setting look and feel: " + ex.getMessage());
        }
        new MainJFrame().setVisible(true);
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton appleDiscButton;
    private javax.swing.JButton bananaSplitButton;
    private javax.swing.JButton blackDiscButton;
    private javax.swing.JButton cancelButton;
    private javax.swing.JLabel cashLabel;
    private javax.swing.JTextField cashTextField;
    private javax.swing.JLabel changeLabel;
    private javax.swing.JLabel changePlaceholder;
    private javax.swing.JButton chocoAlmondDiscButton;
    private javax.swing.JButton chocolateButton;
    private javax.swing.JPanel classicPanel;
    private javax.swing.JScrollPane classicScrollPane;
    private javax.swing.JButton cookiesCreamButton;
    private javax.swing.JScrollPane discScrollPane;
    private javax.swing.JPanel diskPanel;
    private javax.swing.JButton jButton13;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton16;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JPanel leftPanel;
    private javax.swing.JLabel logoPanel;
    private javax.swing.JButton matchaDiscButton;
    private javax.swing.JTabbedPane menuTabbedPane1;
    private javax.swing.JButton nextButton;
    private javax.swing.JPanel orderListPanel;
    private javax.swing.JScrollPane orderListScrollPane;
    private javax.swing.JButton payButton;
    private javax.swing.JPanel paymentPanel;
    private javax.swing.JPanel rightPanel;
    private javax.swing.JButton rockyRoadButton;
    private javax.swing.JButton salesButton;
    private javax.swing.JLabel topLabel;
    private javax.swing.JLabel totalLabel;
    private javax.swing.JLabel totalPlaceholder;
    private javax.swing.JButton ubeCaramelButton;
    private javax.swing.JButton vanillaButton;
    private javax.swing.JButton whiteDiscButton;
    private javax.swing.JButton whiteRoseButton;
    // End of variables declaration//GEN-END:variables

}
