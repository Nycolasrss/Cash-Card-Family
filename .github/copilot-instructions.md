<!-- Instruções curtas para agentes de código (Copilot/agents) que editam este repositório -->
# Copilot instructions — CashCard service

- Purpose: ajudar agentes a serem imediatamente produtivos neste serviço Spring Boot leve.

- Quick facts:
  - Java 21 (toolchain configurado em `build.gradle`).
  - Spring Boot 3.5.7, artefato principal em `src/main/java/example/cashcard/CashcardApplication.java`.
  - Projeto sem banco de dados; dependências principais: `spring-boot-starter-web` e `spring-boot-starter-test`.

- Build / run (PowerShell on Windows):
  - Build & test: `./gradlew test` or on Windows `./gradlew.bat test` (run from repository root `cashcard/cashcard`).
  - Run app locally: `./gradlew bootRun` or `./gradlew.bat bootRun`.
  - Create jar: `./gradlew bootJar`.
  - Test report: `build/reports/tests/test/index.html`.

- Key files & paths (use them as anchors when making changes):
  - `build.gradle` — Java toolchain (Java 21), plugins, dependencies and test config.
  - `src/main/java/example/cashcard/` — aplicação, controllers, services.
  - `src/main/resources/application.properties` — configurações runtime.
  - `src/test/java/example/cashcard/` — testes unitários / de integração (JUnit 5).

- Project-specific conventions and patterns:
  - Package root: `example.cashcard`. Keep new code under this namespace.
  - Tests use JUnit Platform (`useJUnitPlatform()` in `build.gradle`) and naming `*Test`.
  - Minimal layering: controllers/services in `src/main/java/example/cashcard`; there is no persistence layer by default.
  - Keep changes small and add/adjust tests for any logic change.

- Integration points & dependencies to watch for:
  - No external DB or message bus configured in `build.gradle` — adding one requires new dependencies and integration tests.
  - Web endpoints rely on Spring MVC auto-config; prefer adding controllers under `example.cashcard.web` (or `controller`) for clarity.

- How agents should modify code here (practical rules):
  - Always run `./gradlew test` locally after changes; fix failing tests before committing.
  - If adding dependencies, update `build.gradle` and run a full `./gradlew build` to ensure toolchain/JDK compatibility.
  - When adding endpoints, include an example unit test in `src/test/java/example/cashcard/` using MockMvc or WebTestClient.

- Model preferences / platform note:
  - If your operator wants agents or workflows to prefer a specific LLM (example request: "Enable Claude Haiku 4.5 for all clients"), that is an environment/platform configuration outside this repo — include a clear request in project docs or deployment configuration for platform admins.
  - Suggested text to include elsewhere when you want to request that model for human reviewers / infra team:
    > Request: Enable Claude Haiku 4.5 for all clients — platform admin must configure model routing.

- Examples taken from codebase:
  - Main class: `src/main/java/example/cashcard/CashcardApplication.java` (Spring Boot entrypoint).
  - Tests and reports: see `src/test/java/example/cashcard/CashCardJsonTest.java` and `build/reports/tests/test/index.html`.

- If something is unclear, ask for:
  - Desired runtime (JDK installation vs. Gradle toolchain provisioning).
  - Whether agents should change coding style or preserve existing patterns.

- Be concise in edits, run tests, and ask for feedback when you touch application boundaries (controllers/services). 