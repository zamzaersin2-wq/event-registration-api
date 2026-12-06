package kz.iitu.registration;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final List<EventInfo> events = new ArrayList<>();

    // Separate increasing counter: IDs of deleted events are never reused
    private int nextId = 4;

    public EventService() {
        events.add(new EventInfo(1, "Web Design Workshop", "Room 101"));
        events.add(new EventInfo(2, "JavaScript Quiz", "Room 202"));
        events.add(new EventInfo(3, "IT Career Talk", "Main Hall"));
    }

    /** Returns all events, optionally filtered by title and/or location (case-insensitive "contains"). */
    public List<EventInfo> findAll(String title, String location) {
        List<EventInfo> result = new ArrayList<>();
        for (EventInfo event : events) {
            boolean titleOk = title == null || title.isBlank()
                    || event.getTitle().toLowerCase().contains(title.trim().toLowerCase());
            boolean locationOk = location == null || location.isBlank()
                    || event.getLocation().toLowerCase().contains(location.trim().toLowerCase());
            if (titleOk && locationOk) {
                result.add(event);
            }
        }
        return result;
    }

    public Optional<EventInfo> findById(int id) {
        for (EventInfo event : events) {
            if (event.getId() == id) {
                return Optional.of(event);
            }
        }
        return Optional.empty();
    }

    public EventInfo create(String title, String location) {
        EventInfo event = new EventInfo(nextId++, title.trim(), location.trim());
        events.add(event);
        return event;
    }

    /** Replaces title and location, keeps the ID. Empty Optional if the ID does not exist. */
    public Optional<EventInfo> update(int id, String title, String location) {
        Optional<EventInfo> existing = findById(id);
        existing.ifPresent(event -> {
            event.setTitle(title.trim());
            event.setLocation(location.trim());
        });
        return existing;
    }

    /** Returns true if an event was deleted, false if the ID does not exist. */
    public boolean delete(int id) {
        return events.removeIf(event -> event.getId() == id);
    }
}
