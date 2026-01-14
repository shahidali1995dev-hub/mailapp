# random-mail-backend

Basic Spring Boot + MongoDB backend scaffold.

Run:
- Install Java 17+, Maven, and MongoDB.
- Start MongoDB.
- Build and run:
  mvn clean package
  java -jar target/random-mail-backend-0.0.1-SNAPSHOT.jar

Notes:
- JWT secret is in application.yml (change for production).
- This scaffold is minimal but functional for internal app messaging.
