package projetoeda;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Classe responsável por carregar e converter dados JSON em objetos Java.
 * Suporta tanto objetos JSON (representados como Map(String, Object)) quanto
 * arrays JSON (representados como List(Object)). Esta classe utiliza validadores
 * específicos para garantir que o JSON fornecido é válido antes da conversão.
 */

public class JsonLoader {

    /**
     * Carrega e converte uma string JSON num objeto Java correspondente.
     * Determina se a string representa um objeto JSON ou um array JSON
     * e delega a tarefa para o método apropriado. Lança IllegalArgumentException
     * se a string não for um JSON válido.
     * 
     * @param json A string JSON a ser convertida.
     * @return Um objeto Map(String, Object) para JSONs de objeto ou uma List(Object)
     *         para JSONs de array.
     */
    public static Object loadJson(String json) {
        if (JsonValidator_Object.isValidJsonObject(json)) {
            return loadJsonObject(json);
        } else if (JsonValidator_Array.isValidJsonArray(json)) {
            return loadJsonArray(json);
        } else {
            throw new IllegalArgumentException("Invalid JSON");
        }
    }

    /**
     * Converte uma string JSON de objeto num Map(String, Object).
     * Extrai pares chave-valor da string JSON e insere-os no map.
     * Chama `parseValue` para converter corretamente cada valor.
     * 
     * @param json A string JSON que representa um objeto.
     * @return Um map que representa o objeto JSON.
     */
    private static Map<String, Object> loadJsonObject(String json) {
        Map<String, Object> map = new HashMap<>();
        String trimmedJson = json.substring(1, json.length() - 1).trim();
        List<String> pairs = extractPairs(trimmedJson);

        for (String pair : pairs) {
            String[] keyValue = pair.split(":", 2);
            String key = keyValue[0].trim().replace("\"", "");
            String value = keyValue[1].trim();
            Object parsedValue = parseValue(value);

            map.put(key, parsedValue);
        }

        return map;
    }

    /**
     * Converte uma string JSON de array numa List<Object>.
     * Divide a string JSON em elementos individuais, tratando corretamente
     * os casos em que há arrays ou objetos aninhados.
     * Cada elemento é convertido e adicionado à lista.
     * 
     * @param json A string JSON que representa um array.
     * @return Uma lista que representa o array JSON.
     */
    private static List<Object> loadJsonArray(String json) {
        List<Object> list = new ArrayList<>();
        String arrayContent = json.substring(1, json.length() - 1);
        String[] elements = arrayContent.split(",(?![^\\[]*\\])"); // Split on commas not inside brackets

        for (String element : elements) {
            list.add(parseValue(element.trim()));
        }

        return list;
    }

    /**
     * Analisa e converte um valor JSON no seu correspondente.
     * Trata diferentes tipos de dados JSON, como números, booleanos,
     * null, strings e estruturas aninhadas (objetos e arrays).
     * 
     * @param value A string JSON a ser analisada e convertida.
     * @return O objeto Java correspondente ao valor JSON.
     */
    private static Object parseValue(String value) {
        if (value.startsWith("{") && value.endsWith("}") && JsonValidator_Object.isValidJsonObject(value)) {
            return loadJsonObject(value);
        } else if (value.startsWith("[") && value.endsWith("]") && JsonValidator_Array.isValidJsonArray(value)) {
            return loadJsonArray(value);
        } else if (JsonValidator_Outros.isNum(value)) {
            return Double.parseDouble(value);
        } else if (JsonValidator_Outros.isNull(value)) {
            return "null";
        } else if (JsonValidator_Outros.isBoolean(value)) {
            return Boolean.parseBoolean(value);
        } else if (JsonValidator_Outros.isString(value)) {
            return value.replace("\"", "");
        }
        return value + "\n";
    }

    /**
     * Extrai pares chave-valor de uma string JSON de objeto.
     * Trata corretamente strings entre aspas e estruturas aninhadas,
     * assegurando a correta divisão dos pares.
     * 
     * @param json A string JSON de onde os pares serão extraídos.
     * @return Uma lista de strings, cada uma representando um par chave-valor.
     */
    private static List<String> extractPairs(String json) {
        List<String> pairs = new ArrayList<>();
        int start = 0;
        int braceCount = 0;
        boolean isInQuotes = false;

        for (int i = 0; i < json.length(); i++) {
            char ch = json.charAt(i);
            if (ch == '"' && (i == 0 || json.charAt(i - 1) != '\\')) {
                isInQuotes = !isInQuotes;
            }
            if (!isInQuotes) {
                if (ch == '{' || ch == '[') {
                    braceCount++;
                } else if (ch == '}' || ch == ']') {
                    braceCount--;
                } else if (ch == ',' && braceCount == 0) {
                    pairs.add(json.substring(start, i).trim());
                    start = i + 1;
                }
            }
        }

        pairs.add(json.substring(start).trim()); // Add the last pair
        return pairs;
    }
}
