/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb.bd.daos;


import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeEndereco;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ramon
 */
public class DaosEndereco {
    private  GerenciadorDeEntidades gerenciadorDeEntidades;
    public DaosEndereco(GerenciadorDeEntidades g){
     gerenciadorDeEntidades=g;
    }
    public List<EntidadeEndereco> getEnderecosPorCLiente(Long id){
        
    return gerenciadorDeEntidades.executar(
        escopo->{
            var criteria =escopo.getCriteriaBuilder();
            var query=criteria.createQuery(EntidadeEndereco.class);
            var raiz=query.from(EntidadeEndereco.class);
            var predicado =criteria.equal(raiz.get("idCliente"), id);
            query.select(raiz).where(predicado);
            return escopo.selectList(query);
        }, 
        erro->{
        erro.printStackTrace();
        return new ArrayList<>();
        });
  
    }
 
}
