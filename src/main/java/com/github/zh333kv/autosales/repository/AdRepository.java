package com.github.zh333kv.autosales.repository;
import com.github.zh333kv.autosales.entity.Ad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AdRepository extends JpaRepository<Ad, Long> {
    @Query("""
            SELECT a FROM Ad a
            WHERE LOWER(a.city) LIKE :city
              AND (
                    LOWER(a.title) LIKE :query
                    OR LOWER(a.description) LIKE :query
              )
            ORDER BY a.createdAt DESC
            """)
    List<Ad> search(@Param("query") String query, @Param("city") String city);

    List<Ad> findByAuthorId(Long authorId);
}
