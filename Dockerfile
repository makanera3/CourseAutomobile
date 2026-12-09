
FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY *.java ./

RUN mkdir -p build/classes \
    && javac -encoding UTF-8 -d build/classes *.java

CMD ["java", "-cp", "build/classes", "SimulationAutomatique"]
