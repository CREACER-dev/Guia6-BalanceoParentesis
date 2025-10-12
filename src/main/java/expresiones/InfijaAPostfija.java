package expresiones;

import java.util.ArrayList;
import java.util.Arrays;
import pila.Pila;

public class InfijaAPostfija {
    
    private static ArrayList<Character> parentesisIzquierdo = new ArrayList<>(
            Arrays.asList('(', '[', '{')
    );
    private static ArrayList<Character> parentesisDerecho = new ArrayList<>(
            Arrays.asList(')', ']', '}')
    );
    private static ArrayList<Character> operadores = new ArrayList<>(
            Arrays.asList('(', '[', '{', '+', '-', '*', '/', '^')
    );

    // PRUEBA: {a*[b+c-(d/e^f)-g]-h}
    public static String postFija(String temp) {
        StringBuilder result = new StringBuilder();
        Pila<Character> operadores = new Pila<>();
        for (int i = 0; i < temp.length(); i++) {
            char caracter = temp.charAt(i);
            System.out.println("==================================");
            System.out.println("Iteración: " + i);
            System.out.println("Operador en validación: " + caracter);
            System.out.println("Datos antes de la validación del caracter: ");
            System.out.println(" - Expresión postfija: " + result);
            System.out.println(" - Tamaño de Pila: " + operadores.size());
            System.out.println(" - Cima de Pila: " + (operadores.isEmpty() ? "Pila vacía" : operadores.peek()));
            // EL CARACTER ES UN OPERANDO?
            if (esOperando(caracter)) {
                result.append(caracter);
                System.out.println("Estoy aquí");
            }
            // SI NO ES OPERANDO, VALIDAR SI ES OPERADOR
            else if (esOperador(caracter)) {
                // VALIDAR SI LA PILA ESTÁ VACÍA
                if (operadores.isEmpty()) {
                    operadores.push(caracter);
                } 
                // EN CASO DE QUE LA PILA NO ESTÉ VACÍA
                else if (prdadFuera(caracter) > prdadDentro(operadores.peek())) {
                    operadores.push(caracter);
                }
                // EN CASO DE QUE LA PILA NO ESTÉ VACÍA Y ADEMÁS LA PRIORIDAD
                // DEL CARACTER LEÍDO SEA MENOR O IGUAL A LA DEL CARCTER EN LA
                // CIMA DE LA PILA
                else {
                    result.append(operadores.pop());
                    i --;
                }
            }
            // SI NO ES OPERANDO NI OPERADOR, VALIDAR SI ES PARENTESIS DERECHO
            else if (esPDerecho(caracter)) {
                try {
                    // VALIDAR SI EL OPERADOR DE LA CIMA ES PARENTESIS IZQUIERDO
                    if (esPIzquierdo(operadores.peek())) {
                        operadores.pop();
                    }
                    // EN CASO DE NO SER PARENTESIS IZQUIERDO
                    else {
                        result.append(operadores.pop());
                        i --;
                    }
                } catch (java.lang.RuntimeException ex) {
                    throw new IllegalStateException("Expresión no balanceada");
                }
            }
            // NO ES NINGUNA DE LAS ANTERIORES -¡¡ALERTA, CARACTER NO ADMITIDO!!-
            else {
                throw new IllegalArgumentException("\nCarácter no admitido\n  Cadena ingresada: \"" + temp + "\"\n  Error en String[" + i + "]: '" + caracter + "'");
            }
            System.out.println("Datos luego de la validación del caracter: ");
            System.out.println(" - Expresión postfija: " + result);
            System.out.println(" - Tamaño de Pila: " + operadores.size());
            System.out.println(" - Cima de Pila: " + (operadores.isEmpty() ? "Pila vacía" : operadores.peek()));
        }
        while(!operadores.isEmpty()) {
            if (esPIzquierdo(operadores.peek())) {
                // Error: paréntesis sin cerrar
                throw new IllegalStateException("Expresión no balanceada");
            }
            result.append(operadores.pop());
        }
        return result.toString();
    }

    private static int prdadDentro(char Char) {
        if (Char == '(' || Char == '[' || Char == '{') {
            return 0;
        } else if (Char == '+' || Char == '-') {
            return 1;
        } else if (Char == '*' || Char == '/') {
            return 2;
        } else { // Char == ^
            return 3;
        }
    }

    private static int prdadFuera(char Char) {
        if (Char == '(' || Char == '[' || Char == '{') {
            return 5;
        } else if (Char == '+' || Char == '-') {
            return 1;
        } else if (Char == '*' || Char == '/') {
            return 2;
        } else { // Char == ^
            return 4;
        }
    }
    
    private static boolean esOperando(char Char) {
        return (
                (Char >= 'A' && Char <= 'Z') ||
                (Char >= 'a' && Char <= 'z') ||
                (Char >= '0' && Char <= '9')
                );
    }
    
    private static boolean esOperador(char Char) {
        return (operadores.contains(Char));
    }
    
    private static boolean esPDerecho(char Char) {
        return (parentesisDerecho.contains(Char));
    }
    
    private static boolean esPIzquierdo(char Char) {
        return (parentesisIzquierdo.contains(Char));
    }
}
