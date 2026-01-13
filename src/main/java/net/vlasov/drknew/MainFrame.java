package net.vlasov.drknew;

import lombok.SneakyThrows;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class MainFrame extends JFrame {

    @SneakyThrows
    public MainFrame() {
        super("Durak");

        setSizeFactor(0.9f);
        setResizable(true);
        setFrameIcon("/images/icon.png");
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        LayoutManager layout = new GridBagLayout();
        JPanel panel = new JPanel(layout);

        // Добавляем картинку
        URL imageURL = getClass().getResource("/images/joker.jpg");
        if (imageURL != null) {
            BufferedImage img = ImageIO.read(imageURL);
            Image scaledImage = img.getScaledInstance(240, 400, Image.SCALE_SMOOTH);
            ImageIcon imageIcon = new ImageIcon(scaledImage);
            JLabel imageLabel = new JLabel(imageIcon);
            imageLabel.setAlignmentX(SwingConstants.CENTER);
            panel.add(imageLabel);
        }

        JPanel panel1 = new JPanel(new GridBagLayout());

        JButton button = new JButton("Start");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setAlignmentY(Component.CENTER_ALIGNMENT);
        button.setSize(30, 30);

        panel1.add(button);

        JButton switchLayoutButton = new JButton("Switch Layout");
        panel1.add(switchLayoutButton);

        JToggleButton toggleButton = new JToggleButton("Night");
        toggleButton.setAlignmentX(Component.RIGHT_ALIGNMENT);

        toggleButton.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (e.getStateChange() == ItemEvent.SELECTED) {
                    toggleButton.setText("Day");
                    panel1.setBackground(Color.BLACK);
                } else {
                    toggleButton.setText("Night");
                    panel1.setBackground(Color.WHITE);
                }
                panel1.repaint();
            }
        });
        panel1.add(toggleButton);

        add(panel, BorderLayout.CENTER);
        add(panel1, BorderLayout.EAST);

        switchLayoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel1.removeAll();

                panel1.setLayout(new GridLayout(2, 2));

                JLabel title = new JLabel("Razdacha");
                title.setFont(new Font("Arial", Font.BOLD, 22));
                title.setAlignmentX(Component.CENTER_ALIGNMENT);
                JButton button = new JButton("Begin");
                button.setAlignmentX(Component.CENTER_ALIGNMENT);
                button.setAlignmentY(Component.CENTER_ALIGNMENT);

                panel1.add(title);
                panel1.add(button);

                panel1.revalidate();
                panel1.repaint();
            }
        });

        setVisible(true);
    }

    private void setFrameIcon(String iconPath) throws IOException {
        URL iconURL = getClass().getResource(iconPath);
        if (iconURL != null) {
            Image icon = ImageIO.read(iconURL);
            setIconImage(icon);
        }
    }

    private void setSizeFactor(float factor) {
        Dimension screenSize = getScreenSize();
        int width = screenSize.width;
        int height = screenSize.height;
        setSize((int) (width * factor), (int) (height * factor));
    }

    private Dimension getScreenSize() {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        return toolkit.getScreenSize();
    }

}
