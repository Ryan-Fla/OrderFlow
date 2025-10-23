package com.OrderFlow.config;


import com.OrderFlow.model.Cliente;
import com.OrderFlow.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ClienteRepository clienteRepository;

    @Override
    public void run(String... args) {
        if (clienteRepository.count() == 0) {
            log.info("🔹 Inserindo dados iniciais de clientes...");

            List<Cliente> clientes = List.of(
                    Cliente.builder()
                            .nome("Carlos Silva")
                            .email("carlos.silva@email.com")
                            .endereco("Rua das Palmeiras, 120 - São Paulo/SP")
                            .build(),
                    Cliente.builder()
                            .nome("Fernanda Lima")
                            .email("fernanda.lima@email.com")
                            .endereco("Av. Atlântica, 987 - Rio de Janeiro/RJ")
                            .build(),
                    Cliente.builder()
                            .nome("João Pereira")
                            .email("joao.pereira@email.com")
                            .endereco("Rua das Acácias, 45 - Belo Horizonte/MG")
                            .build()
            );

            clienteRepository.saveAll(clientes);
            log.info("✅ Clientes iniciais inseridos com sucesso!");
        } else {
            log.info("✅ Clientes já existentes, nenhuma inserção necessária.");
        }
    }
}