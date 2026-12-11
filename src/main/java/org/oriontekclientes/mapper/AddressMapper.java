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
            addressResponseDTOs.add(new AddressResponseDTO(
                    address.getId(),
                    address.getStreet(),
                    address.getCity(),
                    address.getState(),
                    address.getZipCode(),
                    address.getCountry()
            ));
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
            address.setStreet(addressRequestDTO.street());
            address.setCity(addressRequestDTO.city());
            address.setState(addressRequestDTO.state());
            address.setZipCode(addressRequestDTO.zipCode());
            address.setCountry(addressRequestDTO.country());
            address.setClient(client);
            addresses.add(address);
        }
        return addresses;
    }
}
