package operarExpresionesPostfija;

import pila.Pila;
import common.normalizar;

public class Operar {

    // {a*[b+c-(d/e^f)-g]-h}
    public static double operarPostFija(String expresion) {
        Pila<Double> pila = new Pila<>();
        for (int i = 0; i < expresion.length(); i++) {
            char caracter = expresion.charAt(i);
            if (esOperando(caracter)) {
                pila.push(decodificar(caracter));
            } else {
                double derecho = pila.pop();
                double izquierdo = pila.pop();
                double result = aplicarOperador(caracter, izquierdo, derecho);
                pila.push(result);
            }
        }
        return pila.peek();
    }

    private static double aplicarOperador(char operador, double izquierdo, double derecho) {
        switch (operador) {
            case '+' -> {
                return (izquierdo + derecho);
            }
            case '-' -> {
                return (izquierdo - derecho);
            }
            case '*' -> {
                return (izquierdo * derecho);
            }
            case '/' -> {
                return (izquierdo / derecho);
            }
            case '^' -> {
                return Math.pow(izquierdo, derecho);
            }
            default -> {
                return 0;
            }
        }
    }

    private static double decodificar(char variable) {
        return normalizar.relacionValores.get(Character.valueOf(variable));
    }
    
    private static boolean esOperando(char Char) {
        return (
                (Char >= 'A' && Char <= 'Z') ||
                (Char >= 'a' && Char <= 'z')
                );
    }
}
