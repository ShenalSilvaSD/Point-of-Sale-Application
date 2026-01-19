package com.springbootacademy.pointofsale.controller;

import com.springbootacademy.pointofsale.dto.CustomerDTO;
import com.springbootacademy.pointofsale.dto.request.CustomerUpdateDTO;
import com.springbootacademy.pointofsale.service.CustomerService;
import com.springbootacademy.pointofsale.service.impl.CustomerServiceIMPL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("api/v1/customer")
public class CustomerController {

    /*
    @PostMapping("/save-1") // Added parentheses here
    public String saveCustomermethod1() {
        String responceMessage = "Customer saved option 1 Successfully";
        return responceMessage;
    }  */

    /*
    @PostMapping("/save-2") // Added parentheses here
    public String saveCustomermethod2(@RequestBody CustomerDTO customerDTO) {
        String responceMessage = customerDTO.getCustomerName();
        System.out.println("come" + responceMessage);
        return responceMessage;
    }     */

    @Autowired
    private CustomerService customerservice;

    @PostMapping("/save")
    public String saveCustomer(@RequestBody CustomerDTO customerDTO) {
        // CustomerServiceIMPL customerServiceIMPL = new CustomerServiceIMPL();
        // customerServiceIMPL.saveCustomer(customerDTO);
        customerservice.saveCustomer(customerDTO);
        return "saved";
    }


    @PutMapping("/update")
    public String updateCustomer(@RequestBody CustomerUpdateDTO customerupdateDTO) {

        String message = customerservice.updateCustomer(customerupdateDTO);
        return "Updated " + message;
    }


    //This is Request Param method  below i impliment path variable method in deletemapping
    @GetMapping(
            path = "/get-by-id",
            params = "id"
    )
/*in this  (@RequestParam( value = "id") int customerId)   doing   Request param eka haraha
"id" yatathe paminena values   "customerId"  nam varible ekata assign karanna kiyaya......
    */
    public CustomerDTO getCustomerById(@RequestParam(value = "id") int customerId) {

        CustomerDTO customerDTO = customerservice.getCustomerById(customerId);
        return customerDTO;
    }


    @GetMapping(  path = "/get-all-customers")

    public List<CustomerDTO> getAllCustomers() {

        List<CustomerDTO> allCustomers = customerservice.getAllCustomers();
        return allCustomers;
    }



//this is usage of path variable method    always put path variable in {} brackets
    @DeleteMapping(
            path = "/delete-customer/{id}"
    )

    public String deleteCustomer(@PathVariable(value = "id") int customerId){
        String deleted = customerservice.deleteCustomer(customerId);
        return deleted;
    }



    @GetMapping(path = "/get-all-customers-by-activestate/{status}") // Added / and }

    public List<CustomerDTO> getAllCustomersByActiveState(@PathVariable(value = "status") boolean activestate) {

        List<CustomerDTO> allCustomersActiveState = customerservice.getAllCustomersByActiveState(activestate);

        return allCustomersActiveState;
    }



}