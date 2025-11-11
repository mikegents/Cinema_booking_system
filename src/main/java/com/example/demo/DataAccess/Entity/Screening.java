package com.example.demo.DataAccess.Entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.beans.factory.support.MethodOverride;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "screenings",
        indexes = {
                @Index(name = "idx_screening_start_time", columnList = "start_time")
        }
)
@EntityListeners(AuditingEntityListener.class)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Screening {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private int screenNumber;

    @Column(nullable = false)
    private int availableSeats;

    @Column(nullable = false)
    private double price;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "movie_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_screening_movie")
    )
    private Movie movie;
}
