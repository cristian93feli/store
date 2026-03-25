package com.softlond.store.controllers;

import com.softlond.store.dto.dtoClass.ClienteDTO;
import com.softlond.store.entities.Category;
import com.softlond.store.entities.Client;
import com.softlond.store.service.contracts.ICategoryService;
import com.softlond.store.service.contracts.IClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("client")
public class ClientController {
    @Autowired
    private IClientService IClientService;

    @GetMapping("/listarTodos")
    public ResponseEntity<List<ClienteDTO>> findAll(){
        return IClientService.findAll();
    }

    @PostMapping
    public ResponseEntity<ClienteDTO> create(@RequestBody ClienteDTO cliente){
        return IClientService.create(cliente);
    }
    @GetMapping("/consultaporid")
    public ResponseEntity<ClienteDTO>  getById(@RequestParam (required = false) Long id){
        return IClientService.getById(id);
    }
    @PutMapping
    public ResponseEntity<ClienteDTO> update(@RequestBody ClienteDTO cliente){
        return IClientService.update(cliente);
    }
    @DeleteMapping
    public ResponseEntity<Boolean> delete(@RequestParam Long id){
        return IClientService.delete(id);
    }
}
