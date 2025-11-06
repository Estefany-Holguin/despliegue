# Imagen base de Java (ajusta a la versión de tu proyecto)
FROM openjdk:17-jdk-slim

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia el .jar generado al contenedor
COPY target/api-gateway-0.0.1-SNAPSHOT.jar app.jar

# Expón el puerto (ajústalo al que usa tu microservicio)
EXPOSE 8080

# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "app.jar"]
