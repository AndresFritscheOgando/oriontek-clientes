package org.oriontekclientes.dto;

import java.util.List;
import java.util.UUID;

public record ClientResponseDTO(
        UUID id,
        String name,
        String email,
        String phone,
        List<AddressResponseDTO> addresses
) {
}
