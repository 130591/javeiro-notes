FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

RUN apk add --no-cache wget unzip tar

COPY .mvn/ .mvn
COPY mvnw mvnw
COPY pom.xml pom.xml
COPY src src

RUN chmod +x mvnw

RUN ./mvnw dependency:go-offline

RUN apk add --no-cache inotify-tools
COPY docker-entrypoint.sh /docker-entrypoint.sh
RUN chmod +x /docker-entrypoint.sh
ENTRYPOINT ["/docker-entrypoint.sh"]