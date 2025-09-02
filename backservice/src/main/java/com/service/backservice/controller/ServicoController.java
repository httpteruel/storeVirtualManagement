package com.service.backservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.service.backservice.entity.Servico;
import com.service.backservice.service.ServicoService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/api/servico")
public class ServicoController {
    
    @Autowired
    private ServicoService servicoService;

    public List<Servico> buscarTodos(){
        return servicoService.buscarTodos();
    }
    
    @GetMapping("/pagamentoPendentes")
    public List<Servico> buscarServicoPagamentoPendente(){
        return  servicoService.buscarServicosPagamentosPendentes();
    }

    @GetMapping("/cancelados")
    public List<Servico> buscarServicosCancelados(){
        return servicoService.buscarServicosCancelados();
    }

    @PostMapping("")
    public Servico inserir(@RequestBody Servico servico){
        return servicoService.inserir(servico);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathParam("id")Long id){
        servicoService.excluir(id);
        return ResponseEntity.ok().build();
    }
    

}
