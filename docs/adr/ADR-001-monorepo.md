# ADR-001: Use a monorepo

Status: Accepted
Date: 2026-12-26

## Context
Building PayFlow application where roughly 7 services are there and I'm a solo developer.

## Decision
Keep all services in one Git repo.

## Alternatives considered
Polyrepo is good when independent teams are working separately per service.

## Consequences
Good:
- A change across services is one commit, and the compiler catches mismatches
- Versions live in the parent pom.xml, so services can't drift apart

Bad:
- By default every push builds all 7 services; CI path filters reduce this
- Does not solve deployment order: events must stay backward compatible
