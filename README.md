# Projeto de Computação Distribuída - Gestão de Restaurantes e Reservas

*Click here for the [English version](#distributed-computing-project---restaurant-and-reservation-management)*

Este repositório contém um sistema de gestão de restaurantes e reservas baseado em uma arquitetura de microsserviços. O projeto foi desenvolvido como parte da unidade curricular de **Computação Distribuída**.

**Nota:** Cada microsserviço possui o seu próprio repositório no GitHub, mas este repositório foi criado para facilitar a visualização do projeto.

O sistema permite a gestão de informações de restaurantes, mesas e disponibilidades, além do ciclo de vida completo de reservas de clientes, integrando diversos serviços através de protocolos síncronos e assíncronos.

## Tecnologias Utilizadas

- **Linguagem:** Java 24
- **Framework Principal:** Spring Boot 3.4.4
- **Comunicação entre Serviços:**
    - **gRPC:** Comunicação de alta performance para chamadas internas.
    - **Apache Kafka:** Mensageria assíncrona orientada a eventos.
    - **OpenFeign:** Cliente REST declarativo para chamadas entre serviços.
- **Persistência de Dados:** PostgreSQL
- **Migrações de Banco de Dados:** Flyway
- **Infraestrutura:** Docker e Docker Compose para orquestração e containerização.
- **Documentação de API:** SpringDoc OpenAPI (Swagger UI).

## Arquitetura de Microsserviços

O sistema é composto pelos seguintes serviços:

1.  **`restaurant-service`**: Responsável pela gestão de informações de restaurantes, configuração de mesas e controle de disponibilidade. (Porta: 8082)
2.  **`reservation-service`**: Responsável pelo ciclo de vida das reservas, desde a criação até o cancelamento.
3.  **`notification-service`**: Processa e envia notificações (ex: confirmação de reserva) com base em eventos do sistema via Kafka.
4.  **`analytics-service`**: Consome eventos do Kafka para gerar insights e estatísticas sobre o uso do sistema.
5.  **`kafka`**: Infraestrutura central de mensagens com interface visual (Kafka UI na porta 8090).

## Como Executar o Projeto

### Pré-requisitos
- **Java 24** instalado.
- **Docker** e **Docker Compose** instalados.
- **Maven**.

### Passo a Passo

1.  **Configurar a rede do Docker:**
    Certifique-se de que a rede externa necessária existe:
    ```bash
    docker network create restaurant-network
    ```

2.  **Subir a infraestrutura de eventos (Kafka):**
    ```bash
    cd kafka
    docker compose up -d
    ```

3.  **Compilar e Iniciar os Microsserviços:**
    Para cada serviço (`restaurant-service`, `reservation-service`, etc.), execute os seguintes comandos em cada diretória correspondente:
    ```bash
    ./mvnw clean package
    docker compose up -d
    ```

### Portas e Acessos Rápidos
- **Kafka UI:** `http://localhost:8090`
- **Restaurant Service API:** `http://localhost:8082`
- **Documentação Swagger:** Geralmente disponível em `/swagger-ui.html` em cada serviço.

## Estrutura do Repositório

- `/analytics-service`: Microsserviço de análise de dados.
- `/kafka`: Configurações de infraestrutura do broker de mensagens.
- `/notification-service`: Microsserviço para envio de notificações.
- `/reservation-service`: Microsserviço central de gestão de reservas.
- `/restaurant-service`: Microsserviço de gestão de restaurantes e mesas.
- `Projeto restaurantes.postman_collection.json`: Coleção do Postman para testes das APIs.

## Notas de Desenvolvimento
- As migrações da base de dados são geridas pelo Flyway e estão localizadas em `src/main/resources/db/migration` ou na pasta `migrations/` de cada serviço.
- O uso de **Lombok** é extensivo para reduzir boilerplate.
- Classes geradas via Protobuf/gRPC são criadas automaticamente durante a fase de `package` do Maven.

---

# Distributed Computing Project - Restaurant and Reservation Management

*Clique aqui para a [versão em Português](#projeto-de-computação-distribuída---gestão-de-restaurantes-e-reservas)*

This repository contains a restaurant and reservation management system based on a microservices architecture. The project was developed as part of the **Distributed Computing** (Computação Distribuída) course.

**Note:** Each microservice has its own repository on GitHub, but this repository was created to make it easier to view the project as a whole.

The system manages restaurant information, tables, and availability, as well as the complete lifecycle of customer reservations, integrating various services through synchronous and asynchronous protocols.

## Technologies Used

- **Language:** Java 24
- **Core Framework:** Spring Boot 3.4.4
- **Inter-service Communication:**
    - **gRPC:** High-performance communication for internal calls.
    - **Apache Kafka:** Asynchronous event-driven messaging.
    - **OpenFeign:** Declarative REST client for service-to-service calls.
- **Data Persistence:** PostgreSQL
- **Database Migrations:** Flyway
- **Infrastructure:** Docker and Docker Compose for orchestration and containerization.
- **API Documentation:** SpringDoc OpenAPI (Swagger UI).

## Microservices Architecture

The system consists of the following services:

1.  **`restaurant-service`**: Manages restaurant information, table configuration, and availability control. (Port: 8082)
2.  **`reservation-service`**: Responsible for the reservation lifecycle, from creation to cancellation.
3.  **`notification-service`**: Processes and sends notifications (e.g., reservation confirmation) based on system events via Kafka.
4.  **`analytics-service`**: Consumes Kafka events to generate insights and statistics about system usage.
5.  **`kafka`**: Central messaging infrastructure with a visual interface (Kafka UI on port 8090).

## How to Run the Project

### Prerequisites
- **Java 24** installed.
- **Docker** and **Docker Compose** installed.
- **Maven** (or use the provided `mvnw` in the service directories).

### Step-by-Step

1.  **Set up the Docker network:**
    Ensure the required external network exists:
    ```bash
    docker network create restaurant-network
    ```

2.  **Start the Messaging Infrastructure (Kafka):**
    ```bash
    cd kafka
    docker compose up -d
    ```

3.  **Build and Start the Microservices:**
    For each service (`restaurant-service`, `reservation-service`, etc.), run the following commands in the corresponding directory:
    ```bash
    ./mvnw clean package
    docker compose up -d
    ```

### Ports and Quick Access
- **Kafka UI:** `http://localhost:8090`
- **Restaurant Service API:** `http://localhost:8082`
- **Swagger Documentation:** Usually available at `/swagger-ui.html` on each service.

## Repository Structure

- `/analytics-service`: Data analysis microservice.
- `/kafka`: Messaging broker infrastructure configurations.
- `/notification-service`: Microservice for sending notifications.
- `/reservation-service`: Central reservation management microservice.
- `/restaurant-service`: Restaurant and table management microservice.
- `Projeto restaurantes.postman_collection.json`: Postman collection for API testing.

## Development Notes
- Database migrations are managed by Flyway and located in `src/main/resources/db/migration` or the `migrations/` folder of each service.
- **Lombok** is used extensively to reduce boilerplate.
- Classes generated via Protobuf/gRPC are automatically created during the Maven `package` phase.

---
*This project was developed for academic purposes to demonstrate skills in distributed systems, event-driven architecture, and microservices development with Java/Spring.*
