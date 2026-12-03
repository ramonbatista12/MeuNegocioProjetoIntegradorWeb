/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb.bd.daos;


import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.ResultadoIo;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeCliente;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeEndereco;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeTelefone;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.Par;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.RespostaDefault;
import jakarta.persistence.criteria.JoinType;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ramon
 */
public class DaoEntidadeCliente {
    private GerenciadorDeEntidades gerenciadorDeEntidades;
    
    public DaoEntidadeCliente(GerenciadorDeEntidades g){
     this.gerenciadorDeEntidades =g;
    }
    
    public List<EntidadeCliente> pesquisarClientePorNome(String nome){
       return gerenciadorDeEntidades.executar(escopo->{
           var criteria= escopo.getCriteriaBuilder();
           var querye=criteria.createQuery(EntidadeCliente.class);
           var raiz =querye.from(EntidadeCliente.class);
           var predicado= criteria.like(raiz.get("nome"), "%"+nome+"%");
           raiz.fetch("telefones", JoinType.LEFT);
           querye.select(raiz).where(predicado);
           return escopo.selectList(querye) ;
       }, erro->{
        erro.printStackTrace();
        return new ArrayList<>();
       });
    
    }
    
    public List<EntidadeCliente> pesquisarClientePorCpf(String cpf){
      return gerenciadorDeEntidades.executar(
              escopo->{
              var criteria=escopo.getCriteriaBuilder();
              var query=criteria.createQuery(EntidadeCliente.class);
              var raiz =query.from(EntidadeCliente.class);
              var predicado= criteria.like(raiz.get("cpf"), "%"+cpf+"%");
              raiz.fetch("telefones", JoinType.LEFT);
              query.select(raiz).where(predicado);
              return escopo.selectList(query);
            
              },
              erro->{
              erro.printStackTrace();
              return new ArrayList<>();
              });
   
    }
    
    public List<EntidadeCliente> pesquisarClientePorCnpj(String cnpj){
        return  gerenciadorDeEntidades.executar(
                escopo->{
                var criteria=escopo.getCriteriaBuilder();
                var querye=criteria.createQuery(EntidadeCliente.class);
                var raiz =querye.from(EntidadeCliente.class);
                var predicado= criteria.like(raiz.get("cnpj"), "%"+cnpj+"%");
                raiz.fetch("telefones", JoinType.LEFT);
                querye.select(raiz).where(predicado);
                return escopo.selectList(querye);},
                erro->{
                erro.printStackTrace();
                return new ArrayList<>();});
    
    }
    
    public List<EntidadeCliente> listaDeClientes(){
        
       return gerenciadorDeEntidades.executar(
         escopo->{
         System.out.println("caregando lista de clientes");
         var criteria=escopo.getCriteriaBuilder();
         var querye =criteria.createQuery(EntidadeCliente.class);
         var raiz =querye.from(EntidadeCliente.class);
         raiz.fetch("telefones", JoinType.LEFT);
         querye.select(raiz);
         return escopo.selectList(querye);
         },
         erro->{
         erro.printStackTrace();
         return  new ArrayList<>();
        });
        
        
    }
    
    public ResultadoIo<EntidadeCliente> obterCliente(Long id){
      return gerenciadorDeEntidades.executar(
              escopo->{
                 var criteria=escopo.getCriteriaBuilder();
                 var query=criteria.createQuery(EntidadeCliente.class);
                 var raiz =query.from(EntidadeCliente.class);
                 var predicado=criteria.equal(raiz.get("id"),id);
                 query.select(raiz).where(predicado);
                 var cliente= escopo.selectResultadoUnico(query);
                 if (cliente==null) return  new ResultadoIo.Erro<>("Cliente nao encontrado");
                 else return new ResultadoIo.OK(cliente);
                 },
              erro->{
                erro.printStackTrace();
                return new ResultadoIo.Erro(RespostaDefault.NaoEncontrado.getMenssagen());
                 });
        

    }
    
