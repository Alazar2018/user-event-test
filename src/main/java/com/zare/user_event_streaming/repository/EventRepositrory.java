package com.zare.user_event_streaming.repository;

import com.zare.user_event_streaming.model.Events;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public interface EventRepositrory extends JpaRepository<Events, Long> {

    @Query(value = """
            SELECT t.*
            FROM public.events t
            WHERE
                (t.category IS NULL OR t.category = :category)
                AND
                (t.user_id IS NULL OR t.user_id = :userId)
                AND
                (t.product_id IS NULL OR t.product_id = :productId)
                AND
                (t.event_type IS NULL OR t.event_type = :eventType)
            ORDER BY
                t.timestamp ASC;
            
            """,nativeQuery = true)

    List<Events> findEventWithFilter(
            @Param("category") String category,
            @Param("userId") Long userId,
            @Param("productId") Long productId,
            @Param("eventType") String eventType,
            @Param("sort") String direction

    );

    @Query(value = """
            SELECT

                    'VIEW', COUNT(CASE WHEN "Event type" = 'VIEW' THEN 1 ELSE NULL END),
                    'ADD_TO_CART', COUNT(CASE WHEN "Event type" = 'ADD TO CART' THEN 1 ELSE NULL END),
                    'PURCHASE', COUNT(CASE WHEN "Event type" = 'PURCHASE' THEN 1 ELSE NULL END)
              
            FROM
                public.events t
            WHERE
                (t.category IS NULL OR t.category = :category);
            """,nativeQuery = true)
    List<Object[]>  getSummraizedEvents(@Param("category") String category);
}

