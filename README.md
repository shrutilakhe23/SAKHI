# SAKHI – JSP + Spring MVC starter

Single Maven project starter inspired by the structure of the supplied SportSquad project.

## Stack
- Java 21
- Spring Boot 3.4.3
- Maven, WAR packaging
- Spring MVC + JSP
- Spring Data JPA + Hibernate
- MySQL Connector/J
- Spring Security and BCrypt password encoder
- Embedded Tomcat / Jasper / Jakarta JSTL

## 1. Create the database
In MySQL Workbench, execute `database/01-create-database.sql`.

## 2. Configure database credentials (Windows CMD)
Run these commands, replacing the password locally:
```cmd
setx DB_USERNAME "root"
setx DB_PASSWORD "YOUR_MYSQL_PASSWORD"
```
Close and reopen STS after setting variables. Do not commit credentials to Git.

## 3. Import into STS
1. Extract the ZIP.
2. In STS choose File > Import > Maven > Existing Maven Projects.
3. Select the extracted `SAKHI` root folder (the folder containing `pom.xml`).
4. Select the detected project and click Finish.
5. Right-click project > Maven > Update Project if needed.

## 4. Run
Right-click `SakhiApplication.java` > Run As > Spring Boot App.
Open `http://localhost:8080/`.

## Notes
- This starter includes one working JSP home page and basic MVC view resolution.
- Security is intentionally permissive for the initial scaffold only. Before adding real user or complaint data, implement authentication, role-based authorization, CSRF protection and access controls.
- The database schema will be built incrementally from JPA entities. `ddl-auto=update` is for local development, not production migrations.
- JSP is packaged for executable WAR development using embedded Tomcat. We will verify runtime JSP rendering in your STS environment before adding features.
