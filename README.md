# Validador e Conversor JSON

[English Version](README.en.md)

Projeto para a disciplina de 2º ano, Estruturas de Dados e Algoritmos (EDA).

Aplicação Java (Swing) para validar, visualizar e converter texto JSON em estruturas Java (`Map` / `List`). Inclui funcionalidade simples de desfazer (undo) e opções para guardar e carregar ficheiros.

## Funcionalidades

- Validação sintática de JSON (objetos, arrays, números, booleanos, `null` e strings com escapes básicos).
- Conversão para estruturas Java: `Map<String,Object>`, `List<Object>`, `Double`, `Boolean`, `String` e `null`.
- Interface gráfica com botões para: Abrir, Validar, Converter, Guardar, Limpar e Undo.
- Histórico dos estados do texto (para Undo).
- Testes unitários (JUnit 4).

## Como executar

1. Compilar (Windows, PowerShell ou CMD):
   ```
   javac -cp .;lib/junit-4.13.2.jar src/projetoeda/*.java
   ```
2. Executar:
   ```
   java -cp src projetoeda.MainProgram
   ```

Se utilizar outra estrutura de pastas/IDE, ajuste os caminhos conforme necessário.

## Exemplo de JSON

```json
{
  "id": 1,
  "nome": "Ana",
  "ativo": true,
  "tags": ["pt", "json"],
  "stats": { "itens": 3, "ok": false }
}
```

## Prints

UML / visão geral  
![UML](imgReadMe/0_uml.png)

JSON validado  
![JSON Válido](imgReadMe/2_jsonValidado.png)

Conversão para objeto  
![Conversão](imgReadMe/3_jsonConvertido.png)

Guardar ficheiro  
![Guardar](imgReadMe/4_guardarFicheiro.png)
