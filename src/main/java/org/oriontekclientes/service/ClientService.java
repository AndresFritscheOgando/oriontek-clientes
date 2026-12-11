package org.oriontekclientes.service;

import lombok.extern.slf4j.Slf4j;
import org.oriontekclientes.dto.ClientRequestDTO;
import org.oriontekclientes.dto.ClientResponseDTO;
import org.oriontekclientes.exception.ClientExistsWithPhoneException;
import org.oriontekclientes.exception.ClientNotFoundException;
import org.oriontekclientes.mapper.AddressMapper;
import org.oriontekclientes.mapper.ClientMapper;
import org.oriontekclientes.model.Client;
import org.oriontekclientes.repository.ClientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class ClientService implements IClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public List<ClientResponseDTO> findAll(@PageableDefault(size = 20, sort = "id") Pageable pageable) {
        Page<Client> clients = clientRepository.findAll(pageable);

        return clients.stream().map(ClientMapper::toDto).toList();
    }

    @Override
    public ClientResponseDTO findById(UUID id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));

        return ClientMapper.toDto(client);
    }

    @Override
    public ClientResponseDTO createClient(ClientRequestDTO clientRequestDTO) {
        if (clientRepository.existsByPhone(clientRequestDTO.getPhone())) {
            throw new ClientExistsWithPhoneException(clientRequestDTO.getPhone());
        }

        Client savedClient = clientRepository.save(ClientMapper.toModel(clientRequestDTO));

        log.info("Client created: {}", savedClient);

        return ClientMapper.toDto(savedClient);
    }

    @Override
    public ClientResponseDTO updateClient(UUID id, ClientRequestDTO clientRequestDTO) {
        Client existingClient = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));

        if (clientRepository.existsByPhoneAndIdNot(clientRequestDTO.getPhone(), id)) {
            throw new ClientExistsWithPhoneException(clientRequestDTO.getPhone());
        }

        existingClient.setName(clientRequestDTO.getName());
        existingClient.setEmail(clientRequestDTO.getEmail());
        existingClient.setPhone(clientRequestDTO.getPhone());

        existingClient.getAddresses().clear();
        existingClient.getAddresses().addAll(AddressMapper.toModels(existingClient, clientRequestDTO.getAddresses()));

        Client savedClient = clientRepository.save(existingClient);

        log.info("Client updated: {}", savedClient);

        return ClientMapper.toDto(savedClient);
    }

    @Override
    public void deleteClient(UUID id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));

        clientRepository.deleteById(id);

        log.info("Client deleted: {}", client);
    }
}
