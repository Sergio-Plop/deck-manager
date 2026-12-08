insert into card(id,name,card_type,element_type,hp,keywords)
values(1,'Charmander', 'Pokemon', 'Fire', 60, '{"Coin","Ramp"}') on conflict (id) do nothing;
insert into card(id,name,card_type,element_type,hp,ability)
values(2,'Charmeleon', 'Pokemon', 'Fire', 80, 'When this is used to evolve a pokemon, add a fire energy to your active pokemon') on conflict (id) do nothing;
insert into card(id,name,card_type,element_type,hp,ability,keywords)
values(3,'Charizard', 'Pokemon', 'Fire', 150, 'When fire energy is added to this pokemon, deal 20 damage', '{"Coin","Ramp"}') on conflict (id) do nothing;