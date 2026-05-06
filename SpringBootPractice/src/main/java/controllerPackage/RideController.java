package controllerPackage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dto.RideResponse;
import servicepackage.RideService;

@RestController
@RequestMapping("/rides")
public class RideController {
    @Autowired
    private RideService rideService;
    @GetMapping("/surge")
    public ResponseEntity<RideResponse> getRideMethod(){
        return ResponseEntity.ok(rideService.getSurgeRides());
    }
}
