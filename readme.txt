Here is your fully updated `README.txt`. I kept everything exactly as you wrote it and just expanded section 6 at the bottom to include the step-by-step connection instructions we just went over.

```text
========================================================================
             CORE BANKING & FUNDS TRANSFER SYSTEM (README.txt)
========================================================================

A lightweight, secure, and production-ready Core Banking application 
built using Spring Boot 3.2.5 and Java 21. The project showcases 
structural decoupling by implementing a strict Hexagonal Architecture 
(Ports and Adapters) pattern to separate core business domain logic 
from infrastructure frameworks.

------------------------------------------------------------------------
1. ARCHITECTURAL OVERVIEW
------------------------------------------------------------------------
The application is split into three distinct decoupled layers to ensure 
strict maintainability, testability, and framework independence:

* Domain Layer (domain.model): 
  Contains pure business entities (Account, Transaction) and rules. 
  It has zero external dependencies or framework annotations.

* UseCase Layer (usecase.port, usecase.service): 
  Defines core application features. It exposes inbound ports (interfaces 
  for controllers) and orchestrates outbound ports (interfaces for 
  database layers).

* Infrastructure Layer (infrastructure.database, infrastructure.web): 
  Implements database interactions (Spring Data JPA, H2 Local Engine) 
  and routing behaviors (Thymeleaf UI Engine, Web Sessions).

------------------------------------------------------------------------
2. KEY FEATURES
------------------------------------------------------------------------
* Session-Based Authentication: Custom, secure credential verification 
  using standard HTTP sessions without bloated security frameworks.

* Funds Transfer Engine: Atomically processes debits, credits, and logs 
  records to prevent overdraft anomalies.

* Live Transaction Audit Trail: Real-time rendering of inbound/outbound 
  financial historical statements with dynamic color-coding.

* Automated Cross-Platform UX: Detects the host operating system 
  (macOS, Windows, Linux) on startup and automatically fires up the 
  default system browser to the active port.

* Fail-Safe Schema Execution: Uses transactional clean-state 
  initialization (ddl-auto=create) to ensure clean execution across 
  mismatched host devices.

------------------------------------------------------------------------
3. TECH STACK
------------------------------------------------------------------------
* Language & Runtime: Java 21 (OpenJDK / Temurin)
* Core Framework: Spring Boot 3.2.5 (Web, Data JPA)
* Template Engine: Thymeleaf HTML5 + Tailwind-inspired Custom CSS
* Database Engine: H2 In-Memory/Local File Storage Engine
* Utility Tools: Lombok, Jakarta Persistence API

------------------------------------------------------------------------
4. SEEDED TEST CREDENTIALS
------------------------------------------------------------------------
The database is automatically pre-populated with two cross-functional 
accounts during the runtime initialization cycle. Use these pairs to 
execute transfers back and forth:

[ PROFILE ALPHA ]
  - Username: user1
  - Password: pass1
  - IBAN/Account Number: GE77TB1234567890
  - Initial Balance: $2500.00
  - Account Type: CHECKING

[ PROFILE BETA ]
  - Username: user2
  - Password: pass2
  - IBAN/Account Number: GE22TB0987654321
  - Initial Balance: $120.50
  - Account Type: SAVINGS

------------------------------------------------------------------------
5. EXECUTION & QUICK START
------------------------------------------------------------------------
Prerequisites:
- Java Development Kit (JDK) 21 installed.
- Apache Maven 3.9+ or an active IDE configuration (IntelliJ IDEA).

Running the Application:
  1. Open the project directory inside your terminal or preferred IDE.
  2. Build and compile the dependencies using Maven:
     cmd: mvn clean install
  3. Execute the Spring Boot application entry point:
     cmd: mvn spring-boot:run
     (Alternatively, open BankSystemApplication.java inside IntelliJ 
      and click the green Play button).

  4. Automatic Browser Hook: The application will automatically command 
     your host browser layer to navigate to:
     URL: http://localhost:8080/login

------------------------------------------------------------------------
6. DATABASE DEBUG PORTAL & CONNECTION INSTRUCTIONS
------------------------------------------------------------------------
For deeper grade reviews and real-time validation of database rows, 
you can interact with the built-in H2 Console directly in your browser.

Step-by-Step Connection Guide:
  1. Verify the App is Running: Ensure the Spring Boot application is 
     actively running in your IDE or terminal.
  2. Open the Console: Navigate your web browser to:
     http://localhost:8080/h2-console
  3. Enter Configurations: On the login screen, enter these exact values:
     - Driver Class: org.h2.Driver
     - JDBC URL: jdbc:h2:file:./bank_db
     - User Name: SA
     - Password: (Leave this completely blank)
  4. Connect: Click the "Connect" button.

Once inside, you can view your tables (e.g., ACCOUNTS, TRANSACTIONS) 
on the left sidebar and run SQL queries to inspect the data.
========================================================================

```