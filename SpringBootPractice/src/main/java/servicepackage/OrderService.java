// package servicepackage;

// import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.List;
// import java.util.stream.Collectors;

// import Entity.Order;
// import dto.OrderSummaryResponse;

// public class OrderService {
//     private List<Order> order=new ArrayList<>(Arrays.asList(
//       new Order(1,"Amit",1500,"delivered","Bangalore",3),
//       new Order(2,"Ravi",800,"pending","Bangalore",2),
//       new Order(3,"Sneha",2000,"delivered","Chennai",5),
//       new Order(4,"Priya",3000,"delivered","Bangalore",6)  
//     ));

//     public OrderSummaryResponse getOrderSummary(String city){
//        return order.stream().filter(p->p.getAmount()>1000).filter(p->p.getStatus().equalsIgnoreCase("delivered")).filter(p->p.getCity().equalsIgnoreCase(city)).map(p->p.setAmount(p.getAmount()*0.1);
//     return p).collect(Collectors.toList());
//     if (eligible.isEmpty()) {
//             throw new NoOrdersFoundException("No eligible orders found for city: " + city);
//         }
//     }
// }
