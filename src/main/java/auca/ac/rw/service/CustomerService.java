package auca.ac.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.domain.Customer;
import auca.ac.rw.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public String saveCustomer(Customer customer) {
        customerRepository.save(customer);
        return "Customer saved successfully";
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(UUID id) {
        return customerRepository.findById(id);
    }

    public String updateCustomer(UUID id, Customer customer) {
        Optional<Customer> existingCustomer =
                customerRepository.findById(id);

        if (existingCustomer.isEmpty()) {
            return "The customer with that id does not exist";
        }

        Customer updatedCustomer = existingCustomer.get();

        updatedCustomer.setFirstName(customer.getFirstName());
        updatedCustomer.setLastName(customer.getLastName());
        updatedCustomer.setCustomerCode(customer.getCustomerCode());
        updatedCustomer.setEmail(customer.getEmail());
        updatedCustomer.setPhone(customer.getPhone());

        customerRepository.save(updatedCustomer);
        return "Customer updated successfully";
    }

    public String deleteCustomer(UUID id) {
        Optional<Customer> existingCustomer =
                customerRepository.findById(id);

        if (existingCustomer.isEmpty()) {
            return "The customer with that id does not exist";
        }

        customerRepository.delete(existingCustomer.get());
        return "Customer deleted successfully";
    }
    
    public List<Customer> getCustomersByLastName(String lastName) {
        return customerRepository
                .findByLastNameIgnoreCaseOrderByFirstNameAsc(lastName);
    }
}