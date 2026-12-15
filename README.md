# eureka-server

Spring Cloud Netflix Eureka discovery server for the Gym CRM system. Gym CRM (`gym-crm`) and the
Trainer Workload service (`trainer-workload-service`) register here and find each other by service name.

Dashboard: http://localhost:8761, health: http://localhost:8761/actuator/health.

## Build and test

```
mvn verify
```

## Run locally

Environment variables:

| Variable | Required | Default | Purpose |
|----------|----------|---------|---------|
| `SERVER_PORT` | no | `8761` | HTTP port |
| `EUREKA_HOSTNAME` | no | `localhost` | Hostname the server advertises |

```
mvn spring-boot:run
```

## Docker

```
docker build -t gym-eureka .
docker run -p 8761:8761 gym-eureka
```

## Full environment

The whole system (PostgreSQL, this server, the Trainer Workload service and Gym CRM) is started from
[gym-crm-system](https://github.com/onureit/gym-crm-system) with `docker compose up -d --build`.
Clone the three repositories side by side:

```
Epam_lab/
├── gym-crm-system/
├── trainer-workload-service/
└── eureka-server/
```
