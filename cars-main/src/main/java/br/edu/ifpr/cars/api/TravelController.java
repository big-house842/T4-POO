package br.edu.ifpr.cars.api;

import br.edu.ifpr.cars.domain.TravelRequest;
import br.edu.ifpr.cars.domain.TravelRequestStatus;
import br.edu.ifpr.cars.service.TravelService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/travels", produces = MediaType.APPLICATION_JSON_VALUE)
public class TravelController {
    
    @Autowired
    private TravelService travelService;
    
    @GetMapping
    public List<TravelRequest> listTravels() {
        return travelService.listTravelRequests();
    }
    
    @GetMapping("/{id}")
    public TravelRequest findTravel(@PathVariable Long id) {
        return travelService.findTravelRequest(id);
    }
    
    @GetMapping("/status/{status}")
    public List<TravelRequest> listTravelsByStatus(@PathVariable TravelRequestStatus status) {
        return travelService.listTravelRequestsByStatus(status);
    }
    
    @GetMapping("/passenger/{passengerId}")
    public List<TravelRequest> listTravelsByPassenger(@PathVariable Long passengerId) {
        return travelService.listTravelRequestsByPassenger(passengerId);
    }
    
    @GetMapping("/driver/{driverId}")
    public List<TravelRequest> listTravelsByDriver(@PathVariable Long driverId) {
        return travelService.listTravelRequestsByDriver(driverId);
    }
    
    @PostMapping("/passenger/{passengerId}")
    public TravelRequest createTravel(
            @PathVariable Long passengerId,
            @RequestBody @Valid TravelRequest travelRequest) {
        return travelService.createTravelRequest(passengerId, travelRequest);
    }
    
    @PatchMapping("/{travelId}/accept/{driverId}")
    public TravelRequest acceptTravel(
            @PathVariable Long travelId,
            @PathVariable Long driverId) {
        return travelService.acceptTravelRequest(travelId, driverId);
    }
    
    @PatchMapping("/{travelId}/refuse")
    public TravelRequest refuseTravel(@PathVariable Long travelId) {
        return travelService.refuseTravelRequest(travelId);
    }
    
    @PatchMapping("/{travelId}/finish/{driverId}")
    public TravelRequest finishTravel(
            @PathVariable Long travelId,
            @PathVariable Long driverId) {
        return travelService.finishTravelRequest(travelId, driverId);
    }
}