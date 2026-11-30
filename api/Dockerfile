FROM eclipse-temurin:25-jre
VOLUME /tmp
ARG JAVA_OPTS
ENV JAVA_OPTS=$JAVA_OPTS
COPY target/jd2-0.0.1-SNAPSHOT.jar jd2.jar
EXPOSE 3000
# ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar jd2.jar"]
# For Spring-Boot project, use the entrypoint below to reduce Tomcat startup time.
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -Djava.security.egd=file:/dev/./urandom -jar jd2.jar"]
