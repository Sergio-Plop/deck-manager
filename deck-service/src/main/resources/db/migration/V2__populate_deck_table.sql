insert into card_snapshot(card_id,name) values (1, 'Charmander');
insert into card_snapshot(card_id,name) values (2, 'Charmeleon');

insert into deck(name) values ('Charmander deck');

insert into deck_slot(deck_id, card_id, quantity) values (1, 1, 2);
insert into deck_slot(deck_id, card_id, quantity) values (1, 2, 2);