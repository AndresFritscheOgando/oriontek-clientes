package org.oriontekclientes.mapper;

import org.oriontekclientes.dto.AddressRequestDTO;
import org.oriontekclientes.dto.AddressResponseDTO;
import org.oriontekclientes.model.Address;
import org.oriontekclientes.model.Client;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AddressMapper {

    public static List<AddressResponseDTO> toDtos(List<Address> addresses) {
        if (addresses == null) {
            return new ArrayList<>();
        }

        List<AddressResponseDTO> addressResponseDTOs = new ArrayList<>();
        for (Address address : addresses) {
            AddressResponseDTO addressResponseDTO = new AddressResponseDTO();
            addressResponseDTO.setId(address.getId());
            addressResponseDTO.setStreet(address.getStreet());
            addressResponseDTO.setCity(address.getCity());
            addressResponseDTO.setState(address.getState());
            addressResponseDTO.setZipCode(address.getZipCode());
            addressResponseDTO.setCountry(address.getCountry());
            addressResponseDTOs.add(addressResponseDTO);
        }
        return addressResponseDTOs;
    }

    public static List<Address> toModels(Client client, List<AddressRequestDTO> addressRequestDTOs) {
        if (addressRequestDTOs == null) {
            return new ArrayList<>();
        }

        List<Address> addresses = new ArrayList<>();
        for (AddressRequestDTO addressRequestDTO : addressRequestDTOs) {
            Address address = new Address();
            address.setStreet(addressRequestDTO.getStreet());
            address.setCity(addressRequestDTO.getCity());
            address.setState(addressRequestDTO.getState());
            address.setZipCode(addressRequestDTO.getZipCode());
            address.setCountry(addressRequestDTO.getCountry());
            address.setClient(client);
            addresses.add(address);
        }
        return addresses;
    }
}
