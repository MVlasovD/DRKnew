package net.vlasov.drknew;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ItemEvent;
import java.io.IOException;
import java.net.URL;

public class ss {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                JFrame main = new JFrame("Durak");
                main.setSize(1200, 800);
                main.setResizable(true);
                URL iconURL = MainFrame.class.getResource("/images/icon.png");
                if (iconURL != null) {
                    Image icon = ImageIO.read(iconURL);
                    main.setIconImage(icon);
                }

                main.setLocationRelativeTo(null);
                main.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                JPanel panel = new JPanel(new FlowLayout());

                // Создаём toggle button для темы
                JToggleButton toggleButton = new JToggleButton("Night");
                toggleButton.setBackground(Color.WHITE);
                toggleButton.setForeground(Color.BLACK);
                toggleButton.setOpaque(true);

                // Слушатель для переключения темы
                toggleButton.addItemListener(e -> {
                    if (e.getStateChange() == ItemEvent.SELECTED) {
                        // Ночной режим
                        toggleButton.setText("Day");
                        toggleButton.setBackground(Color.DARK_GRAY);
                        toggleButton.setForeground(Color.WHITE);
                        panel.setBackground(Color.BLACK);
                        main.getContentPane().setBackground(Color.BLACK);

                        // Применяем тёмную тему ко всем компонентам на панели
                        for (Component comp : panel.getComponents()) {
                            if (comp instanceof JLabel) {
                                comp.setForeground(Color.WHITE);
                            }
                        }
                    } else {
                        // Дневной режим
                        toggleButton.setText("Night");
                        toggleButton.setBackground(Color.WHITE);
                        toggleButton.setForeground(Color.BLACK);
                        panel.setBackground(Color.WHITE);
                        main.getContentPane().setBackground(Color.WHITE);

                        // Применяем светлую тему ко всем компонентам на панели
                        for (Component comp : panel.getComponents()) {
                            if (comp instanceof JLabel) {
                                comp.setForeground(Color.BLACK);
                            }
                        }
                    }
                    panel.repaint();
                });

                JLabel title = new JLabel("D ");
                title.setFont(new Font("Arial", Font.BOLD, 32));

                JButton button = new JButton("Start");
                JButton switchLayoutButton = new JButton("Switch Layout");

                panel.add(title);
                panel.add(button);
                panel.add(switchLayoutButton);
                panel.add(toggleButton);

                switchLayoutButton.addActionListener(e -> {
                    // Сохраняем текущее состояние темы
                    boolean isDarkMode = toggleButton.isSelected();

                    panel.removeAll();
                    panel.setLayout(new FlowLayout());

                    JLabel newTitle = new JLabel("Razdacha");
                    newTitle.setFont(new Font("Arial", Font.BOLD, 22));

                    // Применяем текущую тему к новым компонентам
                    if (isDarkMode) {
                        newTitle.setForeground(Color.WHITE);
                    } else {
                        newTitle.setForeground(Color.BLACK);
                    }

                    JButton newButton = new JButton("Begin");

                    panel.add(newTitle);
                    panel.add(newButton);
                    panel.add(switchLayoutButton); // Возвращаем кнопку переключения
                    panel.add(toggleButton); // Возвращаем кнопку темы!

                    panel.revalidate();
                    panel.repaint();
                });

                main.add(panel);
                main.setVisible(true);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}
