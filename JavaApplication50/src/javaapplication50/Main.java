/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication50;

/**
 *
 * @author jony
 */
/**
 * Punto de entrada del programa de validación de IBAN.
 */
public class Main {

    /**
     * Crea el validador y el gestor de interacción, y arranca el programa.
     *
     * @param args argumentos de línea de comandos (no se utilizan)
     */
    public static void main(String[] args) {
        IBANValidator validator = new IBANValidator();
        IBANScanner interfaz = new IBANScanner(validator);
        interfaz.iniciar();
    }
}
