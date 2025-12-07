package br.edu.ifpr.cars.api;

import br.edu.ifpr.cars.domain.Passenger;
import br.edu.ifpr.cars.service.PassengerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/passengers", produces = MediaType.APPLICATION_JSON_VALUE)
public class PassengerController {
    
    @Autowired
    private PassengerService passengerService;
    
    @GetMapping
    public List<Passenger> listPassengers() {
        return passengerService.listPassengers();
    }
    
    @GetMapping("/{id}")
    public Passenger findPassenger(@PathVariable Long id) {
        return passengerService.findPassenger(id);
    }
    
    @PostMapping
    public Passenger createPassenger(@RequestBody @Valid Passenger passenger) {
        return passengerService.createPassenger(passenger);
    }
}