CREATE TABLE deck (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);


CREATE TABLE card_snapshot (
    card_id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);


CREATE TABLE deck_slot (
    id BIGSERIAL PRIMARY KEY,
    deck_id BIGINT NOT NULL,
    card_id BIGINT NOT NULL,
    quantity INTEGER NOT NULL,
    FOREIGN KEY (deck_id) REFERENCES deck(id) ON DELETE CASCADE,
    FOREIGN KEY (card_id) REFERENCES card_snapshot(card_id),
    UNIQUE (deck_id, card_id) -- The composite unique constraint
);