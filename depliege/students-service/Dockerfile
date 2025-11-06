# Usa una imagen base con Java 17
FROM openjdk:17-jdk-slim

# Crea un directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia el archivo .jar generado por Maven al contenedor
COPY target/students-service-0.0.1-SNAPSHOT.jar app.jar

# Expón el puerto que usa tu servicio (ajústalo si no es 8080)
EXPOSE 8080

# Comando para ejecutar la app
ENTRYPOINT ["java", "-jar", "app.jar"]


