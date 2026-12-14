FROM eclipse-temurin:17-jre
WORKDIR /opt/h2
ARG H2_VERSION=2.3.232
ADD https://repo.maven.apache.org/maven2/com/h2database/h2/${H2_VERSION}/h2-${H2_VERSION}.jar /opt/h2/h2.jar
RUN mkdir -p /data
EXPOSE 9092 8082
CMD ["java", "-cp", "/opt/h2/h2.jar", "org.h2.tools.Server", "-tcp", "-tcpAllowOthers", "-tcpPort", "9092", "-web", "-webAllowOthers", "-webPort", "8082", "-baseDir", "/data"]
