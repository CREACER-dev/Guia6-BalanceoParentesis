package expresiones;

import java.text.ParseException;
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
            Arrays.asList('+', '-', '*', '/', '^')
    );

    // PRUEBA: {a*[b+c-(d/e^f)-g]-h}
    public static String postFija(String temp) throws ParseException {
        StringBuilder result = new StringBuilder();
        Pila<Character> operadores = new Pila<>();
        validarExpresion(temp);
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
            // SI NO ES OPERANDO, VALIDAR SI ES OPERADOR O PARENTESIS IZQUIERDO
            else if (esOperador(caracter) || esPIzquierdo(caracter)) {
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
                if (caracter == ' ') {
                    continue;
                }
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
    
    private static void validarExpresion(String expresion) throws ParseException {
        char anterior = '\0';
        for (int i = 0; i < expresion.length(); i ++) {
            char caracter = expresion.charAt(i);
            if (esOperador(caracter) && esOperador(anterior)) {
                throw new ParseException("\nCarácter no admitido '" + caracter + "' en posición " + i, i);
            }
            if ((anterior == '(' && caracter == ')') ||
                (anterior == '[' && caracter == ']') ||
                (anterior == '{' && caracter == '}')) {
                throw new ParseException("\nParéntesis o corchetes vacíos en posición " + i, i);
            }
            if (esOperador(anterior) && (caracter == ')' || caracter == ']' || caracter == '}')) {
                throw new ParseException("Operador antes de un paréntesis o corchete de cierre en posición " + i, i);
            }
            if ((anterior == '(' || anterior == '[' || anterior == '{') && esOperador(caracter)) {
                throw new ParseException("\nOperador justo después de un paréntesis o corchete de apertura en posición " + i, i);
            }
            anterior = caracter;
        }
        if (esOperador(anterior)) {
            throw new ParseException("\nLa expresión no puede terminar con un operador: '" + anterior + "'", expresion.length() - 1);
        }
    }
}
