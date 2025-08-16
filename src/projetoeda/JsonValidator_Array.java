package projetoeda;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe dedicada à validação de arrays JSON.
 * Fornece funcionalidades para verificar a validade estrutural de arrays JSON,
 * incluindo a correta delimitação e a validade de seus elementos individuais.
 */
public class JsonValidator_Array {

    /**
     * Determina se a string fornecida é um array JSON válido.
     * Verifica se a string começa com '[' e termina com ']', e se não está vazia.
     * Chama o método `validateArrayElements` para avaliar cada elemento do array.
     * 
     * @param jsonArray A string que representa o array JSON a ser validado.
     * @return Verdadeiro se a string representar um array JSON válido; falso caso contrário.
     */
    public static boolean isValidJsonArray(String jsonArray) {
        if (jsonArray == null || jsonArray.isEmpty()) {
            return false;
        }

        jsonArray = jsonArray.trim();

        if (!(jsonArray.startsWith("[") && jsonArray.endsWith("]"))) {
            return false;
        }

        return validateArrayElements(jsonArray);
    }

    /**
     * Avalia os elementos individuais de um array JSON.
     * Divide a string do array em elementos separados, considerando {} e [] aninhados,
     * e verifica a validade de cada elemento utilizando `isValidElement`.
     * 
     * @param jsonArray A string do array JSON com os elementos a serem validados.
     * @return Verdadeiro se todos os elementos do array forem válidos; falso se algum for inválido.
     */
    private static boolean validateArrayElements(String jsonArray) {
        // Remove the outer brackets and trim the string
        String trimmedArray = jsonArray.substring(1, jsonArray.length() - 1).trim();

        List<String> elements = new ArrayList<>();
        int start = 0;
        int braceCount = 0;
        int bracketCount = 0;
        boolean isInQuotes = false;

        for (int i = 0; i < trimmedArray.length(); i++) {
            char ch = trimmedArray.charAt(i);

            if (ch == '"' && (i == 0 || trimmedArray.charAt(i - 1) != '\\')) {
                isInQuotes = !isInQuotes;
            }

            if (!isInQuotes) {
                if (ch == '{') {
                    braceCount++;
                } else if (ch == '}') {
                    braceCount--;
                } else if (ch == '[') {
                    bracketCount++;
                } else if (ch == ']') {
                    bracketCount--;
                } else if (ch == ',' && braceCount == 0 && bracketCount == 0) {
                    elements.add(trimmedArray.substring(start, i).trim());
                    start = i + 1;
                }
            }
        }

        elements.add(trimmedArray.substring(start).trim()); // Add the last element

        for (String element : elements) {
            if (!isValidElement(element)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Verifica se um elemento individual de um array JSON é válido.
     * Delega a validação do elemento para o validador de objetos JSON,
     * considerando tipos primitivos e estruturas aninhadas.
     * 
     * @param element A string que representa o elemento do array JSON a ser validado.
     * @return Verdadeiro se o elemento for um valor JSON válido; falso caso contrário.
     */
    private static boolean isValidElement(String element) {
        return JsonValidator_Object.isValidValue(element);
    }
}
