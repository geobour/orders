(1) Install the required prerequisites, including Java JDK 17 or later, Maven 3.x, Git, an IDE such as IntelliJ IDEA or Eclipse, and a running MySQL Server.
(2) Create a MySQL database named ordersdb and ensure the database credentials match the configuration defined in application.properties.
(3) Clone the repository using Git and navigate into the project directory.
(4) Open the project in your IDE as a Maven project and allow Maven to download all required dependencies.
(5) Verify that the Spring Boot configuration is set to use MySQL and that spring.jpa.hibernate.ddl-auto is set to update so the database schema is created automatically.
(6) Build the application by running mvn clean install from the project root directory.
(7) Start the application from the IDE.
(8) Once the application starts successfully, it will be available at http://localhost:8080
(9) To test the API, import the provided Postman collection, call the authentication login endpoint to obtain a JWT token,
and include the token in the Authorization header as Bearer <token> when accessing secured endpoints such as the order APIs.