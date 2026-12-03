/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb.bd.daos;


import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeTelefone;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.ResultadoIo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ramon
 */
public class DaosTelefone {
    private GerenciadorDeEntidades gerenciadorDeEntidades;
    
   public DaosTelefone(GerenciadorDeEntidades g){
   this.gerenciadorDeEntidades=g;
   }
   
   public List<EntidadeTelefone> getTelefonesPorCliente(Long idCLiente){
    return gerenciadorDeEntidades.executar(
            escopo->{
            var criteria =escopo.getCriteriaBuilder();
            var query= criteria.createQuery(EntidadeTelefone.class);
            var rais = query.from(EntidadeTelefone.class);
            var predicado =criteria.equal(rais.get("idCliente"),idCLiente);
            query.select(rais).where(predicado);
            return escopo.selectList(query);
            
            },
            erro->{
            erro.printStackTrace();
            return  new ArrayList<>();
            });
    
   }

   public ResultadoIo<EntidadeTelefone> salvarTelefone(EntidadeTelefone entidadeTelefone){
    return gerenciadorDeEntidades.executarEntransacao((comando)->{return new ResultadoIo.OK<>(comando.merge(entidadeTelefone));},
                                                      (erro)->{return  new ResultadoIo.Erro<>(erro.getMessage());});
    
   }
  
                
}
