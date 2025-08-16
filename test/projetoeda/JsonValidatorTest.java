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
public class JsonValidatorTest {
    
    /**
     * Test valid JSON strings (primitive types).
     */
    @Test
    public void testValidJsonPrimitives() {
        assertTrue(JsonValidator.isValidJson("\"string\"")); // Valid string
        assertTrue(JsonValidator.isValidJson("123"));       // Valid number
        assertTrue(JsonValidator.isValidJson("true"));      // Valid boolean
        assertTrue(JsonValidator.isValidJson("false"));     // Valid boolean
        assertTrue(JsonValidator.isValidJson("null"));      // Valid null
    }

    /**
     * Test invalid JSON strings.
     */
    @Test
    public void testInvalidJsonStrings() {
        assertFalse(JsonValidator.isValidJson("\"unterminated string"));
        assertFalse(JsonValidator.isValidJson("non-string"));
        assertFalse(JsonValidator.isValidJson("123string")); // Invalid number format
        assertFalse(JsonValidator.isValidJson("truetrue"));  // Invalid boolean
        assertFalse(JsonValidator.isValidJson("nullo"));     // Invalid null
    }

    /**
     * Test valid JSON objects.
     */
    @Test
    public void testValidJsonObjects() {
        assertTrue(JsonValidator.isValidJson("{\"key\": \"value\"}"));
        assertTrue(JsonValidator.isValidJson("{\"number\": 123, \"bool\": false}"));
    }

    /**
     * Test invalid JSON objects.
     */
    @Test
    public void testInvalidJsonObjects() {
        assertFalse(JsonValidator.isValidJson("{\"key\": \"value\"")); // Missing closing brace
        assertFalse(JsonValidator.isValidJson("{\"key\": value}"));    // Value not in quotes
    }

    /**
     * Test valid JSON arrays.
     */
    @Test
    public void testValidJsonArrays() {
        assertTrue(JsonValidator.isValidJson("[1, 2, 3]"));
        assertTrue(JsonValidator.isValidJson("[\"a\", \"b\", \"c\"]"));
        assertTrue(JsonValidator.isValidJson("[{\"key\": \"value\"}, [1, 2, 3]]"));
    }

    /**
     * Test invalid JSON arrays.
     */
    @Test
    public void testInvalidJsonArrays() {
        assertFalse(JsonValidator.isValidJson("[1, 2, 3")); // Missing closing bracket
        assertFalse(JsonValidator.isValidJson("[, 1, 2, 3]")); // Extra comma at the start
        assertFalse(JsonValidator.isValidJson("[1,, 2, 3]"));  // Double comma between elements
    }

    /**
     * Test JSON strings with unbalanced brackets.
     */
    @Test
    public void testUnbalancedBracketsJson() {
        assertFalse(JsonValidator.isValidJson("{[}")); // Unbalanced brackets
        assertFalse(JsonValidator.isValidJson("[{]}")); // Unbalanced brackets
    }
    
}
