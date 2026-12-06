package kz.iitu.registration;

// JSON body for POST and PUT: {"title": "...", "location": "..."}
// The ID is never read from the client, it is assigned by the server.
public record EventRequest(String title, String location) {
}
