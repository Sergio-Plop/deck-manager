CREATE TABLE card (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    card_type VARCHAR(255) NOT NULL,
    element_type VARCHAR(255),
    ability VARCHAR(255),
    hp INTEGER,
    keywords TEXT[]
);


CREATE TABLE card_relationship (
    card_id BIGINT NOT NULL,
    related_card_id BIGINT NOT NULL,
    PRIMARY KEY (card_id, related_card_id),
    CONSTRAINT fk_card_relationship_card
        FOREIGN KEY (card_id) REFERENCES card (id) ON DELETE CASCADE,
    CONSTRAINT fk_card_relationship_related
        FOREIGN KEY (related_card_id) REFERENCES card (id) ON DELETE CASCADE
);


CREATE TABLE attack (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    effect VARCHAR(255),
    damage INTEGER,
    card_id BIGINT NOT NULL,
    cost TEXT[],
    CONSTRAINT fk_attack_card
        FOREIGN KEY (card_id) REFERENCES card (id) ON DELETE CASCADE
);