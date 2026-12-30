# Stories

One entry per feature, 6-8 lines, in my own words.

<!-- Template
## Feature name
Problem:
Solution:
Why:
Trade-off:
What broke:
Interview line:
-->

## Docker Compose setup
Problem: Multiple services need multiple commands to run.
Solution: Docker Compose
Why: Docker Compose solves that problem, and one command is enough to bring the whole infra up.
Trade-off: Compose works on my machine only, which is a single point of failure.
What broke: All data loss is possible in some cases, like down -v.
Interview line: I used docker compose up to start Postgres, Kafka, Redis and Kafka UI in a single command rather than 1 command per service.

## Common module: Money and PII masking
What broke: I placed the Money file in the wrong folder, but Maven requires it in src/main/java.
Trade-off: I chose long paise, but the downside is that percentages need another rounding step.
Interview line: I built Money as one common type that avoids double's precision problems and fails on overflow, and PII masking to prevent leaking sensitive info in logs.
