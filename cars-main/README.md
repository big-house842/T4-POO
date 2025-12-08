**THUNDER CLIENT**

*PASSO 1: Criar novo motorista*

- POST http://localhost:8080/drivers
- Body(json):
{
  "name": "José Pereira",
  "birthDate": "1988-03-22",
  "numero": 789
}

*PASSO 2: Criar novo passageiro*

- POST http://localhost:8080/passengers
- Body(json):
{
  "name": "Pedro Almeida",
  "birthDate": "1992-07-15"
}

*PASSO 3: Criar viagem*

- POST http://localhost:8080/travels/passenger/1 --> http://localhost:8080/travels/passenger/{id do passageiro}
- Body(json):
{
  "origin": "Shopping Iguatemi",
  "destination": "Aeroporto Internacional"
}

*PASSO 4: Aceitar viagem*

- PATCH http://localhost:8080/travels/1/accept/1 --> http://localhost:8080/travels/{id do motorista}/accept/{id da viagem aceita}

*PASSO 6: Finalizar viagem*

- PATCH http://localhost:8080/travels/3/finish/1 --> http://localhost:8080/travels/{id do motorista}/accept/{id da viagem terminada}


**VALIDAÇÕES**

- 404 NOT_FOUND - Quando tentou buscar viagem inexistente
- Validação @Impar - Rejeitou número 122 (par) com mensagem "número não é impar"
- Validação @Size - Rejeitou nome "A" (muito curto) com mensagem "Tamanho deve ser entre 3 e 50 caracteres"


**H2 CONSOLE**

*Acessar o H2 Console:*

    - http://localhost:8080/h2-console

    Configurações:

        JDBC URL: jdbc:h2:mem:testdb

        User Name: sa

        Password: (deixe em branco)

    Clique em "Connect"

*Queries úteis no H2:*

-- Ver todas as tabelas
SHOW TABLES;

-- Ver todos os motoristas
SELECT * FROM driver;

-- Ver todos os passageiros
SELECT * FROM passenger;

