/**A program that implements the ShapeMaker Class
*
*Siyabonga Gound 
*
*01 October 2024
*/

import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShapeMaker extends JFrame implements ActionListener {
    public static int WIDTH = 600;
    public static int HEIGHT = 500;
    private JComboBox<String> comboBox;
    private DrawingPanel drawingPanel;
    private String selectedShape = "None";  //keeps track of the selected shape
    private int x = 0, y = 0, width = 0, height = 0, radius = 0, side1 = 0, side2 = 0, side3 = 0;
    private Color shapeColor = Color.RED;  //default colour

    //variables to store the area and perimeter
    private double area = 0, perimeter = 0; 

    public static void main(String[] args) {
        ShapeMaker shapeMenu = new ShapeMaker();
        shapeMenu.setVisible(true);
    }

    public ShapeMaker() {
        super("Shape Drawing Menu");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //creating the options of shapes to draw
        String[] shapes = {"Circle", "Rectangle", "Triangle"};
        comboBox = new JComboBox<>(shapes);
        comboBox.addActionListener(this);

        //a panel that will control the drop down menu of the comboBox
        JPanel controlPanel = new JPanel();
        controlPanel.add(new JLabel("Choose a shape:"));
        controlPanel.add(comboBox);

        add(controlPanel, BorderLayout.NORTH);

        //add drawing panel
        drawingPanel = new DrawingPanel();
        add(drawingPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        selectedShape = (String) comboBox.getSelectedItem(); //gets the selected shape from the drop down comboBox

        //prompts the user to enter values based on which shape they chose
        if (selectedShape.equals("Circle")) {
            String xInput = JOptionPane.showInputDialog(this, "Enter X Coordinate:");
            String yInput = JOptionPane.showInputDialog(this, "Enter Y Coordinate:");
            String radiusInput = JOptionPane.showInputDialog(this, "Enter Radius:");

            x = Integer.parseInt(xInput);
            y = Integer.parseInt(yInput);
            radius = Integer.parseInt(radiusInput);

            // Calculate area and perimeter for Circle
            area = Math.PI * radius * radius;
            perimeter = 2 * Math.PI * radius;

        } else if (selectedShape.equals("Rectangle")) {
            String xInput = JOptionPane.showInputDialog(this, "Enter X Coordinate:");
            String yInput = JOptionPane.showInputDialog(this, "Enter Y Coordinate:");
            String widthInput = JOptionPane.showInputDialog(this, "Enter Width:");
            String heightInput = JOptionPane.showInputDialog(this, "Enter Height:");

            x = Integer.parseInt(xInput);
            y = Integer.parseInt(yInput);
            width = Integer.parseInt(widthInput);
            height = Integer.parseInt(heightInput);

            //calculates area and perimeter for Rectangle
            area = width * height;
            perimeter = 2 * (width + height);

        } else if (selectedShape.equals("Triangle")) {
            String xInput = JOptionPane.showInputDialog(this, "Enter X Coordinate:");
            String yInput = JOptionPane.showInputDialog(this, "Enter Y Coordinate:");
            String side1Input = JOptionPane.showInputDialog(this, "Enter Side 1 Length:");
            String side2Input = JOptionPane.showInputDialog(this, "Enter Side 2 Length:");
            String side3Input = JOptionPane.showInputDialog(this, "Enter Side 3 Length:");

            x = Integer.parseInt(xInput);
            y = Integer.parseInt(yInput);
            side1 = Integer.parseInt(side1Input);
            side2 = Integer.parseInt(side2Input);
            side3 = Integer.parseInt(side3Input);

            //calculates area and perimeter for Triangle using Heron's formula
            double s = (side1 + side2 + side3) / 2.0; // semi-perimeter
            area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
            perimeter = side1 + side2 + side3;
        }

        //user must enter colour choice
        String[] colors = {"Red", "Blue", "Green", "Yellow", "Black"};
        String selectedColor = (String) JOptionPane.showInputDialog(this, 
                "Choose a color:", "Color Selection", 
                JOptionPane.PLAIN_MESSAGE, null, colors, colors[0]);

        //set the color to what the user chose
        switch (selectedColor) {
            case "Red":
                shapeColor = Color.RED;
                break;
            case "Blue":
                shapeColor = Color.BLUE;
                break;
            case "Green":
                shapeColor = Color.GREEN;
                break;
            case "Yellow":
                shapeColor = Color.YELLOW;
                break;
            case "Black":
                shapeColor = Color.BLACK;
                break;
        }

        //draws the panel with updated values
        drawingPanel.repaint();
    }

    class DrawingPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(shapeColor);

           /**Draw the selected shape with the users inputs
           */
            if (selectedShape.equals("Circle")) {
                g.fillOval(x, y, radius * 2, radius * 2);  //draws  a circle
            } else if (selectedShape.equals("Rectangle")) {
                g.fillRect(x, y, width, height);  //draws a rectangle
            } else if (selectedShape.equals("Triangle")) {
                int[] xPoints = {x, x - side1 / 2, x + side1 / 2};
                int[] yPoints = {y, y + side2, y + side3};
                g.fillPolygon(xPoints, yPoints, 3);  //draws a triangle
            }

            //sets color for text and display the area and perimeter
            g.setColor(Color.BLACK);
            g.drawString("Area: " + area, 10, getHeight() - 30);  //displays area at the bottom-left corner
            g.drawString("Perimeter: " + perimeter, 10, getHeight() - 10);  //displays perimeter below area
        }
    }
}
