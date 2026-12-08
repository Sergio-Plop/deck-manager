# Pokémon Deck Manager

A microservices-based deck manager for the PokemonTCGP card game.

## Architecture

- **card-service** — Card catalog with basic CRUD operations
- **deck-service** — Deck management service. Stores card snapshots as cache.

## Quick Start

```bash
git clone https://github.com/Sergio-Plop/deck-manager.git deck-manager
cd deck-manager
docker compose up --build
```

- Cards API: http://localhost:8081
- Deck API: http://localhost:8082

## Status

Basic initialization complete: The app runs after a docker compose.\
TODOs: Complete CRUDs, add tests, implement some resilience and add events for async interservice communication

## Tech Stack

Java 27, Spring Boot 4, PostgreSQL, Docker.