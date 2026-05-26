package com.example.auditoria_api;

import java.time.LocalDateTime;

public class AuditoriaLog {
    
    private Long id;
    private String acao;
    private String usuario;
    private LocalDateTime dataCriacao;

    // Métodos Getters e Setters para o Java conseguir ler e preencher as informações
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAcao() { return acao; }
    public void setAcao(String acao) { this.acao = acao; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }
}