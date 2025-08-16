/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package projetoeda;

import java.util.List;
import java.util.Map;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author joaoc
 */
public class JsonLoaderTest {
    
    /**
     * Test loading a valid JSON object.
     */
    @Test
    public void testLoadJsonObject() {
        String jsonObject = "{\"key1\":\"value1\", \"key2\": 123}";
        Object result = JsonLoader.loadJson(jsonObject);
        assertTrue(result instanceof Map);

        Map<String, Object> resultMap = (Map<String, Object>) result;
        assertEquals("value1", resultMap.get("key1"));
        assertEquals(123.0, resultMap.get("key2"));
    }

    /**
     * Test loading a valid JSON array.
     */
    @Test
    public void testLoadJsonArray() {
        String jsonArray = "[\"item1\", 456]";
        Object result = JsonLoader.loadJson(jsonArray);
        assertTrue(result instanceof List);

        List<Object> resultList = (List<Object>) result;
        assertEquals("item1", resultList.get(0));
        assertEquals(456.0, resultList.get(1));
    }

    /**
     * Test loading invalid JSON.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testLoadInvalidJson() {
        String invalidJson = "{invalid json}";
        JsonLoader.loadJson(invalidJson);
    }

    /**
     * Test parsing nested JSON objects.
     */
    @Test
    public void testNestedJsonObject() {
        String nestedJson = "{\"outerKey\": {\"innerKey\": \"innerValue\"}}";
        Object result = JsonLoader.loadJson(nestedJson);
        assertTrue(result instanceof Map);

        Map<String, Object> resultMap = (Map<String, Object>) result;
        assertTrue(resultMap.get("outerKey") instanceof Map);

        Map<String, Object> innerMap = (Map<String, Object>) resultMap.get("outerKey");
        assertEquals("innerValue", innerMap.get("innerKey"));
    }

    /**
     * Test parsing nested JSON arrays.
     */
    @Test
    public void testNestedJsonArray() {
        String nestedJson = "[[\"innerItem1\", \"innerItem2\"]]";
        Object result = JsonLoader.loadJson(nestedJson);
        assertTrue(result instanceof List);

        List<Object> resultList = (List<Object>) result;
        assertTrue(resultList.get(0) instanceof List);

        List<Object> innerList = (List<Object>) resultList.get(0);
        assertEquals("innerItem1", innerList.get(0));
        assertEquals("innerItem2", innerList.get(1));
    }

    /**
     * Test parsing JSON with various data types.
     */
    @Test
    public void testJsonDataTypes() {
        String jsonData = "{\"string\":\"value\", \"number\": 789, \"boolean\": true, \"null\": null}";
        Object result = JsonLoader.loadJson(jsonData);
        assertTrue(result instanceof Map);

        Map<String, Object> resultMap = (Map<String, Object>) result;
        assertEquals("value", resultMap.get("string"));
        assertEquals(789.0, resultMap.get("number"));
        assertEquals(true, resultMap.get("boolean"));
        assertNull(resultMap.get("null"));
    }
    
}
