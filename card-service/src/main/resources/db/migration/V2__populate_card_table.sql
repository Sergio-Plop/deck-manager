insert into card(name,card_type,element_type,hp,keywords)
values('Charmander', 'Pokemon', 'Fire', 60, '{"Coin","Ramp"}');
insert into card(name,card_type,element_type,hp,ability)
values('Charmeleon', 'Pokemon', 'Fire', 80, 'When this is used to evolve a pokemon, add a fire energy to your active pokemon');
insert into card(name,card_type,element_type,hp,ability,keywords)
values('Charizard', 'Pokemon', 'Fire', 150, 'When fire energy is added to this pokemon, deal 20 damage', '{"Coin","Ramp"}');
insert into attack(name,effect,card_id,damage,cost)
values('Ember', 'Discard a fire energy from this pokemon', 1, 40, '{"Fire","Neutral"}');
insert into attack(name,card_id,damage,cost)
values('Slash', 2, 50, '{"Fire","Neutral"}');
insert into attack(name,effect,card_id,damage,cost)
values('Fire blast', 'Deal 50 damage to this pokemon', 3, 120, '{"Fire", "Fire", "Fire","Neutral"}');