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
public class JsonValidator_ArrayTest {
    
    /**
     * Test valid JSON arrays.
     */
    @Test
    public void testValidJsonArrays() {
        assertTrue(JsonValidator_Array.isValidJsonArray("[1, 2, 3]"));
        assertTrue(JsonValidator_Array.isValidJsonArray("[\"string1\", \"string2\"]"));
        assertTrue(JsonValidator_Array.isValidJsonArray("[{\"key1\": \"value1\"}, {\"key2\": \"value2\"}]"));
        assertTrue(JsonValidator_Array.isValidJsonArray("[[1, 2, 3], [{\"key\": \"value\"}]]"));
    }

    /**
     * Test invalid JSON arrays.
     */
    @Test
    public void testInvalidJsonArrays() {
        assertFalse(JsonValidator_Array.isValidJsonArray(null));
        assertFalse(JsonValidator_Array.isValidJsonArray(""));
        assertFalse(JsonValidator_Array.isValidJsonArray("not an array"));
        assertFalse(JsonValidator_Array.isValidJsonArray("[1, 2, 3")); // Missing closing bracket
        assertFalse(JsonValidator_Array.isValidJsonArray("1, 2, 3]")); // Missing opening bracket
        assertFalse(JsonValidator_Array.isValidJsonArray("[{\"key\": \"value\",]")); // Invalid element
        assertFalse(JsonValidator_Array.isValidJsonArray("[1, 2,, 3]")); // Extra comma
    }

    /**
     * Test JSON arrays with nested structures.
     */
    @Test
    public void testNestedJsonArrays() {
        assertTrue(JsonValidator_Array.isValidJsonArray("[[1, 2], [3, 4]]"));
        assertFalse(JsonValidator_Array.isValidJsonArray("[[1, 2, 3, {\"key\": \"value\"]")); // Missing closing brace
        assertFalse(JsonValidator_Array.isValidJsonArray("[{\"key\": [\"value\"}]]")); // Invalid nested object
    }

    /**
     * Test JSON arrays with various types of elements.
     */
    @Test
    public void testJsonArraysWithVariousElements() {
        assertTrue(JsonValidator_Array.isValidJsonArray("[1, \"string\", true, null]"));
        assertFalse(JsonValidator_Array.isValidJsonArray("[1, unquotedString, true, null]")); // Unquoted string
        assertFalse(JsonValidator_Array.isValidJsonArray("[1, \"string\", notABoolean, null]")); // Invalid boolean
        assertFalse(JsonValidator_Array.isValidJsonArray("[1, \"string\", true, somethingElse]")); // Invalid null
    }
    
}
