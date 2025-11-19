/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud_project;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class ImageRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        // Call the base method to set the basic cell rendering properties
        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        if (value instanceof ImageIcon) {
            ImageIcon icon = (ImageIcon) value;
            Image img = icon.getImage();

            // Get the cell's width and height
            int width = table.getColumnModel().getColumn(column).getWidth();
            int height = table.getRowHeight(row);

            // Scale the image to fit within the cell, maintaining aspect ratio
            Image scaledImage = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            setIcon(new ImageIcon(scaledImage)); // Set the scaled image
            setText(""); // No text needed for image column
        } else {
            setIcon(null);
            setText("No Image");
        }

        return this;
    }
}

