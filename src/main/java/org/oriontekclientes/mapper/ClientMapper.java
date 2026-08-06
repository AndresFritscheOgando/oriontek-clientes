package org.oriontekclientes.mapper;

import org.oriontekclientes.dto.ClientRequestDTO;
import org.oriontekclientes.dto.ClientResponseDTO;
import org.oriontekclientes.model.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {
    public static ClientResponseDTO toDto(Client request) {
        ClientResponseDTO client = new ClientResponseDTO();
        client.setName(request.getName());
        client.setEmail(request.getEmail());
        client.setPhone(request.getPhone());
        return client;
    }

    public static Client toModel(ClientRequestDTO request) {
        Client client = new Client();
        client.setName(request.getName());
        client.setEmail(request.getEmail());
        client.setPhone(request.getPhone());
        return client;
    }
}