    public ResultadoIo<Void> salvarCliente(EntidadeCliente entidadeCliente,List<EntidadeEndereco>listaEntidadeEndereco,List<EntidadeTelefone>listaEntidadeCliente){
        return gerenciadorDeEntidades.executarEntransacao(
                escopo->{
                listaEntidadeEndereco.forEach((e)->{
                e.setIdCliente(entidadeCliente.getId());});
                
                listaEntidadeCliente.forEach((t)->{
                t.setIdCliente(entidadeCliente.getId());});
                
                entidadeCliente.setEnderecos(listaEntidadeEndereco);
                entidadeCliente.setTelefones(listaEntidadeCliente);
                escopo.persist(entidadeCliente)  ;
                return new ResultadoIo.OK(null);
                },
                erro->{
                erro.printStackTrace();
                return new ResultadoIo.Erro<>(RespostaDefault.OperacaoNaoComcluida.getMenssagen());
                });
        

    }
    
    public ResultadoIo<EntidadeCliente> editarCliente(EntidadeCliente entidadeCliente,List<EntidadeEndereco>listaEntidfadeEndereco,List<EntidadeTelefone> listaEntidadeTelefone){
    
       return gerenciadorDeEntidades.executarEntransacao(
                escopo->{
                listaEntidfadeEndereco.forEach((e)->{
                e.setIdCliente(entidadeCliente.getId()); });
                
                listaEntidadeTelefone.forEach((t)->{
                t.setIdCliente(entidadeCliente.getId());});
                
                entidadeCliente.setTelefones(listaEntidadeTelefone);
                entidadeCliente.setEnderecos(listaEntidfadeEndereco);
                
                return new ResultadoIo.OK<>(escopo.merge(entidadeCliente));
                }, 
                erro->{
                erro.printStackTrace();   
                return new ResultadoIo.Erro<>(RespostaDefault.OperacaoNaoComcluida.getMenssagen());
                });
        
        
        
    }
   
    public EntidadeCliente clientePorId(Long id){
        return  gerenciadorDeEntidades.executar(
                escopo->{
                var criteria=escopo.getCriteriaBuilder();
                var querye =criteria.createQuery(EntidadeCliente.class);
                var raiz =querye.from(EntidadeCliente.class);
                raiz.fetch("telefones", JoinType.LEFT);
                var predicado =criteria.equal(raiz.get("id"),id);
                querye.select(raiz).where(predicado);
                return escopo.selectResultadoUnico(querye);
                }, 
                erro->{
                erro.printStackTrace();
                return null;});
    
    }
    
    public ResultadoIo<Void> apagarCliente(EntidadeCliente e){
    
    return gerenciadorDeEntidades.executarEntransacao(
              escopo->{
              List<Par<String,Object>> argumento= new ArrayList<Par<String,Object>>();
              argumento.add(new Par<>("id",e.getId()));
              escopo.nativeQuery("delete from produto_selecionado where id_req in (select id from requisicao where id_cli =:id)", 
                                 argumento);
              escopo.nativeQuery("delete from historicorequisicoes where id_req in (select id from requisicao where id_cli =:id)", 
                                 argumento);
              escopo.nativeQuery("delete from requisicao where id_cli =:id", argumento);
              
              var cliente=escopo.getEntityManager().find(EntidadeCliente.class, e.getId());
              escopo.remove(cliente);
              return new ResultadoIo.OK<>(null);
              },
             
              erro->{
              erro.printStackTrace();
              return new ResultadoIo.Erro<>(RespostaDefault.OperacaoNaoComcluida.getMenssagen());
        
              });
        
   
    }
    
    public ResultadoIo<EntidadeCliente> salvarCliente(EntidadeCliente entidade){
     return gerenciadorDeEntidades.executarEntransacao((comando)->{return new ResultadoIo.OK<>(comando.merge(entidade));},
                                                       (erro)->{return new ResultadoIo.Erro<>(erro.getMessage());});
    }    
   
}
