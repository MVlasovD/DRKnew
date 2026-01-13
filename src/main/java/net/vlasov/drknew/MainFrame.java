package net.vlasov.drknew;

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

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            try {
                JFrame main = new JFrame("Durak");
                //Получаем объект Toolkit
                Toolkit toolkit = Toolkit.getDefaultToolkit();

                // Получаем размеры экрана
                Dimension screenSize = toolkit.getScreenSize();

                // Извлекаем ширину и высоту
                int width = screenSize.width;
                int height = screenSize.height;
                main.setSize((int) (width * 0.9), (int) (height * 0.9));

                main.setResizable(true);
                URL iconURL = MainFrame.class.getResource("/images/icon.png");
                if (iconURL != null) {
                    Image icon = ImageIO.read(iconURL);
                    main.setIconImage(icon);
                }

                main.setLocationRelativeTo(null);
                main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                LayoutManager layout = new GridLayout(1, 2);
                JPanel panel = new JPanel(layout);

                // Добавляем картинку
                URL imageURL = MainFrame.class.getResource("/images/joker.jpg");
                if (imageURL != null) {
                    BufferedImage img = ImageIO.read(imageURL);
                    Image scaledImage = img.getScaledInstance(240, 400, Image.SCALE_SMOOTH);
                    ImageIcon imageIcon = new ImageIcon(scaledImage);
                    JLabel imageLabel = new JLabel(imageIcon);
                    imageLabel.setAlignmentX(SwingConstants.CENTER);
                    panel.add(imageLabel);
                }


                JLabel title = new JLabel("D ");
                title.setFont(new Font("Arial", Font.BOLD, 32));
                title.setAlignmentX(Component.CENTER_ALIGNMENT);
                JButton button = new JButton("Start");
                button.setAlignmentX(Component.CENTER_ALIGNMENT);
                button.setAlignmentY(Component.CENTER_ALIGNMENT);
                button.setSize(30, 30);

                panel.add(title);
                panel.add(button);

                JButton switchLayoutButton = new JButton("Switch Layout");
                panel.add(switchLayoutButton);


                JToggleButton toggleButton = new JToggleButton("Night");
//                toggleButton.setBackground(Color.BLACK);
//                toggleButton.setForeground(Color.WHITE);
                toggleButton.setAlignmentX(Component.RIGHT_ALIGNMENT);

                toggleButton.addItemListener(new ItemListener() {
                    @Override
                    public void itemStateChanged(ItemEvent e) {

                        if (e.getStateChange() == ItemEvent.SELECTED) {
//                            toggleButton.setForeground(Color.WHITE);
//                            toggleButton.setBackground(Color.BLACK);
                            toggleButton.setText("Day");
//                            title.setForeground(Color.BLACK);
                            panel.setBackground(Color.BLACK);

                        } else {
//                            toggleButton.setForeground(Color.BLACK);
//                            toggleButton.setBackground(Color.WHITE);
                            toggleButton.setText("Night");
//                            title.setForeground(Color.WHITE);
                            panel.setBackground(Color.WHITE);
                        }
                        panel.repaint();
                    }
                });
                panel.add(toggleButton);


                main.add(panel);
                switchLayoutButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        panel.removeAll();

                        panel.setLayout(new GridLayout(2, 1));

                        JLabel title = new JLabel("Razdacha");
                        title.setFont(new Font("Arial", Font.BOLD, 22));
                        title.setAlignmentX(Component.CENTER_ALIGNMENT);
                        JButton button = new JButton("Begin");
                        button.setAlignmentX(Component.CENTER_ALIGNMENT);
                        button.setAlignmentY(Component.CENTER_ALIGNMENT);

                        panel.add(title);
                        panel.add(button);

                        panel.revalidate();
                        panel.repaint();
                    }
                });


                main.setVisible(true);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}
