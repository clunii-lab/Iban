/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication50;

/**
 *
 * @author jony
 */
import java.text.Normalizer;
import java.util.Scanner;

/**
 * Gestiona la interacción con el usuario por consola: pide IBANs,
 * muestra resultados y pregunta si se desea continuar.
 * Delega la validación en {@link IBANValidator}.
 */
public class IBANScanner {

    /** Lector de la entrada estándar. */
    private final Scanner scanner;

    /** Objeto que realiza la validación. */
    private final IBANValidator validator;

    /**
     * Crea un gestor de interacción.
     *
     * @param validator validador que se usará para comprobar los IBAN
     */
    public IBANScanner(IBANValidator validator) {
        this.validator = validator;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Ejecuta el bucle principal: pide un IBAN, lo valida, muestra el
     * resultado y pregunta si se desea validar otro.
     */
    public void iniciar() {
        System.out.println("=== Validador de IBAN español (ISO 13616) ===");
        boolean continuar;
        do {
            System.out.print("\nIntroduce un IBAN español (ej. ES91 2100 0418 4502 0005 1332): ");
            String entrada = scanner.hasNextLine() ? scanner.nextLine() : "";

            if (validator.validar(entrada)) {
                System.out.println("✔ IBAN CORRECTO: " + validator.normalizar(entrada));
            } else {
                System.out.println("✘ IBAN INCORRECTO. " + validator.getUltimoError());
            }
            continuar = preguntarSiContinuar();
        } while (continuar);

        System.out.println("\nPrograma finalizado. ¡Hasta pronto!");
        scanner.close();
    }

    /**
     * Pregunta al usuario si desea validar otro IBAN. Repite la pregunta
     * hasta recibir una respuesta reconocida (s, si, sí, n, no, en
     * cualquier combinación de mayúsculas/minúsculas y acentos).
     *
     * @return {@code true} si desea continuar, {@code false} si quiere salir
     */
    private boolean preguntarSiContinuar() {
        while (true) {
            System.out.print("¿Quieres validar otro IBAN? (s/n): ");
            if (!scanner.hasNextLine()) {
                return false; // fin de la entrada: salir sin error
            }
            String r = Normalizer.normalize(scanner.nextLine().trim(), Normalizer.Form.NFD)
                    .replaceAll("\\p{M}", "")
                    .toLowerCase();
            if (r.equals("s") || r.equals("si") || r.equals("y") || r.equals("yes")) {
                return true;
            }
            if (r.equals("n") || r.equals("no")) {
                return false;
            }
            System.out.println("Respuesta no válida. Escribe 's' o 'n'.");
        }
    }
}
