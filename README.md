# Event Registration API

Lab 7: Spring Boot REST controller with CRUD operations for events.
Data is stored in memory (an `ArrayList` in `EventService`) and is lost when the application restarts.

## Requirements
- JDK 17 or newer
- Gradle is not required to be installed (Gradle Wrapper is included)

## How to run
```bash
./gradlew bootRun        # Linux / macOS
gradlew.bat bootRun      # Windows
```
The application starts on `http://localhost:8080`.

## Project structure
- `EventInfo` - model: `id`, `title`, `location`
- `EventService` - holds the in-memory list, assigns IDs, search/create/update/delete
- `RegistrationController` - HTTP layer (`/api/events`), the service is injected via constructor

## Endpoints

| Request | Description | Success | Errors |
| --- | --- | --- | --- |
| `GET /api/events` | All events. Optional `?title=quiz` (case-insensitive contains), optional `&location=room` | 200 (empty array if no match) | - |
| `GET /api/events/{id}` | One event | 200 | 404 |
| `POST /api/events` | Create event, ID is assigned by the server | 201 | 400 (blank/missing title or location) |
| `PUT /api/events/{id}` | Replace title and location, ID is preserved | 200 | 400, 404 |
| `DELETE /api/events/{id}` | Delete event | 204 (no body) | 404 |

IDs of deleted events are never reused (a separate increasing counter is used).

## Example JSON body (POST / PUT)
```json
{
  "title": "Web Design Workshop",
  "location": "Room 101"
}
```

## Example curl requests
```bash
curl http://localhost:8080/api/events
curl "http://localhost:8080/api/events?title=quiz"
curl http://localhost:8080/api/events/1
curl -i -X POST http://localhost:8080/api/events -H "Content-Type: application/json" -d '{"title":"Hackathon","location":"Lab 3"}'
curl -i -X PUT http://localhost:8080/api/events/4 -H "Content-Type: application/json" -d '{"title":"Hackathon 2","location":"Lab 4"}'
curl -i -X DELETE http://localhost:8080/api/events/4
```
Ready-made requests for IntelliJ HTTP Client are in `requests.http`.
