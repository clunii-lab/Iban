# Validador de IBAN español

Programa en Java que valida números IBAN españoles según el estándar
ISO 13616: formato (`ES` + 22 dígitos), longitud (24 caracteres) y
dígitos de control (módulo 97).

## Estructura

| Clase | Responsabilidad |
|-------|-----------------|
| `IBANValidator` | Lógica de validación (sin entrada/salida) |
| `IBANScanner`   | Interacción con el usuario y bucle de repetición |
| `Main`          | Punto de entrada |

## Compilar y ejecutar

```bash
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

## Generar JavaDoc

```bash
javadoc -d docs -encoding UTF-8 -charset UTF-8 -private src/*.java
```

Abre `docs/index.html` en el navegador.

## IBANs de prueba

- Correcto: `ES91 2100 0418 4502 0005 1332`
- Incorrecto (dígitos de control): `ES92 2100 0418 4502 0005 1332`
- Incorrecto (longitud): `ES91 2100 0418 4502 0005 133`
- Incorrecto (país): `DE89 3704 0044 0532 0130 00`

