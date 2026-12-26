package com.web.spring_project.services;

import com.web.spring_project.entity.CustomerEntity;
import com.web.spring_project.repository.CustomerRepository;
import com.web.spring_project.request.CustomerAddDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepository customerRepository;
    public void save(CustomerAddDTO request){
        CustomerEntity customerEntity = new CustomerEntity();
        customerEntity.setEmail(request.getEmail());
        customerEntity.setName(request.getName());
        customerRepository.save(customerEntity);
    }
    public List<CustomerEntity> findAll(){
        return customerRepository.findAll();
    }

    public CustomerEntity findById(Long id){
        return customerRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id){
        customerRepository.deleteById(id);
    }
    public void update(Long id,CustomerAddDTO request){
        Optional<CustomerEntity> customerEntity =customerRepository.findById(id);
        if (customerEntity.isPresent()){
            CustomerEntity customer=customerEntity.get();
            customer.setEmail(request.getEmail());
            customer.setName(request.getName());
            customerRepository.save(customer);
        }
        throw new RuntimeException("Customer not found");
    }
}
