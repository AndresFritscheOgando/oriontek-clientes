package org.oriontekclientes.service;

import org.oriontekclientes.exception.ClientExistsWithPhoneException;
import org.oriontekclientes.exception.ClientNotFoundException;
import org.oriontekclientes.model.Client;
import org.oriontekclientes.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client findById(UUID id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));
    }

    public Client create(Client client) {
        if (clientRepository.existsByPhone(client.getPhone())) {
            throw new ClientExistsWithPhoneException(client.getPhone());
        }
        return clientRepository.save(client);
    }

    public Client update(UUID id, Client client) {
        if (!clientRepository.existsById(id)) {
            throw new ClientNotFoundException(id);
        }
        if (clientRepository.existsByPhoneAndIdNot(client.getPhone(), id)) {
            throw new ClientExistsWithPhoneException(client.getPhone());
        }
        client.setId(id);
        return clientRepository.save(client);
    }

    public void delete(UUID id) {
        if (!clientRepository.existsById(id)) {
            throw new ClientNotFoundException(id);
        }
        clientRepository.deleteById(id);
    }
}
