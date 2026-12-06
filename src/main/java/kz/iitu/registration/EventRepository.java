package kz.iitu.registration;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Spring Data generates the implementation: save, findAll, findById, delete, etc.
public interface EventRepository extends JpaRepository<EventInfo, Long> {

    // Case-insensitive "contains" search by title and location (an empty string matches everything)
    List<EventInfo> findByTitleContainingIgnoreCaseAndLocationContainingIgnoreCase(String title, String location);
}
