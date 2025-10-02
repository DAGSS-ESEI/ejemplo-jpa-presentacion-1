# JPA Simple Example

Este es un ejemplo básico de JPA (Java Persistence API) que demuestra:
- Configuración de EntityManager
- Persistencia de entidades
- Consultas básicas

## Ejecución

Para compilar y ejecutar el proyecto:

```bash
mvn compile exec:java -Dexec.mainClass="example.Main"
```

El programa creará dos usuarios (Alice y Bob), los persistirá en la base de datos y luego los consultará y mostrará por consola.
