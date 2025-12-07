package br.edu.ifpr.cars.service;

import br.edu.ifpr.cars.domain.Driver;
import br.edu.ifpr.cars.domain.Passenger;
import br.edu.ifpr.cars.domain.TravelRequest;
import br.edu.ifpr.cars.domain.TravelRequestStatus;
import br.edu.ifpr.cars.repository.TravelRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TravelService {
    
    @Autowired
    private TravelRequestRepository travelRequestRepository;
    
    @Autowired
    private PassengerService passengerService;
    
    @Autowired
    private DriverService driverService;
    
    public TravelRequest createTravelRequest(Long passengerId, TravelRequest travelRequest) {
        Passenger passenger = passengerService.findPassenger(passengerId);
        travelRequest.setPassenger(passenger);
        travelRequest.setStatus(TravelRequestStatus.CREATED);
        return travelRequestRepository.save(travelRequest);
    }
    
    public TravelRequest acceptTravelRequest(Long travelRequestId, Long driverId) {
        TravelRequest travelRequest = findTravelRequest(travelRequestId);
        Driver driver = driverService.findDriver(driverId);
        
        // Verificar se a viagem já está ACCEPTED ou FINISHED
        if (travelRequest.getStatus() == TravelRequestStatus.ACCEPTED ||
            travelRequest.getStatus() == TravelRequestStatus.FINISHED) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, 
                "Viagem já está em status " + travelRequest.getStatus() + " e não pode ser aceita"
            );
        }
        
        // Só pode aceitar viagem em status CREATED
        if (travelRequest.getStatus() != TravelRequestStatus.CREATED) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Só é possível aceitar viagens em status CREATED"
            );
        }
        
        travelRequest.setDriver(driver);
        travelRequest.setStatus(TravelRequestStatus.ACCEPTED);
        travelRequest.setAcceptanceDate(LocalDateTime.now());
        
        return travelRequestRepository.save(travelRequest);
    }
    
    public TravelRequest refuseTravelRequest(Long travelRequestId) {
        TravelRequest travelRequest = findTravelRequest(travelRequestId);
        
        // Só pode recusar viagem em status CREATED
        if (travelRequest.getStatus() != TravelRequestStatus.CREATED) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Só é possível recusar viagens em status CREATED"
            );
        }
        
        travelRequest.setStatus(TravelRequestStatus.REFUSED);
        return travelRequestRepository.save(travelRequest);
    }
    
    public TravelRequest finishTravelRequest(Long travelRequestId, Long driverId) {
        TravelRequest travelRequest = findTravelRequest(travelRequestId);
        Driver driver = driverService.findDriver(driverId);
        
        // Verificar se o motorista é o mesmo que aceitou a viagem
        if (travelRequest.getDriver() == null || 
            !travelRequest.getDriver().getId().equals(driver.getId())) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Somente o motorista que aceitou a viagem pode finalizá-la"
            );
        }
        
        // Só pode finalizar viagem em status ACCEPTED
        if (travelRequest.getStatus() != TravelRequestStatus.ACCEPTED) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Só é possível finalizar viagens em status ACCEPTED"
            );
        }
        
        travelRequest.setStatus(TravelRequestStatus.FINISHED);
        return travelRequestRepository.save(travelRequest);
    }
    
    public TravelRequest findTravelRequest(Long id) {
        return travelRequestRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Viagem não encontrada"));
    }
    
    public List<TravelRequest> listTravelRequests() {
        return travelRequestRepository.findAll();
    }
    
    public List<TravelRequest> listTravelRequestsByStatus(TravelRequestStatus status) {
        return travelRequestRepository.findByStatus(status);
    }
    
    public List<TravelRequest> listTravelRequestsByPassenger(Long passengerId) {
        return travelRequestRepository.findByPassengerId(passengerId);
    }
    
    public List<TravelRequest> listTravelRequestsByDriver(Long driverId) {
        return travelRequestRepository.findByDriverId(driverId);
    }
}