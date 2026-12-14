# Pokémon Deck Manager

A microservices-based deck manager for the PokemonTCGP card game.

## Quick Start

```bash
git clone https://github.com/Sergio-Plop/deck-manager.git deck-manager
cd deck-manager
cp .env.example .env
docker compose up --build
```
## API

### Cards
- `POST /api/cards` —  create a card
- `GET /api/cards` — get a list of all cards
- `GET /api/cards/{id}` — find a card by id
- `GET /api/cards/name/{name}` — find a card by name. I'm planning on updating this endpoint to return all cards that contain the query text.
- `DELETE /api/cards/{id}` — delete a card by id

As cards in this game are never changed, I didn't include an update endpoint. If at any point should a card be edited, just delete it and make it anew.

### Decks
- `POST /api/decks` — create a deck
- `GET /api/decks` — get a list of all decks
- `GET /api/decks/{id}` — find a deck by id
- `PUT /api/decks/{id}` — replace a deck's name and/or card list
- `DELETE /api/decks/{id}` — delete a deck
- 
### Useful URLs
- Cards base url: http://localhost:8081
- Cards Swagger: http://localhost:8081/swagger-ui/index.html
- Deck base url: http://localhost:8082
- Deck Swagger: http://localhost:8082/swagger-ui/index.html

 Swagger links are for development and for demos only.

## Architecture

- **card-service** — Card catalog with basic CRUD operations
- **deck-service** — Deck management service. Stores card snapshots as cache.

## Status

Basic initialization complete: The app runs after a docker compose.\
TODOs: Complete CRUDs, add tests, implement some resilience and add events for async interservice communication

## Tech Stack

Java 27, Spring Boot 4, PostgreSQL, Docker.