# PayFlow

Mini banking and payments platform. A learning project: no real money, no real users.

## Stack
Java 25, Spring Boot 4, Maven monorepo, PostgreSQL + Flyway, Kafka, Redis, Keycloak, Docker Compose, Kubernetes (Kind). The stack is locked: flag a missing tool, never add one.

## Rules
- Sahil writes the core logic: Money, ledger postings, idempotency, saga, outbox write, fraud rules. Do not write these for him.
- Sahil also writes specs, test scenarios, ADRs, postmortems and stories.
- Claude writes the rest and explains every file.
- One feature per session. Build only the current step.
- Money is BigDecimal or paise, never double.
- Each service owns its database. No service reads another service's tables.
- Schema changes go through Flyway only.
- Events stay backward compatible: add optional fields, never rename or remove.
- No secrets in Git. New settings go in `.env.example`.
- No TDD. Integration tests use Testcontainers. Money logic always has tests.
- Conventional Commits (`feat:`, `fix:`, `docs:`, `chore:`).

## Commands
- `./mvnw verify`: build and test everything
- `./mvnw -pl <module> -am verify`: build one module and what it depends on

## Docs
- `docs/progress.md`: read the last 3 lines first
- `docs/domain-model.md`, `docs/adr/`, `docs/stories.md`
