package kz.iitu.registration;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class RegistrationController {

    private final EventService eventService;

    // Constructor injection
    public RegistrationController(EventService eventService) {
        this.eventService = eventService;
    }

    // GET /api/events, GET /api/events?title=quiz, optional: &location=room
    @GetMapping
    public List<EventInfo> getEvents(@RequestParam(required = false) String title,
                                     @RequestParam(required = false) String location) {
        return eventService.findAll(title, location);
    }

    // GET /api/events/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EventInfo> getEventById(@PathVariable Long id) {
        return eventService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/events
    @PostMapping
    public ResponseEntity<EventInfo> createEvent(@RequestBody EventRequest request) {
        if (isInvalid(request)) {
            return ResponseEntity.badRequest().build();
        }
        EventInfo created = eventService.create(request.title(), request.location());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT /api/events/{id}
    @PutMapping("/{id}")
    public ResponseEntity<EventInfo> updateEvent(@PathVariable Long id,
                                                 @RequestBody EventRequest request) {
        if (isInvalid(request)) {
            return ResponseEntity.badRequest().build();
        }
        return eventService.update(id, request.title(), request.location())
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/events/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        if (eventService.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // Simple input check: title and location must not be missing or blank
    private boolean isInvalid(EventRequest request) {
        return request == null
                || request.title() == null || request.title().isBlank()
                || request.location() == null || request.location().isBlank();
    }
}
