FROM maven:latest
WORKDIR /app
COPY . .
RUN mvn -q package
CMD ["java", "-jar", "target/enterprise-hello-world.jar"]
