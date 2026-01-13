package net.vlasov.drknew;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.swing.*;

@SpringBootApplication
public class DrKnewApplication {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(MainFrame::new);

        SpringApplication.run(DrKnewApplication.class, args);
    }

}
