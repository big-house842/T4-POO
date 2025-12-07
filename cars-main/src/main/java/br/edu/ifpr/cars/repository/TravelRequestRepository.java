package br.edu.ifpr.cars.repository;

import br.edu.ifpr.cars.domain.TravelRequest;
import br.edu.ifpr.cars.domain.TravelRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TravelRequestRepository extends JpaRepository<TravelRequest, Long> {
    List<TravelRequest> findByStatus(TravelRequestStatus status);
    List<TravelRequest> findByPassengerId(Long passengerId);
    List<TravelRequest> findByDriverId(Long driverId);
    boolean existsByDriverId(Long driverId);
}