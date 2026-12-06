package kz.iitu.registration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

// A @SpringBootTest context test would need a running PostgreSQL,
// so this is a simple unit test. The API is verified manually (requests.http / Postman).
class EventRegistrationApiApplicationTests {

    @Test
    void newEventHasNoIdUntilSaved() {
        EventInfo event = new EventInfo("Quiz", "Room 1");
        assertNull(event.getId());
        assertEquals("Quiz", event.getTitle());
        assertEquals("Room 1", event.getLocation());
    }
}
