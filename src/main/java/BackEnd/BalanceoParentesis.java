package BackEnd;

import javax.swing.JOptionPane;
import expresiones.InfijaAPostfija;
import operarExpresionesPostfija.Operar;
import common.normalizar;

public class BalanceoParentesis {

    public static void main(String[] args) {
        while (true) {
            try {
                String eq = JOptionPane.showInputDialog(
                        null,
                        "Ingrese la expresión matemática:",
                        "Ingresar",
                        JOptionPane.QUESTION_MESSAGE);
                String normalizada = normalizar.normalizarExpresion(eq);
                String postFija = InfijaAPostfija.postFija(normalizada);
                double resultado = Operar.operarPostFija(postFija);
                StringBuilder temp = new StringBuilder("Expresion original:\n ").append(eq).append("\n");
                temp.append("\nExpresion normalizada y expandida:\n ").append(normalizada).append("\n");
                temp.append("\nValores relacionados con variables:\n");
                for (Character c : normalizar.relacionValores.keySet()) {
                    double valor = normalizar.relacionValores.get(c);
                    temp.append(" ").append(c).append("=").append(valor).append("\n");
                }
                temp.append("\nExpresión PostFija:\n ").append(postFija).append("\n");
                temp.append("\nResultado:\n ").append(resultado).append("\n");
                JOptionPane.showMessageDialog(
                        null,
                        temp,
                        "Resultado",
                        JOptionPane.PLAIN_MESSAGE,
                        null);
                temp.setLength(0);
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
            } catch (java.text.ParseException ex) {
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
