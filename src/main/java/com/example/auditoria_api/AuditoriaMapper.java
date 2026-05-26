package com.example.auditoria_api;

import java.util.List; // Não esqueça de importar a Lista!

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AuditoriaMapper {
    
    @Select("SELECT COUNT(*) FROM auditoria_logs")
    int contarLogs();
    
    @Insert("INSERT INTO auditoria_logs (acao, usuario) VALUES (#{acao}, #{usuario})")
    void registrarLog(@Param("acao") String acao, @Param("usuario") String usuario);

    // NOVO: Buscando todos os registros, ordenados do mais recente para o mais antigo!
    // Usamos o "AS dataCriacao" para o MyBatis entender o nome da coluna com underline do Oracle
    @Select("SELECT id, acao, usuario, data_criacao AS dataCriacao FROM auditoria_logs ORDER BY id DESC")
    List<AuditoriaLog> listarLogs();
}