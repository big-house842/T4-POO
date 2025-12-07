package br.edu.ifpr.cars.service;

import br.edu.ifpr.cars.domain.Passenger;
import br.edu.ifpr.cars.repository.PassengerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PassengerService {
    
    @Autowired
    private PassengerRepository passengerRepository;
    
    public Passenger findPassenger(Long id) {
        return passengerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Passageiro não encontrado"));
    }
    
    public Passenger createPassenger(Passenger passenger) {
        return passengerRepository.save(passenger);
    }
    
    public List<Passenger> listPassengers() {
        return passengerRepository.findAll();
    }
}