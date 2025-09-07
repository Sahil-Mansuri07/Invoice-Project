package com.sahil.invoice.controller;

import com.sahil.invoice.dto.ClientDTO;
import com.sahil.invoice.exceptionHandler.InvoiceException;
import com.sahil.invoice.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/clientHome")
public class ClientController {

    @Autowired
    ClientService  clientService;





    // Save client details
    @PostMapping("/saveClient")
    public ResponseEntity<ClientDTO> saveClient(@RequestBody ClientDTO clientDTO) {

        if (clientDTO == null) {
            throw new InvoiceException("Invalid request");
        }

        try {
            ClientDTO savedClient = clientService.saveClient(clientDTO);

            if (savedClient == null) {
                throw new InvoiceException("Client not saved");
            }

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedClient);

        } catch (InvoiceException e) {
            throw new InvoiceException("Client not saved");
        } catch (Exception e) {
           throw new InvoiceException("Something went wrong");
        }
    }


    // get all clients
    @GetMapping("/getAllClients")
    public ResponseEntity<List<ClientDTO>> getAllClients() {

        try {
            List<ClientDTO> allClients = clientService.getAllClient();

            if (allClients.isEmpty()) {
                throw new InvoiceException("Client not found");
            }

            return ResponseEntity.status(HttpStatus.OK).body(allClients);
        }
       catch (InvoiceException e) {
            throw new InvoiceException("Something went wrong");
       }


    }

    //get client by client id
    @GetMapping("/getClientById/{clientId}")
    public ResponseEntity<ClientDTO> getClientById(@PathVariable UUID clientId) {

        if (clientId == null) {
            throw new InvoiceException("Invalid request");
        }


        try {
            ClientDTO client = clientService.getClientById(clientId);

            if (client == null) {
             throw new InvoiceException("Client not found");
            }
            return ResponseEntity.status(HttpStatus.OK).body(client);
        }
        catch (InvoiceException e) {
            throw new InvoiceException("Something went wrong");
        }
    }

    //get client by mobile number
    @GetMapping("/getClientByMobile/{mobile}")
    public ResponseEntity<List<ClientDTO>> getClientByMobile(@PathVariable String mobile)
    {

        if (mobile.length() != 10) {
          throw  new InvoiceException("Enter valid mobile number");
        }


        try {
            List<ClientDTO> clients = clientService.getClientByMobile(mobile);

            if (clients.isEmpty()) {
                throw new InvoiceException("Client not found");
            }

            return ResponseEntity.status(HttpStatus.OK).body(clients);
        }
        catch (InvoiceException e) {
            throw new InvoiceException("Something went wrong");
        }
    }


    // get client by name
    @GetMapping("/getClientByName/{name}")
    public ResponseEntity<List<ClientDTO>> getClientByName(@PathVariable String name)
    {

        if (name == null || name.trim().isEmpty()) {
       throw new InvoiceException("Enter valid name");
        }

        try {
            List<ClientDTO> clients = clientService.getClientByName(name);

            if (clients.isEmpty()) {
          throw new InvoiceException("Client not found");
            }

            return ResponseEntity.status(HttpStatus.OK).body(clients);
        }
        catch (InvoiceException e) {
            throw new InvoiceException("Something went wrong");
        }
}

    // update client details
   @PutMapping("/updateClient")
    public ResponseEntity<ClientDTO> updateClient(@RequestBody ClientDTO clientDTO)
    {

        if (clientDTO == null) {
       throw new InvoiceException("Invalid request");
        }


        try {
            ClientDTO savedClient = clientService.updateClient(clientDTO);

            return ResponseEntity.status(HttpStatus.OK).body(savedClient);
        }
        catch (InvoiceException e) {
           throw new InvoiceException("Something went wrong");
        }


    }

    // delete client
    @DeleteMapping("/deleteClientById/{clientId}")
    public ResponseEntity<String> deleteClientById(@PathVariable UUID clientId)
    {
        if (clientId == null) {
      throw new InvoiceException("Invalid request");
        }

        try {
            ClientDTO client = clientService.getClientById(clientId);

            if (client == null) {
                throw new InvoiceException("Client not found");
            }

            clientService.deleteClient(clientId);
            return ResponseEntity.status(HttpStatus.OK).body("Client successfully deleted");
        }
        catch (InvoiceException e) {
            throw new InvoiceException("Something went wrong");
        }

    }

    // delete all clients
    @DeleteMapping("/deleteAllClients")
    public ResponseEntity<ClientDTO> deleteAllClients() {
        try {
            clientService.deleteAllClients();
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        }
        catch (InvoiceException e) {
            throw new InvoiceException("Something went wrong");
        }
    }
}
