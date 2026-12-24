import customer.Customer;
import vehicle.Vehicle;
import system.TollSystem;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

    Customer customer = new Customer(
    "C001",
    "Chaukz",
    new BigDecimal("500.00")
    );

    Vehicle vehicle = new Vehicle(
    "CA 123 456",
    customer.customerId(),
    "CAR"
    );

    System.out.println(customer.name());
    System.out.println(vehicle.registrationNum());

    System.out.println("Hello World");
    }
}