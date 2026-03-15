package cursoemvideo.idioma;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

public class IdiomaUsuario {
    private JLabel lblIdioma;
    private JButton btnClick;
    private JPanel panel;

    public IdiomaUsuario() {
        btnClick.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Locale locale = Locale.getDefault();
                lblIdioma.setText(locale.getDisplayLanguage());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Idioma Sistema");
        frame.setContentPane(new IdiomaUsuario().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }
}
