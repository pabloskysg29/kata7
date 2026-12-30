
# Kata 7 – Integración y entrega continua

## Descripción

Séptima kata de la asignatura Ingeniería del Software II de la Universidad de Las Palmas de Gran Canaria.

El objetivo de esta práctica es implementar un proceso de integración y entrega continua mediante GitHub Actions, reutilizando el servicio web de Fibonacci desarrollado en la Kata 5.

## Tecnologías

- Java 27
- Maven
- Javalin
- Gson
- JUnit 5
- GitHub Actions
- Docker, NGINX y Consul

## Integración continua

El workflow se ejecuta automáticamente al realizar un push en la rama main, en las ramas de los intentos o al publicar una etiqueta de versión.

El proceso realiza las siguientes operaciones:

1. Descarga el repositorio.
2. Configura el entorno Java.
3. Compila el proyecto.
4. Ejecuta las pruebas unitarias.
5. Genera el JAR ejecutable.
6. Guarda el resultado como artefacto.
7. Publica una release cuando se crea una etiqueta de versión.

## Compilación y pruebas

Desde la raíz del proyecto:

```bash
mvn clean verify
```

Para ejecutar únicamente las pruebas unitarias:

```bash
mvn test
```

## Ejecución

Con Docker iniciado:

```bash
mvn clean package
bash scripts/trial.sh comprobacion auto
```

## Repeticiones

- Intento 1: automatización de la compilación y generación de artefactos.
- Intento 2: incorporación de pruebas unitarias de Fibonacci.
- Intento 3: automatización de la publicación de releases.

## Verificación

Las pruebas unitarias comprueban secuencias vacías, secuencias de un término, los diez primeros términos, el límite máximo y las entradas fuera del rango permitido.

Los resultados de las ejecuciones pueden consultarse en:

- [GitHub Actions](https://github.com/pabloskysg29/kata7/actions)
- [Releases](https://github.com/pabloskysg29/kata7/releases)

## Autor

Pablo Santana González

Universidad de Las Palmas de Gran Canaria
