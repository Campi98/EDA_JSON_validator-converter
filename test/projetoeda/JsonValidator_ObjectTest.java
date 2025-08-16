/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package projetoeda;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author joaoc
 */
public class JsonValidator_ObjectTest {
   
    @Test
    public void testIsValidJsonObject() {
        // Test with a valid JSON object
        String validJson = "{\"key\":\"value\"}";
        assertTrue(JsonValidator_Object.isValidJsonObject(validJson));

        // Test with an invalid JSON object (missing closing brace)
        String invalidJson = "{\"key\":\"value\"";
        assertFalse(JsonValidator_Object.isValidJsonObject(invalidJson));

        // Test with an invalid JSON object (extra closing brace)
        String extraBraceJson = "{\"key\":\"value\"}}";
        assertFalse(JsonValidator_Object.isValidJsonObject(extraBraceJson));

        // Test with a null JSON object
        String nullJson = null;
        assertFalse(JsonValidator_Object.isValidJsonObject(nullJson));

        // Test with an empty JSON object
        String emptyJson = "";
        assertFalse(JsonValidator_Object.isValidJsonObject(emptyJson));

        // Test with a valid nested JSON object
        String validNestedJson = "{\"outerKey\":{\"innerKey\":\"innerValue\"}}";
        assertTrue(JsonValidator_Object.isValidJsonObject(validNestedJson));

        // Test with an invalid nested JSON object (missing inner closing brace)
        String invalidNestedJson = "{\"outerKey\":{\"innerKey\":\"innerValue\"}";
        assertFalse(JsonValidator_Object.isValidJsonObject(invalidNestedJson));

        // Test with a nested JSON object containing an array
        String nestedJsonWithArray = "{\"outerKey\":{\"arrayKey\":[\"item1\", \"item2\"]}}";
        assertTrue(JsonValidator_Object.isValidJsonObject(nestedJsonWithArray));

        // Test with a deeply nested JSON object
        String deepNestedJson = "{\"outerKey\":{\"innerKey\":{\"deepKey\":\"deepValue\"}}}";
        assertTrue(JsonValidator_Object.isValidJsonObject(deepNestedJson));

        // Test with an invalid deeply nested JSON object (incorrect braces)
        String invalidDeepNestedJson = "{\"outerKey\":{\"innerKey\":{\"deepKey\":\"deepValue\"}}";
        assertFalse(JsonValidator_Object.isValidJsonObject(invalidDeepNestedJson));
    }
    
    @Test
    public void testIsValidJsonObjectWithValidJson() {
        String validJson = "{\"key\":\"value\"}";
        assertTrue(JsonValidator_Object.isValidJsonObject(validJson));
    }
    
    @Test
    public void testIsValidJsonObjectWithInvalidJsonMissingClosingBrace() {
        String invalidJson = "{\"key\":\"value\"";
        assertFalse(JsonValidator_Object.isValidJsonObject(invalidJson));
    }
    
    @Test
    public void testIsValidJsonObjectWithInvalidJsonExtraClosingBrace() {
        String extraBraceJson = "{\"key\":\"value\"}}";
        assertFalse(JsonValidator_Object.isValidJsonObject(extraBraceJson));
    }
    
    @Test
    public void testIsValidJsonObjectWithNullJson() {
        String nullJson = null;
        assertFalse(JsonValidator_Object.isValidJsonObject(nullJson));
    }
    
    @Test
    public void testIsValidJsonObjectWithEmptyJson() {
        String emptyJson = "";
        assertFalse(JsonValidator_Object.isValidJsonObject(emptyJson));
    }

    @Test
    public void testIsValidJsonObjectWithValidNestedJson() {
        String validNestedJson = "{\"outerKey\":{\"innerKey\":\"innerValue\"}}";
        assertTrue(JsonValidator_Object.isValidJsonObject(validNestedJson));
    }
    
    @Test
    public void testIsValidJsonObjectWithInvalidNestedJsonMissingClosingBrace() {
        String invalidNestedJson = "{\"outerKey\":{\"innerKey\":\"innerValue\"}";
        assertFalse(JsonValidator_Object.isValidJsonObject(invalidNestedJson));
    }
    
    @Test
    public void testIsValidJsonObjectWithNestedJsonContainingArray() {
        String nestedJsonWithArray = "{\"outerKey\":{\"arrayKey\":[\"item1\", \"item2\"]}}";
        assertTrue(JsonValidator_Object.isValidJsonObject(nestedJsonWithArray));
    }
    
    @Test
    public void testIsValidJsonObjectWithDeepNestedJson() {
        String deepNestedJson = "{\"outerKey\":{\"innerKey\":{\"deepKey\":\"deepValue\"}}}";
        assertTrue(JsonValidator_Object.isValidJsonObject(deepNestedJson));
    }
    
    @Test
    public void testIsValidJsonObjectWithInvalidDeepNestedJsonIncorrectBraces() {
        String invalidDeepNestedJson = "{\"outerKey\":{\"innerKey\":{\"deepKey\":\"deepValue\"}}";
        assertFalse(JsonValidator_Object.isValidJsonObject(invalidDeepNestedJson));
    }
}