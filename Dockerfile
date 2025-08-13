FROM eclipse-temurin:17

WORKDIR /app

COPY build/libs/turnieio-scoreboard-0.4.jar turnieio-scoreboard.jar

EXPOSE 8083

CMD ["java", "-jar", "turnieio-scoreboard.jar"]