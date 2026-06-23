package org.projetos.marketplace.registration.infrastructure.Persistence.repository;

import org.projetos.marketplace.registration.domain.Customer;
import org.projetos.marketplace.registration.domain.CustomerId;
import org.projetos.marketplace.registration.domain.CustomerRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
public class JpaCustomRepository implements CustomerRepository {
    private final CustomerEntityRepository customerEntityRepository;

    public JpaCustomRepository(CustomerEntityRepository customerEntityRepository){
        this.customerEntityRepository = customerEntityRepository;
    }


    @Override
    public Customer save(Customer customer) {
        var entity= mapper(customer);
        customerEntityRepository.save(entity);
        return customer;
    }

    @Override
    public List<Customer> findAllCustomerI() {
        var iterable = customerEntityRepository.findAll();
       return StreamSupport.stream(iterable.spliterator(),false)
                .map(JpaCustomRepository::mapper).toList();
    }

    private static org.projetos.marketplace.registration.infrastructure.Persistence.entity.Customer mapper(Customer customer){
        var entity = new org.projetos.marketplace.registration.infrastructure.Persistence.entity.Customer();
        entity.setId(customer.getId().id());
        entity.setFisrtName(customer.getName());
        entity.setEmail(customer.getEmail());
        return  entity;
    }
    private static Customer mapper(org.projetos.marketplace.registration.infrastructure.Persistence.entity.Customer entity){
        String fullName = Optional.ofNullable(entity.getLastName())
                .map(lastName -> entity.getFisrtName()+ " "+ lastName).orElseGet(entity::getFisrtName);
        return new Customer(new CustomerId(entity.getId()),fullName, entity.getEmail());
    }


}
