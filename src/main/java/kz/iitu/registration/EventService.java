package kz.iitu.registration;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository eventRepository;

    // Constructor injection
    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    /** Returns all events, optionally filtered by title and/or location (case-insensitive "contains"). */
    public List<EventInfo> findAll(String title, String location) {
        String titlePart = title == null ? "" : title.trim();
        String locationPart = location == null ? "" : location.trim();
        return eventRepository.findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCase(titlePart, locationPart);
    }

    public Optional<EventInfo> findById(Long id) {
        return eventRepository.findById(id);
    }

    public EventInfo create(String title, String location) {
        // New object has id = null, so the database generates the ID
        return eventRepository.save(new EventInfo(title.trim(), location.trim()));
    }

    /** Replaces title and location, keeps the ID. Empty Optional if the ID does not exist. */
    public Optional<EventInfo> update(Long id, String title, String location) {
        return eventRepository.findById(id).map(event -> {
            event.setTitle(title.trim());
            event.setLocation(location.trim());
            return eventRepository.save(event);
        });
    }

    /** Returns true if an event was deleted, false if the ID does not exist. */
    public boolean delete(Long id) {
        if (!eventRepository.existsById(id)) {
            return false;
        }
        eventRepository.deleteById(id);
        return true;
    }
}
