import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;

public class OfferNotificationUI extends JFrame {

    private JTextField offerField;
    private JTextField dateField;

    private JTextArea displayArea;

    private NotificationManager manager;

    // Background Panel

    class BackgroundPanel extends JPanel {

        private Image bg;

        public BackgroundPanel() {

            bg = new ImageIcon("image copy.png").getImage();
        }

        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            g.drawImage(bg,
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    this);
        }
    }

    // Constructor

    public OfferNotificationUI() {

        manager = new NotificationManager();

        setTitle("Offer Notification System");

        setSize(1000,650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel mainPanel =
                new BackgroundPanel();

        mainPanel.setLayout(new GridBagLayout());

        // Main Card Panel

        JPanel glassPanel = new JPanel();

        glassPanel.setPreferredSize(
                new Dimension(650,500));

        glassPanel.setBackground(
                new Color(255,255,255,230));

        glassPanel.setLayout(null);

        glassPanel.setBorder(
                new EmptyBorder(20,20,20,20));

        // Heading

        JLabel heading =
                new JLabel(
                        "Offer Notification System");

        heading.setBounds(80,20,550,50);

        heading.setFont(
                new Font("Arial",
                        Font.BOLD,
                        36));

        // Offer Label

        JLabel offerLabel =
                new JLabel("Offer Description");

        offerLabel.setBounds(40,90,300,30);

        offerLabel.setFont(
                new Font("Arial",
                        Font.BOLD,
                        24));

        // Offer Field

        offerField = new JTextField();

        offerField.setBounds(40,130,550,45);

        offerField.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        18));

        // Date Label

        JLabel dateLabel =
                new JLabel("Validity Date");

        dateLabel.setBounds(40,200,300,30);

        dateLabel.setFont(
                new Font("Arial",
                        Font.BOLD,
                        24));

        // Date Field

        dateField = new JTextField();

        dateField.setBounds(40,240,550,45);

        dateField.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        18));

        // Buttons

        JButton addButton =
                new JButton("Add Notification");

        JButton showButton =
                new JButton("Show Notifications");

        addButton.setBounds(40,320,250,50);

        showButton.setBounds(340,320,250,50);

        styleButton(addButton,
                new Color(40,167,69));

        styleButton(showButton,
                new Color(0,123,255));

        // Display Area

        displayArea = new JTextArea();

        displayArea.setEditable(false);

        displayArea.setFont(
                new Font("Arial",
                        Font.PLAIN,
                        16));

        JScrollPane scrollPane =
                new JScrollPane(displayArea);

        scrollPane.setBounds(
                40,
                400,
                550,
                70);

        // Add Components

        glassPanel.add(heading);

        glassPanel.add(offerLabel);

        glassPanel.add(offerField);

        glassPanel.add(dateLabel);

        glassPanel.add(dateField);

        glassPanel.add(addButton);

        glassPanel.add(showButton);

        glassPanel.add(scrollPane);

        mainPanel.add(glassPanel);

        add(mainPanel);

        // Button Action

        addButton.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent e) {

                addOffer();
            }
        });

        showButton.addActionListener(
                new ActionListener() {

            public void actionPerformed(
                    ActionEvent e) {

                showOffers();
            }
        });
    }

    // Button Style

    private void styleButton(
            JButton button,
            Color color) {

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setFont(
                new Font("Arial",
                        Font.BOLD,
                        18));

        button.setFocusPainted(false);
    }

    // Add Offer

    private void addOffer() {

        try {

            String offer =
                    offerField.getText();

            LocalDate date =
                    LocalDate.parse(
                            dateField.getText());

            Offer obj =
                    new Offer(offer,date);

            manager.addOffer(obj);

            JOptionPane.showMessageDialog(
                    this,
                    "Notification Added Successfully");

            offerField.setText("");

            dateField.setText("");

        } catch(Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter Date Format YYYY-MM-DD");
        }
    }

    // Show Offers

    private void showOffers() {

        displayArea.setText("");

        for(Offer offer :
                manager.getOffers()) {

            displayArea.append(
                    offer.toString()
                    + "\n\n");
        }
    }

    // Main Method

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                new Runnable() {

            public void run() {

                new OfferNotificationUI()
                        .setVisible(true);
            }
        });
    }
}