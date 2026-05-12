# Analizador con ANTLR4 y JavaScript

## Requisitos

- Node.js
- Java JDK
- Visual Studio Code

## Tecnologías utilizadas

- JavaScript
- ANTLR4

## Instalación

Ejecutar:

npm install

## Generar parser ANTLR

Ejecutar:

java -jar antlr-4.13.2-complete.jar -Dlanguage=JavaScript -visitor -o generated Calculator.g4

## Ejecutar el analizador

Ejecutar:

npm start

## Ejemplo válido

! saludar @ana --modo=formal

## Ejemplo inválido

! saludar @@@

## Aclaracion 

El proyecto fue generado inicialmente a partir de una plantilla de calculadora ANTLR4 y posteriormente adaptado para implementar un lenguaje de comandos. Por compatibilidad con la estructura generada automáticamente por ANTLR4, se conservaron algunos nombres de archivos originales.