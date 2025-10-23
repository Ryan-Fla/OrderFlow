package com.OrderFlow.service;

import com.OrderFlow.dto.ClienteDTO;
import com.OrderFlow.mapper.ClienteMapper;
import com.OrderFlow.model.Cliente;
import com.OrderFlow.repository.ClienteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper mapper;

    public List<ClienteDTO> listarTodos(){
        return clienteRepository.findAll().stream().map(mapper::toDTO)
                .toList();
    }
    public Optional<Cliente> buscarPorId(Long id){
        return clienteRepository.findById(id);
    }
    public ClienteDTO criar(ClienteDTO dto) {
        if (clienteRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }
        Cliente cliente = mapper.toEntity(dto);
        return mapper.toDTO(clienteRepository.save(cliente));
    }
    public ClienteDTO atualizar(Long id, ClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado"));
        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail());
        cliente.setEndereco(dto.getEndereco());
        return mapper.toDTO(clienteRepository.save(cliente));
    }
    public void deletar(Long id){
        clienteRepository.deleteById(id);
    }
}