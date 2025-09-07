package com.sahil.invoice.service;


import com.sahil.invoice.dto.ClientDTO;
import com.sahil.invoice.dto.InvoiceDTO;
import com.sahil.invoice.dto.ShipmentDTO;
import com.sahil.invoice.entity.ClientEntity;
import com.sahil.invoice.entity.InvoiceEntity;
import com.sahil.invoice.enums.InvoiceStatus;
import com.sahil.invoice.exceptionHandler.InvoiceException;
import com.sahil.invoice.mapper.ClientMapper;
import com.sahil.invoice.repository.ClientRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ClientService {


    @Autowired
    ClientRepository clientRepository;

    @Autowired
   ClientMapper clientMapper;

    @Autowired
    InvoiceService  invoiceService;


    @Transactional
    public ClientDTO saveClient(ClientDTO clientDTO) {

        if (clientDTO == null) {
            throw new InvoiceException("Invalid client data");
        }

        // Convert DTO → Entity
        ClientEntity clientEntity = clientMapper.toEntity(clientDTO);

        // Save Client
        ClientEntity savedClient = clientRepository.save(clientEntity);

        // Convert Back to DTO
        ClientDTO savedClientDTO = clientMapper.toDTO(savedClient);

        // Auto-generate empty draft invoice
        InvoiceDTO invoice = new InvoiceDTO();
        invoice.setClientDTO(savedClientDTO);
        invoice.setStatus(InvoiceStatus.DRAFT);
        invoice.setTotalAmount(0.0);
        invoice.setNote(null);
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setDueDate(LocalDate.now().plusDays(7)); // Default 7-day due date
        invoice.setInvoiceItems(new ArrayList<>());
        invoice.setShipment(new ShipmentDTO());

        // Save Invoice
        InvoiceDTO savedInvoice = invoiceService.saveInvoice(invoice);

        return savedClientDTO;
    }


    // get all clients
    public List<ClientDTO> getAllClient() {

        List<ClientEntity> allClients = clientRepository.findAll();

        if (allClients.isEmpty()) {
            throw new InvoiceException("No clients found");
        }

        // Convert List<ClientEntity> → List<ClientDTO> using Streams
        return allClients.stream()
                .map(clientMapper::toDTO)
                .collect(Collectors.toList());
    }

    // get client by clientId
    public ClientDTO getClientById(Long clientId)
    {

        ClientEntity clientEntity = clientRepository.findById(clientId)
                .orElseThrow(() -> new InvoiceException("Client not found"));
        return clientMapper.toDTO(clientEntity);

    }




    // get client by name
    public List<ClientDTO> getClientByName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new InvoiceException("Invalid Client name");
        }

        // Fetch clients by name, or throw exception if not found
        List<ClientEntity> allClients = clientRepository.findByName(name)
                .orElseThrow(() -> new InvoiceException("Client not found"));

        // Convert List<ClientEntity> → List<ClientDTO> using Streams
        return allClients.stream()
                .map(clientMapper::toDTO)
                .collect(Collectors.toList());
    }


    // get client by mobile number
    public List<ClientDTO> getClientByMobile(String mobile) {

        if (mobile == null || mobile.length() != 10) {
            throw new InvoiceException("Invalid mobile number");
        }

        // Fetch all clients by mobile or throw exception if not found
        List<ClientEntity> allClients = clientRepository.findByMobile(mobile)
                .orElseThrow(() -> new InvoiceException("No clients found with mobile: " + mobile));

        // Convert List<ClientEntity> → List<ClientDTO> using Stream API
        return allClients.stream()
                .map(clientMapper::toDTO)
                .collect(Collectors.toList());
    }

/*

    // get client by mail id
    public List<ClientDTO> getClientByMail(String mail) {


            List<ClientEntity> allClients = clientRepository.findByEmail(mail);

        if (allClients.isEmpty()) {
            throw new InvoiceException("No clients found with email: " + mail);
        }

            List<ClientDTO> clientDTOS = new ArrayList<>();

            for (ClientEntity clientEntity : allClients) {

                clientDTOS.add(clientMapper.toDTO(clientEntity));

            }

            return clientDTOS;
        }
*/



    // update client details
    public ClientDTO updateClient(ClientDTO clientDTO)
    {

        if (clientDTO == null) {
            throw new InvoiceException("Invalid client data");
        }

        ClientEntity clientEntity = clientMapper.toEntity(clientDTO);

        ClientEntity client1=clientRepository.findById(clientEntity.getClientId()).orElseThrow(()->new InvoiceException("Client not found"));

        client1.setName(clientEntity.getName());
        client1.setMobile(clientEntity.getMobile());
        client1.setEmail(clientEntity.getEmail());
        client1.setAddress(clientEntity.getAddress());
        client1.setCity(clientEntity.getCity());
        client1.setState(clientEntity.getState());
        client1.setPostalCode(clientEntity.getPostalCode());
        client1.setCountry(clientEntity.getCountry());


        return clientMapper.toDTO(clientRepository.save(client1));

    }



    // delete client by client id
    public void deleteClient(Long clientId) {

        if (clientId == null) {
            throw new InvoiceException("Invalid client id");
        }

        if (!clientRepository.existsById(clientId)) {
            throw new InvoiceException("Client ID not found: " + clientId);
        }
        clientRepository.deleteById(clientId);
    }

    // delete all clients
    public void deleteAllClients()
    {
        clientRepository.deleteAll();
    }

}
