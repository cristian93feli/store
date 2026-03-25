package com.softlond.store.service.contracts;

import com.softlond.store.dto.dtoClass.ClienteDTO;
import com.softlond.store.entities.Category;
import com.softlond.store.entities.Client;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IClientService {

    public ResponseEntity<ClienteDTO> create(ClienteDTO cliente);

    public ResponseEntity<List<ClienteDTO>> findAll();

    public ResponseEntity<ClienteDTO>  getById(Long id);

    public ResponseEntity<ClienteDTO> update(ClienteDTO Client);

    public ResponseEntity<Boolean> delete(Long id);
}
