# Reto Técnico  QA Andrés Felipe Pérez Quintana- Serenity BDD + Cucumber + Screenplay (JQuery Datepicker)

## Requisitos
- Java 11+
- Maven 3.8+
- Google Chrome instalado

## Ejecutar
```bash
mvn clean verify
```
El reporte se genera en: `target/site/serenity/index.html`

## Escenarios
1. Seleccionar día 15 del mes actual.
2. Ir al próximo mes y seleccionar día 10.
3. Validar que el campo no permite edición manual (requiere que el input sea `readonly`).

