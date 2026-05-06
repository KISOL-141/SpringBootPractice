package servicepackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import Entity.Ride;
import dto.RideResponse;

@Service
public class RideService {
   private List<Ride> ride=new ArrayList<>(Arrays.asList(
    new Ride(1,200,true,60),
    new Ride(2,150,false,40),
    new Ride(3,300,true,80)
   )); 
   public RideResponse getSurgeRides(){
    List<Ride> surgeRides=ride.stream().filter(p->p.isPeakTime()&&p.getDemand()>50).map(p->{
        p.setFare(p.getFare()*0.25);
        return p;
    }).collect(Collectors.toList());
    double totalFare=surgeRides.stream().mapToDouble(Ride::getFare).sum();
   
    return new RideResponse(surgeRides.size(),totalFare,surgeRides);
   }
}
