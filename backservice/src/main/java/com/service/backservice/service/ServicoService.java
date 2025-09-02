package com.service.backservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.service.backservice.entity.Servico;
import com.service.backservice.repository.ServicoRepository;

@Service
public class ServicoService {
    @Autowired
    private ServicoRepository servicoRepository;

    public List<Servico> buscarTodos(){
        return servicoRepository.findAll();
    }

    public List<Servico> buscarServicosPagamentosPendentes(){
        return servicoRepository.buscarServicosPagamentoPendente();
    }

    public List<Servico> buscarServicosCancelados(){
        return servicoRepository.buscarServicosCancelados();
    }

    public Servico inserir(Servico servico){

        if(servico.getValorPago()==null || servico.getValorPago()==0 || servico.getDataPagamento()==null){
            servico.setStatus("Pendente");
        } else{
            servico.setStatus("Realizado");
        }
        //return servicoRepository.save.(servico);
        Servico servicoBanco = servicoRepository.save(servico);
        return servicoBanco;
        
    }

    public Servico alterar(Servico servico){

        if(servico.getValorPago()!=null && servico.getValorPago()>0 && servico.getDataPagamento()!=null){
            servico.setStatus("Realizado");
        }
        return servicoRepository.saveAndFlush(servico);
    }

    public void excluir(Long id){
        Servico servico = servicoRepository.findById(id).get();
        servicoRepository.delete(servico );
    }
}
