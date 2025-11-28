# Old:
# FROM eclipse-temurin:17-jre-alpine

# New (Java 21)
FROM eclipse-temurin:21-jre
# or alpine variant: eclipse-temurin:21-jre-alpine (if available)
ARG WAR_FILE=target/*.war
COPY ${WAR_FILE} /app/app.war
ENV JAVA_OPTS="-Xms256m -Xmx512m -Dspring.profiles.active=default"
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS -jar /app/app.war" ]
