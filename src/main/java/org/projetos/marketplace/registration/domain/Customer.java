package org.projetos.marketplace.registration.domain;

import lombok.Data;
import org.springframework.util.Assert;
@Data
public class Customer {
    private CustomerId id;
    private String name;
    private String email;

    public Customer(CustomerId id, String name, String email) {
        Assert.notNull(name, "Name cannot be null");
        Assert.notNull(email, "Email cannot be null");

        this.id = id;
        this.name = name;
        this.email = email;
    }
    public Customer(String name, String email) {
        this(new CustomerId(), name, email);
    }




}
