package com.booking.repository;

import com.booking.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
    @Query("""
        SELECT s FROM Show s
        JOIN s.screen sc
        JOIN sc.theatre t
        WHERE s.movie.id = :movieId
        AND t.city = :city
        AND s.showDate = :date
    """)
    List<Show> findShows(Long movieId, String city, LocalDate date);
}
