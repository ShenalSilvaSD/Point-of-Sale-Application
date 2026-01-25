package com.springbootacademy.pointofsale.service.impl;

import com.springbootacademy.pointofsale.dto.CustomerDTO;
import com.springbootacademy.pointofsale.dto.request.CustomerUpdateDTO;
import com.springbootacademy.pointofsale.entity.Customer;
import com.springbootacademy.pointofsale.exception.NotFoundException;
import com.springbootacademy.pointofsale.repo.CustomerRepo;
import com.springbootacademy.pointofsale.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceIMPL implements CustomerService {

@Autowired
private CustomerRepo customerRepo;

    @Override
    public String saveCustomer(CustomerDTO customerDTO) {

    Customer customer =  new Customer(
            customerDTO.getCustomerId(),
            customerDTO.getCustomerName(),
            customerDTO.getCustomerAddress(),
            customerDTO.getCustomerSalary(),
            customerDTO.getCustomerNIC(),
            customerDTO.isActiveStatus(),
            customerDTO.getContactNumbers()
    );

        customerRepo.save(customer);

        return customerDTO.getCustomerName();
    }


    @Override
    public String updateCustomer(CustomerUpdateDTO customerupdateDTO) {
        if (customerRepo.existsById(customerupdateDTO.getCustomerId())) {

            Customer customer = customerRepo.getReferenceById(customerupdateDTO.getCustomerId());

            customer.setCustomerName(customerupdateDTO.getCustomerName());
            customer.setCustomerAddress(customerupdateDTO.getCustomerAddress());
            customer.setCustomerSalary(customerupdateDTO.getCustomerSalary());

            customerRepo.save(customer);

            return customerupdateDTO.getCustomerName() + " updated successfully";


        } else {
            throw new RuntimeException("no data here");
        }


    }

    @Override
    public CustomerDTO getCustomerById(int customerId) {

        if (customerRepo.existsById(customerId)) {

            Customer customer = customerRepo.getReferenceById(customerId);


            CustomerDTO customerDTO = new CustomerDTO(
            customer.getCustomerId(),
                    customer.getCustomerName(),
                    customer.getCustomerAddress(),
                    customer.getCustomerSalary(),
                    customer.getCustomerNIC(),
                    customer.isActiveStatus(),
                    customer.getContactNumbers()
            );

            return customerDTO;

        } else {
            throw new RuntimeException("no data with that id");
        }

    }








    @Override
    public List<CustomerDTO> getAllCustomers() {


        List<Customer> getAllCustomers = customerRepo.findAll();


        if (!getAllCustomers.isEmpty()) {
            List<CustomerDTO> customerDTOLists = new ArrayList<>();

            for (Customer customer : getAllCustomers) {
                CustomerDTO customerDTO = new CustomerDTO(
                        customer.getCustomerId(),
                        customer.getCustomerName(),
                        customer.getCustomerAddress(),
                        customer.getCustomerSalary(),
                        customer.getCustomerNIC(),
                        customer.isActiveStatus(),
                        customer.getContactNumbers()
                );
                customerDTOLists.add(customerDTO);
            }

            return customerDTOLists;
        } else{
            throw new NotFoundException("no data here");
        }
    }









    @Override
    public String deleteCustomer(int customerId) {

        if(customerRepo.existsById(customerId)){
            customerRepo.deleteById(customerId);
        }
        else{
            throw new RuntimeException("no data here");
        }
        return "deleted succefully" + customerId;
    }

    @Override
    public List<CustomerDTO> getAllCustomersByActiveState(boolean activeState) {
        List<Customer> getAllCustomers =  customerRepo.findAllByActiveStatusEquals(activeState);
        List<CustomerDTO> customerDTOLists =  new ArrayList<>();

        for(Customer customer : getAllCustomers){
            CustomerDTO customerDTO = new CustomerDTO(
                    customer.getCustomerId(),
                    customer.getCustomerName(),
                    customer.getCustomerAddress(),
                    customer.getCustomerSalary(),
                    customer.getCustomerNIC(),
                    customer.isActiveStatus(),
                    customer.getContactNumbers()
            );
            customerDTOLists.add(customerDTO);
        }

        return customerDTOLists;
    }
}