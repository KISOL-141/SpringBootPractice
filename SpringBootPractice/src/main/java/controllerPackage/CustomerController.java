package controllerPackage;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Entity.Customer;
import ExceptionPackage.NoEligibleCustomerException;
import servicepackage.CustomerService;

@RestController
@RequestMapping("/check")
public class CustomerController {
   @Autowired
   private CustomerService customerService;
   @RequestMapping("/api/loans/eligible/{city}")
   public List<Customer> method(@PathVariable String city){
    List<Customer> cus=customerService.getEligibleCustomers(city);
    if(cus.isEmpty()){
        throw new NoEligibleCustomerException("no customer found");
    }
    return cus;
   } 
}
