# rimfrost-service-team

Quarkus-based service that implements the Team API defined in `rimfrost-service-team-openapi`.
Exposes endpoints for retrieving team membership and an individual's team affiliations.

## Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/team/{teamId}/individer` | Members of a team (TEAM-FR-01) |
| `POST` | `/individ/team` | Teams the individ in the request body belongs to (TEAM-FR-02) |

`POST /individ/team` takes the individ in the body, so the identity never appears in URLs or access logs:

```bash
curl -X POST localhost:8080/individ/team -H 'Content-Type: application/json' \
  -d '{"individ":{"typId":"116759e4-18fd-4209-849c-90abbd257d22","varde":"111111111"}}'
```

## Requirements

See [krav.md](krav.md) for functional requirements.

## Build

```bash
./mvnw test-compile -q    # compile check
./mvnw spotless:apply     # format
./mvnw test               # unit tests
```
