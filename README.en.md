# JSON Validator and Converter

[Versão em Português](README.md)

Project for the 2nd-year Data Structures and Algorithms (DSA/EDA) class.

Java (Swing) application to validate, view and convert JSON text into Java structures (`Map` / `List`). Includes a simple undo history and options to open and save files.

## Features

- Syntactic validation of JSON (objects, arrays, numbers, booleans, `null`, and strings with basic escape handling).
- Conversion into Java structures: `Map<String,Object>`, `List<Object>`, `Double`, `Boolean`, `String` and `null`.
- Graphical interface with buttons: Open, Validate, Convert, Save, Clear and Undo.
- Text history (for Undo).
- Unit tests (JUnit 4).

## How to Run

1. Compile (Windows / PowerShell or CMD):
   ```
   javac -cp .;lib/junit-4.13.2.jar src/projetoeda/*.java
   ```
2. Run:
   ```
   java -cp src projetoeda.MainProgram
   ```

If you use a different folder layout or an IDE build system, adjust the classpath accordingly.

## JSON Example

```json
{
  "id": 1,
  "nome": "Ana",
  "ativo": true,
  "tags": ["pt", "json"],
  "stats": { "itens": 3, "ok": false }
}
```

## Screenshots

UML / overview  
![UML](imgReadMe/0_uml.png)

Validated JSON  
![Valid JSON](imgReadMe/2_jsonValidado.png)

Conversion to object  
![Conversion](imgReadMe/3_jsonConvertido.png)

Save file  
![Save](imgReadMe/4_guardarFicheiro.png)