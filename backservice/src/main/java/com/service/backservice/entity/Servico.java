package com.service.backservice.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Entity
@Table(name="servico")
@Data
public class Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    @Column(name = "nome_cliente")
    private String nomeCliente;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "data_inicio")
    private Date dataInicio = new Date();
    
    @Temporal(TemporalType.DATE)
    @Column(name = "data_termino")
    private Date dataTermino;
    
    @Column(name = "valor_servico")
    private Double valorServico;
    
    @Column(name = "valor_pago")
    private Double valorPago;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "data_pagamento")
    private Date dataPagamento;
    
    @Column(name = "descricao_servico")
    private String descricaoServico;
    
    private String status;

}
