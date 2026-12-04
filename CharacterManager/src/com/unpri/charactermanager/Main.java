package com.unpri.charactermanager;

import com.unpri.charactermanager.view.MainWindow;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {

                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception ex) {

                System.out.println(
                        "Menggunakan tampilan default Java."
                );
            }

            MainWindow window = new MainWindow();

            window.setVisible(true);
        });
    }
}