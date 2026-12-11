package org.oriontekclientes.service;

import org.oriontekclientes.dto.ClientRequestDTO;
import org.oriontekclientes.dto.ClientResponseDTO;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface IClientService {

    List<ClientResponseDTO> findAll(Pageable pageable);
    ClientResponseDTO findById(UUID id);
    ClientResponseDTO createClient(ClientRequestDTO clientRequestDTO);
    ClientResponseDTO updateClient(UUID id, ClientRequestDTO clientRequestDTO);
    void deleteClient(UUID id);

}
