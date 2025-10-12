package BackEnd;

import javax.swing.JOptionPane;
import expresiones.InfijaAPostfija;

public class BalanceoParentesis {

    public static void main(String[] args) {
        while (true) {
            try {
                String eq = JOptionPane.showInputDialog(
                        null,
                        "Ingrese la expresión matemática:",
                        "Ingresar",
                        JOptionPane.QUESTION_MESSAGE);
                JOptionPane.showMessageDialog(null, "Expresión PostFija (Polaca inversa):\n" + InfijaAPostfija.postFija(eq), "Resultado", JOptionPane.INFORMATION_MESSAGE, null);
            } catch (java.lang.IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                        null,
                        ex,
                        "Alerta",
                        JOptionPane.ERROR_MESSAGE, null
                );
            } catch (java.lang.IllegalStateException ex) {
                JOptionPane.showMessageDialog(
                        null,
                        ex,
                        "Alerta",
                        JOptionPane.ERROR_MESSAGE, null
                );
            }
        }
    }
}
