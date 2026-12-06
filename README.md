# Validador de IBAN en Java

Aplicación de consola en Java desarrollada en NetBeans siguiendo programación orientada a objetos para validar números IBAN 

## Estructura del proyecto

El código fuente se encuentra en `src/javaapplication50/`:

- Main.java: Punto de entrada de la aplicación; instancia el validador y la interfaz de consola.
- IBANValidator.java: Normaliza la entrada, valida longitud y formato y verifica los dígitos de control con el algoritmo módulo 97.
- IBANScanner.java: Gestiona la interacción por consola, muestra si el IBAN es correcto o incorrecto y controla el bucle de repetición.

## Requisitos

- Java JDK (versión 11 o superior).
- Apache NetBeans (opcional, si se abre o ejecuta desde el IDE).

## Ejecución del programa

### Desde NetBeans
1. Abre el proyecto en NetBeans.
2. Ejecuta Main.java (Run File o Run Project).

### Desde terminal (desde la carpeta raíz del proyecto)
```bash
javac -d build/classes src/javaapplication50/*.java
java -cp build/classes javaapplication50.Main
