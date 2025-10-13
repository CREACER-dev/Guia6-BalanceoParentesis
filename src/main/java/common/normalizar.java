package common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class normalizar {

    public static HashMap<Character, Double> relacionValores;
    private static ArrayList<Character> letras;

    // 33 *a( 109 + a -( d / e ^ 9)- 41 )-45
    public static String normalizarExpresion(String expresion) {
        relacionValores = new HashMap<>();
        letras = new ArrayList<>(Arrays.asList(
                'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
                'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z',
                'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
                'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z')
        );
        expresion = eliminarEspacios(expresion);
        removerLetrasUsadas(expresion);
        StringBuilder normalizada = new StringBuilder();
        StringBuilder numero = new StringBuilder();
        for (int i = 0; i < expresion.length(); i++) {
            char caracter = expresion.charAt(i);
            if (esNumero(caracter)) {
                numero.append(caracter);
            } else if (!numero.isEmpty()) {
                double numeroDouble = Double.parseDouble(numero.toString());
                relacionValores.put(letras.get(0), numeroDouble);
                normalizada.append(letras.get(0));
                letras.remove(0);
                numero.setLength(0);
                i--;
            } else {
                normalizada.append(caracter);
            }
        }
        if (!numero.isEmpty()) {
            double numeroDouble = Double.parseDouble(numero.toString());
            relacionValores.put(letras.get(0), numeroDouble);
            normalizada.append(letras.get(0));
            letras.remove(0);
        }
        return expandirExpresion(normalizada.toString());
    }

    private static String expandirExpresion(String expresion) {
        StringBuilder expandida = new StringBuilder();
        char anterior = '\0';
        for (int i = 0; i < expresion.length(); i++) {
            char caracter = expresion.charAt(i);
            if ((esLetra(anterior) && esParentesisApertura(caracter))
                    || (esLetra(anterior) && esLetra(caracter))
                    || (esParentesisCierre(anterior) && esLetra(caracter))
                    || (esParentesisCierre(anterior) && esParentesisApertura(caracter))) {
                expandida.append('*').append(caracter);
            } else {
                expandida.append(caracter);
            }
            anterior = caracter;
        }
        return expandida.toString();
    }

    private static String eliminarEspacios(String expresion) {
        StringBuilder temp = new StringBuilder();
        for (int i = 0; i < expresion.length(); i++) {
            char caracter = expresion.charAt(i);
            if (caracter != ' ') {
                temp.append(caracter);
            }
        }
        return temp.toString();
    }

    private static void removerLetrasUsadas(String expresion) {
        for (int i = 0; i < expresion.length(); i++) {
            char caracter = expresion.charAt(i);
            if (letras.contains(caracter)) {
                letras.remove(Character.valueOf(caracter));
            }
        }
    }

    private static boolean esParentesisApertura(char caracter) {
        return (caracter == '['
                || caracter == '{'
                || caracter == '(');
    }

    private static boolean esParentesisCierre(char caracter) {
        return (caracter == ']'
                || caracter == '}'
                || caracter == ')');
    }

    private static boolean esNumero(char caracter) {
        return (caracter >= 48 && caracter <= 57);
    }

    private static boolean esLetra(char caracter) {
        return ((caracter >= 'A' && caracter <= 'Z')
                || (caracter >= 'a' && caracter <= 'z'));
    }
}
