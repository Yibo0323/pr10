package ppp;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CountrySelector extends JFrame {

    private JComboBox<String> countryComboBox;
    private JLabel infoLabel;

    private String[] countries = {"Australia", "China", "England", "Russia"};

    private String[] descriptions = {
            "Australia: A country and continent surrounded by oceans. Capital: Canberra.",
            "China: A populous nation in East Asia. Capital: Beijing.",
            "England: A country that is part of the UK. Capital: London.",
            "Russia: A vast transcontinental country. Capital: Moscow."
    };

    public CountrySelector() {
        super("Country Selector");
        setLayout(new BorderLayout());
        setSize(400, 150);

        countryComboBox = new JComboBox<>(countries);

        infoLabel = new JLabel("Please select a country", SwingConstants.CENTER);
        add(countryComboBox, BorderLayout.NORTH);
        add(infoLabel, BorderLayout.CENTER);

        countryComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = countryComboBox.getSelectedIndex();
                String description = descriptions[selectedIndex];
                infoLabel.setText(description);
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new CountrySelector();
            }
        });
    }
}