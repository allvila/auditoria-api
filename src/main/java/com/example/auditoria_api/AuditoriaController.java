package com.example.auditoria_api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auditoria")
public class AuditoriaController {

    private final AuditoriaMapper auditoriaMapper;

    public AuditoriaController(AuditoriaMapper auditoriaMapper) {
        this.auditoriaMapper = auditoriaMapper;
    }

    // Nossa rota de inserção e teste (a que já estava funcionando)
    @GetMapping("/status")
    public String status() {
        auditoriaMapper.registrarLog("ACESSO_SISTEMA", "Sistema Integrado (Token API)");
        return "SUCESSO: Você tem acesso ao sistema de auditoria corporativo! Log registrado no banco.";
    }

    // NOVA ROTA: Listando os logs (A cereja do bolo do seu portfólio)
    @GetMapping("/logs")
    public List<AuditoriaLog> listar() {
        // Quando chamarem essa rota, o Java vai no banco, pega a lista e transforma em JSON automaticamente!
        return auditoriaMapper.listarLogs();
    }
}