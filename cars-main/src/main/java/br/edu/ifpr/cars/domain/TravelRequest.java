package br.edu.ifpr.cars.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class TravelRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    private Passenger passenger;
    
    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;
    
    @NotBlank(message = "Origem é obrigatória")
    private String origin;
    
    @NotBlank(message = "Destino é obrigatório")
    private String destination;
    
    @Enumerated(EnumType.STRING)
    private TravelRequestStatus status = TravelRequestStatus.CREATED;
    
    private LocalDateTime creationDate;
    private LocalDateTime acceptanceDate;
    
    @PrePersist
    protected void onCreate() {
        creationDate = LocalDateTime.now();
    }
}