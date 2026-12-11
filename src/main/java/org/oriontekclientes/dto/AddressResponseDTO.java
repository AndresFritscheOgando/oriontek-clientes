package org.oriontekclientes.dto;

import java.util.UUID;

public record AddressResponseDTO(
        UUID id,
        String street,
        String city,
        String state,
        String zipCode,
        String country
) {
}
