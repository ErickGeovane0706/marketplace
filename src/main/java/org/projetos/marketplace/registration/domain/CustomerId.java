package org.projetos.marketplace.registration.domain;

import org.springframework.util.Assert;

import java.util.UUID;

import static java.util.UUID.randomUUID;

public record CustomerId(UUID id) {
    public CustomerId {
        Assert.notNull(id, "CustomerId cannot be null");
    }

    public CustomerId() {
        this(UUID.randomUUID());
    }
}