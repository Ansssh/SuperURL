package Super.URL.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import Super.URL.model.Link;

public interface LinkRepository extends JpaRepository<Link, Long>{
    Optional<Link> findByShortUrl(String shortUrl);

    @Modifying
    @Query("UPDATE Link l SET l.hits = l.hits + 1 WHERE l.id = :id")
    void incrementHits(@Param("id") Long id);
}

// JPA provides Basic CRUD Operations Out of the box