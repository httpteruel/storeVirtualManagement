package com.service.backservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.service.backservice.entity.Servico;


public interface ServicoRepository extends JpaRepository<Servico, Long>{
    // A consulta foi simplificada para buscar apenas serviços com valorPago > 0.
    // Isso é mais eficiente e evita a sintaxe incorreta do "is <> null".
    @Query("select s from Servico s where s.valorPago > 0") 
    List<Servico> buscarServicosPagamentoPendente();    

    @Query("select s from Servico s where s.status = 'Cancelado'")
    List<Servico> buscarServicosCancelados();
}
