Para o H2 Console

Para acessar o H2 Console:

    Vá para: http://localhost:8080/h2-console

    Configurações:

        JDBC URL: jdbc:h2:mem:testdb

        User Name: sa

        Password: (deixe em branco)

    Clique em "Connect"

Queries úteis no H2:
sql

-- Ver todas as tabelas
SHOW TABLES;

-- Ver todos os motoristas
SELECT * FROM driver;

-- Ver todos os passageiros
SELECT * FROM passenger;

-- Ver todas as viagens com status
SELECT 
    t.id,
    t.origin,
    t.destination,
    t.status,
    t.creation_date,
    t.acceptance_date,
    p.name as passenger_name,
    d.name as driver_name
FROM travel_request t
LEFT JOIN passenger p ON t.passenger_id = p.id
LEFT JOIN driver d ON t.driver_id = d.id;

-- Ver contagem de viagens por status
SELECT status, COUNT(*) as quantidade 
FROM travel_request 
GROUP BY status;

-- Limpar todas as tabelas (cuidado!)
-- DROP ALL OBJECTS;



FLUXO COMPLETO DE UMA VIAGEM:

PASSO 1: Criar nova viagem
http

POST http://localhost:8080/travels/passenger/2
Content-Type: application/json

{
  "origin": "Restaurante Central",
  "destination": "Hotel Plaza"
}

PASSO 2: Verificar status CREATED
http

GET http://localhost:8080/travels/3

PASSO 3: Aceitar viagem
http

PATCH http://localhost:8080/travels/3/accept/1

PASSO 4: Tentar aceitar novamente (deve falhar)
http

PATCH http://localhost:8080/travels/3/accept/2

PASSO 5: Finalizar viagem
http

PATCH http://localhost:8080/travels/3/finish/1

PASSO 6: Tentar aceitar viagem finalizada (deve falhar)
http

PATCH http://localhost:8080/travels/3/accept/1