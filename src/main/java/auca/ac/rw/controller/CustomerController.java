package auca.ac.rw.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import auca.ac.rw.domain.Customer;
import auca.ac.rw.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/save")
    public ResponseEntity<String> saveCustomer(
            @RequestBody Customer customer) {

        String response = customerService.saveCustomer(customer);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();

        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(
            @PathVariable UUID id) {

        Optional<Customer> customer = customerService.getCustomerById(id);

        if (customer.isPresent()) {
            return new ResponseEntity<>(customer.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(
                    "The customer with that id does not exist",
                    HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateCustomer(
            @PathVariable UUID id,
            @RequestBody Customer customer) {

        String response = customerService.updateCustomer(id, customer);

        if (response.equals("The customer with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCustomer(
            @PathVariable UUID id) {

        String response = customerService.deleteCustomer(id);

        if (response.equals("The customer with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("/by-last-name")
    public ResponseEntity<List<Customer>> getCustomersByLastName(
            @RequestParam String lastName) {

        List<Customer> customers =
                customerService.getCustomersByLastName(lastName);

        return new ResponseEntity<>(customers, HttpStatus.OK);
    }
    @GetMapping("/of-support-agent/{supportAgentId}")
    public ResponseEntity<?> getCustomersBySupportAgent(
            @PathVariable UUID supportAgentId) {

        String response =
                customerService.checkSupportAgentExists(supportAgentId);

        if (response.equals(
                "The support agent with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            List<Customer> customers =
                    customerService.getCustomersBySupportAgent(
                            supportAgentId);

            return new ResponseEntity<>(customers, HttpStatus.OK);
        }
    }
}