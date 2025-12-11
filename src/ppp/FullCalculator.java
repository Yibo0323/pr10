package ppp;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class FullCalculator extends JFrame {

    JTextField jta1 = new JTextField(10);
    JTextField jta2 = new JTextField(10);

    FullCalculator() {
        super("Full Calculator");
        setLayout(new FlowLayout());
        setSize(300, 200);
        add(new JLabel("1st Number"));
        add(jta1);
        add(new JLabel("2nd Number"));
        add(jta2);
        JButton buttonAdd = new JButton("Add");
        add(buttonAdd);

        buttonAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    String text1 = jta1.getText().trim();
                    double x1 = Double.parseDouble(text1);
                    String text2 = jta2.getText().trim();
                    double x2 = Double.parseDouble(text2);
                    JOptionPane.showMessageDialog(null,
                            "Result = " + (x1 + x2),
                            "Result",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,
                            "Error in Numbers!",
                            "Alert",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton buttonSubtract = new JButton("Subtract");
        add(buttonSubtract);

        buttonSubtract.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    double x1 = Double.parseDouble(jta1.getText().trim());
                    double x2 = Double.parseDouble(jta2.getText().trim());

                    JOptionPane.showMessageDialog(null,
                            "Result = " + (x1 - x2),
                            "Result",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,
                            "Error in Numbers!",
                            "Alert",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton buttonMultiply = new JButton("Multiply");
        add(buttonMultiply);

        buttonMultiply.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    double x1 = Double.parseDouble(jta1.getText().trim());
                    double x2 = Double.parseDouble(jta2.getText().trim());

                    JOptionPane.showMessageDialog(null,
                            "Result = " + (x1 * x2),
                            "Result",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,
                            "Error in Numbers!",
                            "Alert",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton buttonDivide = new JButton("Divide");
        add(buttonDivide);

        buttonDivide.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                try {
                    double x1 = Double.parseDouble(jta1.getText().trim());
                    double x2 = Double.parseDouble(jta2.getText().trim());

                    if (x2 == 0) {
                        JOptionPane.showMessageDialog(null,
                                "Cannot divide by zero!",
                                "Alert",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(null,
                                "Result = " + (x1 / x2),
                                "Result",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null,
                            "Error in Numbers!",
                            "Alert",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new FullCalculator();
    }
}