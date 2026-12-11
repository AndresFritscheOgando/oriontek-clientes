package org.oriontekclientes.mapper;

import org.oriontekclientes.dto.ClientRequestDTO;
import org.oriontekclientes.dto.ClientResponseDTO;
import org.oriontekclientes.model.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {
    public static ClientResponseDTO toDto(Client client) {
        return new ClientResponseDTO(
                client.getId(),
                client.getName(),
                client.getEmail(),
                client.getPhone(),
                AddressMapper.toDtos(client.getAddresses())
        );
    }

    public static Client toModel(ClientRequestDTO request) {
        Client client = new Client();
        client.setName(request.name());
        client.setEmail(request.email());
        client.setPhone(request.phone());
        client.setAddresses(AddressMapper.toModels(client, request.addresses()));
        return client;
    }
}
