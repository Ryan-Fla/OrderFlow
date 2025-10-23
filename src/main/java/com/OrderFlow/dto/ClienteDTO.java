package com.OrderFlow.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ClienteDTO {
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @Email(message = "E-mail inválido")
    private String email;

    @NotBlank(message = "O endereço é obrigatório")
    private String endereco;

    public ClienteDTO(){
    }

    public ClienteDTO(String endereco, String email, String nome, Long id) {
        this.endereco = endereco;
        this.email = email;
        this.nome = nome;
        this.id = id;
    }

    public @Email(message = "E-mail inválido") String getEmail() {
        return email;
    }

    public void setEmail(@Email(message = "E-mail inválido") String email) {
        this.email = email;
    }

    public @NotBlank(message = "O endereço é obrigatório") String getEndereco() {
        return endereco;
    }

    public void setEndereco(@NotBlank(message = "O endereço é obrigatório") String endereco) {
        this.endereco = endereco;
    }

    public @NotBlank(message = "O nome é obrigatório") String getNome() {
        return nome;
    }

    public void setNome(@NotBlank(message = "O nome é obrigatório") String nome) {
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
