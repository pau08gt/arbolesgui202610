import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel;
    private JTextArea txtListar;
    private JButton btnMostrar;
    private JLabel lblSumarPrecio;
    Arbol arbol=new Arbol();

    public Ventana() {
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                arbol.predefinir();
                txtListar.setText(arbol.preOrden());
                lblSumarPrecio.setText(""+arbol.sumaPrecio());
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
