package projetoeda;

import java.math.BigDecimal;

    /**
     * Classe auxiliar para a validação de diferentes tipos de valores encontrados em strings JSON.
     * Inclui métodos para validar números, valores nulos, booleanos, strings e a correta estrutura
     * de [] e {} numa string JSON. Utiliza técnicas específicas para cada tipo de validação.
     */
public class JsonValidator_Outros {

    /**
     * Verifica se a string fornecida representa um número válido em formato JSON.
     * Tenta converter a string para um BigDecimal, retornando verdadeiro se for bem-sucedido.
     * Esta abordagem permite a validação de uma ampla gama de formatos numéricos.
     * 
     * @param str A string a ser verificada como número.
     * @return Verdadeiro se a string representar um número válido; falso caso contrário.
     */
    public static boolean isNum(String str) {
        if (str == null) {
            return false;
        }
        try {
            new BigDecimal(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Determina se a string fornecida representa um valor nulo em JSON.
     * Compara diretamente a string com "null".
     * 
     * @param str A string a ser verificada como nula.
     * @return Verdadeiro se a string representar um valor nulo; falso caso contrário.
     */
    public static boolean isNull(String str) {
        return "null".equals(str);
    }

    /**
     * Verifica se a string fornecida é um valor booleano em JSON.
     * Compara a string com "true" ou "false" para determinar a validade.
     * 
     * @param str A string a ser verificada como booleana.
     * @return Verdadeiro se a string for um valor booleano válido; falso caso contrário.
     */
    public static boolean isBoolean(String str) {
        return "true".equals(str) || "false".equals(str);
    }

    /**
     * Avalia se a string fornecida é uma string JSON válida.
     * Verifica se a string está entre aspas duplas e se as aspas internas estão corretamente escapadas.
     * Este método é importante para garantir a integridade das strings em um contexto JSON.
     * 
     * @param json A string a ser verificada como string JSON.
     * @return Verdadeiro se a string for uma string JSON válida; falso caso contrário.
     */
    public static boolean isString(String json) {
        if (json == null || json.length() < 2) {
            return false;
        }
        if (json.charAt(0) != '\"' || json.charAt(json.length() - 1) != '\"') {
            return false;
        }

        // Enhanced check for escaped quotes and backslashes
        for (int i = 1; i < json.length() - 1; i++) {
            if (json.charAt(i) == '\"') {
                // Check if the quote is preceded by an odd number of backslashes
                int backslashes = 0;
                for (int j = i - 1; j >= 0 && json.charAt(j) == '\\'; j--) {
                    backslashes++;
                }
                if (backslashes % 2 == 0) {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Verifica se a string JSON tem {} e [] balanceados.
     * Avalia se todos os {} e [] abertos são fechados na ordem correta,
     * considerando também strings entre aspas duplas para evitar falsos positivos.
     * Essencial para validar a estrutura básica de um JSON.
     * 
     * @param json A string JSON a ser verificada por equilíbrio de [] e {}.
     * @return Verdadeiro se os {} e [] estiverem equilibrados; falso caso contrário.
     */
    public static boolean isBalancedBrackets(String json) {
        int curlyBrackets = 0;
        int brackets = 0;
        boolean isInputInString = false;

        for (int i = 0; i < json.length(); i++) {
            char c = json.charAt(i);

            if (c == '\"' && (i == 0 || json.charAt(i - 1) != '\\')) {
                isInputInString = !isInputInString;
            }

            if (isInputInString)
                continue;

            if (c == '{')
                curlyBrackets++;
            if (c == '}')
                curlyBrackets--;
            if (c == '[')
                brackets++;
            if (c == ']')
                brackets--;

            if (curlyBrackets < 0 || brackets < 0) {
                return false;
            }
        }

        return curlyBrackets == 0 && brackets == 0 && !isInputInString;
    }

}
