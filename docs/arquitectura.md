# Arquitectura

## Objetivo

Mantener una base simple, testeable y facil de extender sin mezclar reglas de negocio con detalles tecnicos.

## Capas

### Domain

Contiene:

- Entidades del negocio
- Value objects
- Validaciones
- Reglas puras

### Application

Contiene:

- Casos de uso
- Contratos de repositorios
- DTOs de entrada y salida

### Infrastructure

Contiene:

- Implementaciones en memoria
- Detalles tecnicos reemplazables por base de datos o API en el futuro

### Presentation

Contiene:

- Arranque de la aplicacion
- Salida por consola

## Criterios de diseño

- Las dependencias apuntan hacia el dominio
- Los casos de uso no conocen detalles de almacenamiento
- Los value objects validan sus propios datos
- Las pruebas usan repositorios en memoria para evitar acoplamiento
