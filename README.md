Microservices demo (Spring Boot 3 + Java 17 + Lombok)

This workspace contains a small multi-module Gradle project demonstrating a microservices-style layout:

- `common` - shared library with constants and common utilities (uses Lombok)
- `service-a` - Spring Boot 3 microservice exposing a /hello endpoint
- `service-b` - another Spring Boot 3 microservice exposing a /hello endpoint

Requirements
- Java 17 JDK installed (used by Gradle toolchain)
- Gradle wrapper is included; use `gradlew.bat` on Windows
- For IDE support of Lombok, install the Lombok plugin in your editor (IDEA/Eclipse) and enable annotation processing

Build & run
Open a PowerShell in the repository root and run:

```powershell
# build everything
.\gradlew.bat clean build

# run service A
.\gradlew.bat :service-a:bootRun

# run service B (in another terminal)
.\gradlew.bat :service-b:bootRun
```

Each service will start with an embedded Tomcat on a different port (by default both try 8080). To run both at the same time, configure different server.port values, for example:

```powershell
.\gradlew.bat :service-a:bootRun --args='--server.port=8081'
.\gradlew.bat :service-b:bootRun --args='--server.port=8082'
```

Notes
- This is a minimal starting point. You can add a gateway, discovery, config server, messaging, or Docker files next depending on your microservices architecture needs.

