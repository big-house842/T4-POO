package br.edu.ifpr.cars.repository;

import br.edu.ifpr.cars.domain.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger, Long> {
}