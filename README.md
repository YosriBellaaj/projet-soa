# Findly - Smart Lost & Found

Findly is a Java 17 SOA mini-project that combines a MySQL-backed REST API, a real Jakarta JAX-WS SOAP matching service, JAXB XML payloads, JAXP XSD validation/XPath, and a responsive vanilla-JS web interface.

## Quick start (Windows / IntelliJ)

1. Install JDK 17, Maven, MySQL 8 and Tomcat 10.1, then import this folder as a Maven project in IntelliJ.
2. In MySQL run `database/schema.sql`, then `database/sample-data.sql`.
3. Set the MySQL username/password in `src/main/resources/META-INF/persistence.xml` (the checked-in `CHANGE_ME` value is intentional).
4. Run `mvn clean package`; deploy `target/findly.war` to Tomcat 10.1.
5. Open `http://localhost:8080/findly/`. REST is under `/findly/api`; SOAP WSDL is `http://localhost:8080/findly/soap/matching?wsdl`.

Demo accounts: `admin@findly.local` and `sami@findly.local`; the sample BCrypt hash represents `password`. Change these for any real deployment.

## Architecture and course evidence

`webapp → REST/Jersey → services/JPA/Hibernate → MySQL`. The matching algorithm lives in `MatchingService` and is shared by the REST matching resource and `ObjectMatchingService` (SOAP). SOAP exposes a typed WSDL contract; the consumer generates a proxy from it, while JAX-WS dispatches calls to the service skeleton. REST models database resources and is preferred for browser CRUD/JSON. This demonstrates distributed interoperability without Java-specific RMI or CORBA coupling.

The XML evidence is in `src/main/resources/xml`: `items.xml`, `items.xsd`, and the JAXP utility with five XPath expressions (lost, found, Library, black, Electronics). `docs/SOAP_EXAMPLES.md` contains a SoapUI-ready request.

## API

Items: `GET/POST /api/items`, `GET/PUT/DELETE /api/items/{id}`, plus `/lost`, `/found`, `/search?q=`. Matches: `GET /api/matches`, `GET /api/matches/{id}`, `/user/{userId}`, `POST /analyze/{itemId}`, `PUT/DELETE /{id}`. Supporting CRUD: `/api/users`, `/api/claims`, and notification read/delete routes. Standard JSON status codes are used (200, 201, 204, 400, 404).

## Validation

Run `mvn test` for matching tests and `mvn package` for the WAR. SOAP requires deployed Tomcat; MySQL needs the configuration above.
