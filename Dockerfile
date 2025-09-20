FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/nexus-battle-iv-users-0.0.1-SNAPSHOT.jar app.jar

ENV SPRING_PROFILES_ACTIVE=deploy
ENTRYPOINT ["java", "-jar", "app.jar"]