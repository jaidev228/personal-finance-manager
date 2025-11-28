# Use a slim JRE image
FROM eclipse-temurin:17-jre-alpine

ARG WAR_FILE=target/*.war
# Copy the built WAR into image
COPY ${WAR_FILE} /app/app.war

# JVM options (override at runtime with -e JAVA_OPTS="..." in docker run)
ENV JAVA_OPTS="-Xms256m -Xmx512m -Dspring.profiles.active=default"

# Run the WAR as an executable jar
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS -jar /app/app.war" ]