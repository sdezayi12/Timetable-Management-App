# CW1 Group 11: Timetable Management Tool

## Compile and Run Instructions

### 1. Project Setup
- The project is to be run in **Eclipse for Java and Web Developers**.
- Import the `TimetableManagementTool` folder as an existing Eclipse project.

### 2. Build Path Configuration

#### Jakarta JAR Files to Download
- **JSP 3.0.0**: [Download](https://mvnrepository.com/artifact/jakarta.servlet.jsp/jakarta.servlet.jsp-api/3.0.0)
- **API 6.0.0**: [Download](https://mvnrepository.com/artifact/jakarta.servlet/jakarta.servlet-api/6.0.0)
- **API 6.1.0**: [Download](https://mvnrepository.com/artifact/jakarta.servlet/jakarta.servlet-api/6.1.0)

#### Adding JAR Files to the Build Path
1. Right-click the project in **Task Manager**.
2. Navigate to `Build Path -> Configure Build Path -> Java Build Path -> Libraries`.
3. Select **Classpath**.
4. Click `Add External JARs` and add the JAR files individually.
5. Click `Apply and Close`.

#### Managing Outdated JAR Files
- Remove any previous or outdated JAR files that display as `(missing)` from the **Classpath**, as they will prevent the JUnit tests from running.

### 3. Running JUnit Tests
1. Navigate to `Build Path -> Configure Build Path -> Java Build Path -> Libraries`.
2. Click `Add Library`.
3. Select `JUnit` and choose the `JUnit 5` library.
4. Click `Finish`, then `Apply and Close`.

### 4. Server Setup

#### Apache Tomcat Server
- Download **Apache Tomcat 10.1.34**: [Download](https://tomcat.apache.org)

#### Configuring the Server
1. Download and extract the Apache Tomcat server folder.
2. In Eclipse, open `Window -> View -> Server View`.
3. Click `Add Server`.
4. Select `Apache` and `Tomcat v10.1 Server`.
5. Under **Tomcat Installation Directory**, select the path of the extracted Apache Tomcat folder.
6. Click `Finish`.

#### Running the Project on the Server
1. Restart the server.
2. Open `DashboardController.java`.
3. Click `Run -> Run on Server`.
4. Select the **Tomcat server at localhost** and click `Finish`.
