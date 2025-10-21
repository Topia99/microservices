#Start with a nase image containing Java runtime
FROM openjdk:17-jdk-slim

#Telling anyone who use the package who own this docker image
MAINTAINER eazybytes.com

#There is a Jar inside /target, and copy the same Jar into docker image
COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar

#When someone is generate a container with this docker image, run this command.
#Start the Spring boot application with java jar
ENTRYPOINT ["java", "-jar", "accounts-0.0.1-SNAPSHOT.jar"]