
FROM eclipse-temurin:25-jdk

WORKDIR /app

COPY . .

RUN mkdir -p build/classes \
    && find . -name "*.java" \
       -not -path "./.git/*" \
       -not -path "./build/*" \
       > build/sources.txt \
    && javac -d build/classes @build/sources.txt

CMD ["java", "-cp", "build/classes", "Application"]
