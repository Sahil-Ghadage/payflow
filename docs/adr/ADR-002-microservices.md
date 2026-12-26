# ADR-002: Use microservices instead of a modular monolith

Status: Accepted
Date: 2026-12-26

## Context
PayFlow is built by a solo developer and has no real users. Its goal is to learn the tech stack I might miss in my day-to-day work.

## Decision
Build PayFlow as microservices, each with its own database.

## Alternatives considered
Modular monolith: a good choice for a solo developer starting a new project. One transaction keeps money safe, there is one app to deploy, and debugging is simpler. Rejected because it would not teach the distributed patterns I want to learn.

## Consequences
Good:
- Services can be scaled independently (a learning goal here; PayFlow has no real load)
- Services can be deployed independently

Bad:
- No single transaction covers two databases, so they can disagree (data inconsistency)
- This needs extra patterns: outbox, saga with compensation, idempotent consumer

## When I would choose differently
For a small team with a tight deadline, microservices at the initial stage are overkill. I would start with a modular monolith for speed, and split out a service only when there is a real reason: one module needs very different scaling, or separate teams block each other's releases.
