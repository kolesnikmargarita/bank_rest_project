# Bank card management system

## Project overview:

This project allows users to create, delete, manage cards and perform transactions between them. The system has two roles: administrator and user.

Administrators can create, view and delete cards, change cards status, change users role. Users can view their cards and balance by card number, create card block request on their cards and do transient betwine their cards.

## Running the Application

You can deploy and run the application using IntelliJ IDEA Ultimate or Docker, Docker Compose.

To run via IntelliJ IDEA Ultimate, you need to add the following environment variables and assign them appropriate values:
1) DB_NAME - database name
2) DB_USERNAME - username for connecting to the database
3) DB_PASSWORD - password for connecting to the database
4) JWT_SECRET - secret for creating java web token
5) MAIN_ADMIN_PASSWORD - password for the first administrator in the database, which is automatically created when the application is first loaded
   Once the environment variables are set, you can launch the application.

For launching via Docker Compose you need to rename the .evn.example file to .evn or create a .evn file  in the same folder as .evn.example. In the .evn file, you need to initialize the variables from the .evn.example file with the appropriate values. Next, you need to build the image using Maven->Lifecycle->package, upload it, and run the project using the commands below.


## Upload image:

```shell
docker build -t bank-cards:0.0.1 .
```

## Deploy with Docker Compose:

```shell
docker compose up -d
```

## Stop the project:

```shell
docker compose down
```

## Endpoints:

Requests that do not require authorization:

POST-requests:
http://localhost:8080/auth/registration - user registration
http://localhost:8080/auth/login - user login

Requests available to an authorized user:
GET-request:
http://localhost:8080/cards/my_cards - get the current user's cards
http://localhost:8080/cards/balance - get the current user's card balance
POST-request:
http://localhost:8080/cards/block_request - create a request to block the current user's card
PATCH-request:
http://localhost:8080/cards/transfer - transfer betwine current user's cards



Requests available to authorized users with administrator rights
GET-requests:
http://localhost:8080/cards - get all cards
POST-requests:
http://localhost:8080/cards - create new card
PATCH-request:
http://localhost:8080/card/block - change the card status to BLOCKED
http://localhost:8080/card/active - change the card status to ACTIVATED
http://localhost:8080/users - change users role
DELETE-request:
http://localhost:8080/carrds - delete card by card number

More detailed information can be found in the swagger documentation at this link (the page is available while project is run):
http://localhost:8080/swagger-ui/index.html

You can send instructions using the postman