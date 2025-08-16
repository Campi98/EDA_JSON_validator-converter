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
public class JsonValidator_OutrosTest {
    
    public JsonValidator_OutrosTest() {
    }
    
    /**
     * Test of isNum method, of class JsonValidator_Outros.
     */
    @Test
    public void testIsNum() {
        assertTrue(JsonValidator_Outros.isNum("123"));
        assertTrue(JsonValidator_Outros.isNum("0.45"));
        assertTrue(JsonValidator_Outros.isNum("-789"));
        assertTrue(JsonValidator_Outros.isNum("1.23e-4"));
        
        assertFalse(JsonValidator_Outros.isNum(null));
        assertFalse(JsonValidator_Outros.isNum(""));
        assertFalse(JsonValidator_Outros.isNum("abc"));
        assertFalse(JsonValidator_Outros.isNum("12a"));
    }

    /**
     * Test of isNull method, of class JsonValidator_Outros.
     */
    @Test
    public void testIsNull() {
        assertTrue(JsonValidator_Outros.isNull("null"));
        
        assertFalse(JsonValidator_Outros.isNull(null));
        assertFalse(JsonValidator_Outros.isNull(""));
        assertFalse(JsonValidator_Outros.isNull("abc"));
    }

    /**
     * Test of isBoolean method, of class JsonValidator.
     */
    @Test
    public void testIsBoolean() {
        assertTrue(JsonValidator_Outros.isBoolean("true"));
        assertTrue(JsonValidator_Outros.isBoolean("false"));

        assertFalse(JsonValidator_Outros.isBoolean(null));
        assertFalse(JsonValidator_Outros.isBoolean(""));
        assertFalse(JsonValidator_Outros.isBoolean("abc"));
        assertFalse(JsonValidator_Outros.isBoolean("True"));
        assertFalse(JsonValidator_Outros.isBoolean("False"));
    }

    /**
     * Test of isBalancedBrackets method, of class JsonValidator_Outros.
     */
    @Test
    public void testIsBalancedBrackets() {
        // Test with balanced brackets
        assertTrue(JsonValidator_Outros.isBalancedBrackets("{}"));
        assertTrue(JsonValidator_Outros.isBalancedBrackets("[]"));
        assertTrue(JsonValidator_Outros.isBalancedBrackets("{}[]"));
        assertTrue(JsonValidator_Outros.isBalancedBrackets("{[]}"));
        assertTrue(JsonValidator_Outros.isBalancedBrackets("{[{}]}"));

        // Test with unbalanced brackets
        assertFalse(JsonValidator_Outros.isBalancedBrackets("{"));
        assertFalse(JsonValidator_Outros.isBalancedBrackets("}"));
        assertFalse(JsonValidator_Outros.isBalancedBrackets("["));
        assertFalse(JsonValidator_Outros.isBalancedBrackets("]"));
        assertFalse(JsonValidator_Outros.isBalancedBrackets("{]"));
        assertFalse(JsonValidator_Outros.isBalancedBrackets("[}"));
        assertFalse(JsonValidator_Outros.isBalancedBrackets("{[}]{}{"));
    }

    /**
     * Test of isString method, of class JsonValidator.
     */
    @Test
    public void testIsString() {
        assertTrue(JsonValidator_Outros.isString("\"valid string\""));
        assertTrue(JsonValidator_Outros.isString("\"\"")); // Empty string is considered a valid string
        assertTrue(JsonValidator_Outros.isString("\"escaped \\\"quotes\\\" inside\""));

        assertFalse(JsonValidator_Outros.isString(null));
        assertFalse(JsonValidator_Outros.isString(""));
        assertFalse(JsonValidator_Outros.isString("\"unterminated string"));
        assertFalse(JsonValidator_Outros.isString("non-string"));
        assertFalse(JsonValidator_Outros.isString("\"unescaped\" quotes inside"));
    }
    
}
