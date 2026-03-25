package com.softlond.store.service.implementations;

import com.softlond.store.dto.dtoClass.ClienteDTO;
import com.softlond.store.dto.dtoConverter.ClientDTOConverter;
import com.softlond.store.entities.Category;
import com.softlond.store.entities.Client;
import com.softlond.store.repository.contracts.IClientRepository;
import com.softlond.store.service.contracts.IClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClientService implements IClientService {
    @Autowired
    private IClientRepository iClientRepository;
    @Autowired
    private ClientDTOConverter clientDTOConverter;

    @Override
    public ResponseEntity<ClienteDTO> create(ClienteDTO cliente) {
        try {
            ClienteDTO clienteNuevo = clientDTOConverter.convertToDTO(this
                    .iClientRepository.save(clientDTOConverter.convertToEntity(cliente)));
          return new ResponseEntity<ClienteDTO>(clienteNuevo
          , HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<List<ClienteDTO>> findAll() {
        try {
            return new ResponseEntity<List<ClienteDTO>>(iClientRepository.findAll().stream()
                    .map(clientDTOConverter::convertToDTO)
                    .collect(Collectors.toList())
                    , HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<ClienteDTO> getById(Long id) {
        try {
            Optional<Client> clienteConsultado = this.iClientRepository.findById(id);

            if (clienteConsultado.isPresent()) {
                return new ResponseEntity<>(clientDTOConverter.convertToDTO(clienteConsultado.get()),
                        HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<ClienteDTO> update(ClienteDTO Client) {
        try {
            return new ResponseEntity<ClienteDTO>(clientDTOConverter.convertToDTO(iClientRepository
                            .save(clientDTOConverter.convertToEntity(Client)))
                    , HttpStatus.OK);
        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<Boolean> delete(Long id) {
        try {
          iClientRepository.deleteById(id);
          return new ResponseEntity<Boolean>(true, HttpStatus.OK);

        }catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
