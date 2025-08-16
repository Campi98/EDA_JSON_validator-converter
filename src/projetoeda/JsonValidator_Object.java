package projetoeda;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * Classe responsável pela validação de objetos JSON.
 * Oferece funcionalidades para verificar a validade estrutural de objetos JSON,
 * incluindo a correta delimitação por chaves e a validade de seus pares de propriedade-valor.
 * Utiliza métodos auxiliares para a validação detalhada de valores de diferentes tipos.
 */
public class JsonValidator_Object {

    /**
     * Determina se a string fornecida é um objeto JSON válido.
     * Verifica se a string começa com '{' e termina com '}', e se não está vazia.
     * Utiliza uma pilha para garantir que todas as chaves estão corretamente fechadas e aninhadas.
     * Chama o método `validatePropertyValues` para avaliar cada par de propriedade-valor do objeto.
     * 
     * @param json A string que representa o objeto JSON a ser validado.
     * @return Verdadeiro se a string representar um objeto JSON válido; falso caso contrário.
     */
    public static boolean isValidJsonObject(String json) {
        if (json == null || json.isEmpty()) {
            return false;
        }

        Stack<Character> stack = new Stack<>();
        boolean isInQuotes = false;

        for (int i = 0; i < json.length(); i++) {
            char ch = json.charAt(i);

            if (ch == '"') {
                isInQuotes = !isInQuotes;
            }

            if (!isInQuotes) {
                if (ch == '{') {
                    stack.push(ch);
                } else if (ch == '}') {
                    if (stack.isEmpty() || stack.pop() != '{') {
                        return false;
                    }
                }
            }
        }

        if (!stack.isEmpty()) {
            return false;
        }

        // Further validation for property-value pairs
        return validatePropertyValues(json);
    }

    /**
     * Avalia os pares de propriedade-valor de um objeto JSON.
     * Divide a string do objeto em pares separados, considerando [] e {} aninhados,
     * e verifica a validade de cada par utilizando `isValidValue` para avaliar os valores.
     * 
     * @param json A string do objeto JSON com os pares a serem validados.
     * @return Verdadeiro se todos os pares de propriedade-valor forem válidos; falso se algum for inválido.
     */
    private static boolean validatePropertyValues(String json) {
    // Remove the outer braces and trim the string
    String trimmedJson = json.substring(1, json.length() - 1).trim();

    List<String> pairs = new ArrayList<>();
    int start = 0;
    int braceCount = 0;
    int bracketCount = 0;
    boolean isInQuotes = false;

    for (int i = 0; i < trimmedJson.length(); i++) {
        char ch = trimmedJson.charAt(i);

        if (ch == '"' && (i == 0 || trimmedJson.charAt(i - 1) != '\\')) {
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
                pairs.add(trimmedJson.substring(start, i).trim());
                start = i + 1;
            }
        }
    }

    pairs.add(trimmedJson.substring(start).trim()); // Add the last pair

    for (String pair : pairs) {
        // Split each pair by colon to separate key and value
        String[] keyValue = pair.split(":", 2);

        if (keyValue.length < 2) {
            return false; // Invalid pair
        }

        // Assuming the key is always a string and the value is what we validate
        String value = keyValue[1].trim();

        // Validate the value based on its type
        if (!isValidValue(value)) {
            return false;
        }
    }

    return true;
}

    /**
     * Verifica se um valor individual de um objeto JSON é válido.
     * Avalia o valor com base no seu tipo: número, null, booleano, string, objeto ou array.
     * Delega a validação para validadores específicos conforme o tipo do valor.
     * 
     * @param value A string que representa o valor do objeto JSON a ser validado.
     * @return Verdadeiro se o valor for um tipo válido de JSON; falso caso contrário.
     */
    public static boolean isValidValue(String value) {
        // Check if the value is a number
        if (JsonValidator_Outros.isNum(value)) return true;
    
        // Check if the value is null
        if (JsonValidator_Outros.isNull(value)) return true;
    
        // Check if the value is a boolean
        if (JsonValidator_Outros.isBoolean(value)) return true;
    
        // Check if the value is a string
        if (JsonValidator_Outros.isString(value)) return true;

        // Check if the value is an object
        if (JsonValidator_Object.isValidJsonObject(value)) return true;

        // Check if the value is an array
        if (JsonValidator_Array.isValidJsonArray(value)) return true;
    
        // If none of the above, the value is invalid
        return false;
    }
}