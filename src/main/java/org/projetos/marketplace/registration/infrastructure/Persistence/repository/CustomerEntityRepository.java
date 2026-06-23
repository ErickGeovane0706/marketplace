package org.projetos.marketplace.registration.infrastructure.Persistence.repository;

import org.projetos.marketplace.registration.infrastructure.Persistence.entity.Customer;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface CustomerEntityRepository extends CrudRepository<Customer, UUID> {
}
