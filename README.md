# DLUXE Manager

Base Java para administrar el negocio de detallado automotriz DLUXE CarDetail GDL.

## Objetivo

Este proyecto nace como una base limpia y profesional para practicar y demostrar:

- Principios SOLID
- Clean code
- Arquitectura por capas
- Pruebas unitarias
- Versionado semantico
- Documentacion tecnica

## Alcance inicial

- Clientes
- Vehiculos
- Catalogo de servicios
- Cotizaciones
- Ordenes de trabajo
- Resumen general del negocio

## Estructura

- `domain`: entidades, value objects y reglas del negocio
- `application`: casos de uso y contratos
- `infrastructure`: implementaciones en memoria
- `presentation`: entrada por consola
- `bootstrap`: ensamblado de dependencias

## Requisitos

- Java 17+
- Maven 3.9+

## Ejecutar

```bash
./scripts/test.sh
./scripts/build.sh
java -jar target/dluxe-manager.jar
```

## Versiones

- `0.1.0` Base funcional con dominio, use cases, repositorios en memoria y pruebas

## Documento de entrega

La guia para entregar este proyecto esta en `docs/entrega.md` y el PDF de entrega esta en `docs/Entrega-DLUXE.pdf`.

## Repositorio

Repositorio sugerido para publicar:

`https://github.com/tu-usuario/dluxe-manager`
