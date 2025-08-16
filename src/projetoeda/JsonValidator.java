package projetoeda;

/**
 * Classe responsável pela validação de strings JSON.
 * Oferece métodos para verificar a validade de diferentes formatos JSON,
 * incluindo objetos, arrays e tipos primitivos como strings, números, booleanos e null.
 * Utiliza classes auxiliares para validar estruturas específicas dentro do JSON.
 */
public class JsonValidator {

    String string;

    /**
     * Constrói um validador JSON com a string fornecida.
     * Armazena a string JSON para ser validada através dos métodos desta classe.
     * 
     * @param json A string JSON a ser validada.
     */
    public JsonValidator(String json) {
        string = json;
    }

    /**
     * Avalia se a string fornecida é um JSON válido.
     * Verifica o equilíbrio de dos {} e [], além de validar
     * tipos primitivos JSON como strings, números, booleanos e null.
     * Também verifica se a string representa um objeto ou array JSON válido,
     * delegando a tarefa para validadores especializados.
     * 
     * @param json A string JSON a ser validada.
     * @return Verdadeiro se a string representar um JSON válido; falso caso contrário.
     */
    public static boolean isValidJson(String json) {
        json = json.trim();

        if (!JsonValidator_Outros.isBalancedBrackets(json)) {
            return false;
        }

        if (JsonValidator_Outros.isString(json) || JsonValidator_Outros.isNum(json)
                || JsonValidator_Outros.isBoolean(json) || JsonValidator_Outros.isNull(json)) {
            return true;
        }

        // Check if it's a JSON Object
        if (json.startsWith("{") && json.endsWith("}")) {
            return JsonValidator_Object.isValidJsonObject(json);
        }

        // Check if it's a JSON Array
        if (json.startsWith("[") && json.endsWith("]")) {
            return JsonValidator_Array.isValidJsonArray(json);
        }

        return false;
    }
}
