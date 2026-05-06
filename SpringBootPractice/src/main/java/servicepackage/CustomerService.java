package servicepackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import Entity.Customer;

@Service
public class CustomerService {
    public List<Customer> customer=new ArrayList<>(Arrays.asList(
        new Customer(1,"Amit",25,750,600000,"Bangalore",200000),
        new Customer(2,"Ravi",19,800,700000,"Bangalore",250000),
        new Customer(3,"Sneha",30,720,400000,"Chennai",180000),
        new Customer(4,"kisol",25,900,600000,"chennai",1200000)
     ) );
     public List<Customer> getEligibleCustomers(String city){
       return customer.stream().filter(p->p.getAge()>=21)
        .filter(p->p.getCreditscore()>700).filter(p->p.getAnnualIncome()>500000).filter(p->p.getCity().equalsIgnoreCase(city)).map(p->{
            p.setEligibleloanamount(p.getEligibleloanamount()*1.15);
            return p;
        }).toList();
     }
}
