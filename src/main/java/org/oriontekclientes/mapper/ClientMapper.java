package org.oriontekclientes.mapper;

import org.oriontekclientes.dto.ClientRequestDTO;
import org.oriontekclientes.dto.ClientResponseDTO;
import org.oriontekclientes.model.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {
    public static ClientResponseDTO toDto(Client client) {
        ClientResponseDTO dto = new ClientResponseDTO();
        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setEmail(client.getEmail());
        dto.setPhone(client.getPhone());
        dto.setAddresses(AddressMapper.toDtos(client.getAddresses()));
        return dto;
    }

    public static Client toModel(ClientRequestDTO request) {
        Client client = new Client();
        client.setName(request.getName());
        client.setEmail(request.getEmail());
        client.setPhone(request.getPhone());
        client.setAddresses(AddressMapper.toModels(client, request.getAddresses()));
        return client;
    }
}
