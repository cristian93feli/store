package com.softlond.store.dto.dtoConverter;

import com.softlond.store.dto.dtoClass.ClienteDTO;
import com.softlond.store.dto.dtoClass.ProductDTO;
import com.softlond.store.entities.Client;
import com.softlond.store.entities.Product;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ClientDTOConverter {
    @Autowired
    private ModelMapper modelMapper;

    public ClienteDTO convertToDTO(Client client) {
        return modelMapper.map(client, ClienteDTO.class);
    }

    public Client convertToEntity(ClienteDTO clienteDTO) {
        return modelMapper.map(clienteDTO, Client.class);
    }
}
