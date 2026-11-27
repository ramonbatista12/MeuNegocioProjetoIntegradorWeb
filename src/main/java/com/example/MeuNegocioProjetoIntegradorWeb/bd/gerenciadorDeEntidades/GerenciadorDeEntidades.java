/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import java.util.List;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 *Classe respsonsavel por foeneser e genrenciar o
 *acesso ao banco de dados  de formar segura 
 *A classe conten os metodos respsonsaveis por forneser o acesso 
 *ao banco atraves de funcoes lambdas facilitando a escrita e manutencao de codigo
 *Ela foi inspirada no DSL do koltin pois foi percebido que a tecnica usada em Kotlin podia 
 *podia ser tradusida pra Java e a mesma fornesia uma maneira mais limpa para resolver o
 *problema de repeticao de codigo 
 *agora as clses que nessesitan accesar o banco de dados 
 *contam com uma forma mais pratica e sem a nessecidade
 *de gerenciar o cilclo de vida da {@code EntityManger} instacia
 *redusindo asim codigo repetido
 *As classes que usarem as chamdas nessesitam apenas saber a logica das consultas  
 * @author ramon
 */
public class GerenciadorDeEntidades {
    /**instacnia singleton da classe */
    private static GerenciadorDeEntidades instancia;
    /**
     * Bloqueio para sincronizar threads 
     * para evitar condicao de corida para a cricao e destruicao
     * da instancia atual
     */
    private static Object lock = new Object();
    /**Fabrica de {@code  EntityManager}*/
    private EntityManagerFactory fabricaGerencidoresDeEntidadde= null;
    
    private GerenciadorDeEntidades(){
      fabricaGerencidoresDeEntidadde=Persistence.createEntityManagerFactory("MeuNegocioProjetoIntegrador");
    }
    /**
     * Obteem a instancia atual da classe
     * se nao ouver uma disponivel a criara
     * @return {@code GerenciadorDeEntidades}
     */
    public static GerenciadorDeEntidades getInstancia() {
        synchronized (lock) {
            if(instancia==null){instancia = new GerenciadorDeEntidades();}}
        return instancia;
    }
    /**
     * Obtem uma instacia de {@code EntityManager}
     * @return {@code EntityManager}
     */
    private EntityManager getManager(){
    return  fabricaGerencidoresDeEntidadde.createEntityManager();
    }
    /**
     * Executa um comando no Hibernate de forma segura
     * Sem um contexto de transacao
     * @param comando lambida funcional que recebe {@code IEscopoOperacoes }
     * e retorna um valor de tipo generico 
     * @param erro lambida que sera executada caso a opercao nao seja comcluida
     * @return R tipo generico
     */
    public<R>  R executar(Function<IEscopoOperacoes,R> comando,Function<Exception,R> erro){
        var entityManager=getManager();
        var escopo=new EscopoDeOperacoes(entityManager);
        try {
          return comando.apply(escopo);
            
        } catch (Exception e) {
            return erro.apply(e);
        }finally{
        entityManager.clear();
        entityManager.close();
        escopo.limparReferenciaAEntityManager();
        }
    
    } 
    /**
     * Executa um comando no Hibernate de forma segura
     * Sem sem um  contexto de transacao
     * @param comando lambida funcional que recebe {@code IEscopoOperacoes }
     * @param erro lambida que sera executada caso a opercao nao seja comcluida
     * @return Void
     */
    public void executar(Consumer<IEscopoOperacoes> comando,Consumer<Exception> erro){
     var entityManger=getManager();
     var escopo=new EscopoDeOperacoes(entityManger);
        try {
            comando.accept(escopo);
            } 
        catch (Exception e) {
            erro.accept(e);
            }
        finally{
               escopo.limparReferenciaAEntityManager();
               entityManger.clear();
               entityManger.close();
               }
        
    
    }
    /**
     * Executa um comando no Hibernate de forma segura
     * Em contexto de transacao
     * @param comando lambida funcional que recebe {@code IEscopoOperacoes }
     * e retorna um valor de tipo generico 
     * @param erro lambida que sera executada caso a opercao nao seja comcluida
     * @return R tipo generico
     */
    public<R> R executarEntransacao(Function<IEscopoOperacoes,R> comando,Function<Exception,R> erro){
    var entityManager=getManager();
    var escopo=new EscopoDeOperacoes(entityManager);
    var transacao=entityManager.getTransaction();
        try {
            transacao.begin();
            var resultado=comando.apply(escopo);
            transacao.commit();
            return resultado;
        } catch (Exception e) {
            if(transacao.isActive()){
            transacao.rollback();
            }
            return erro.apply(e);
        } finally {
            entityManager.clear();
            entityManager.close();
            escopo.limparReferenciaAEntityManager();
        }
    }
    /**
     * Executa um comando no Hibernate de forma segura
     * Em um  contexto de transacao
     * @param comando lambida funcional que recebe {@code IEscopoOperacoes }
     * @param erro lambida que sera executada caso a opercao nao seja comcluida
     * @return Void
     */
    public void executarEntransacao(Consumer<IEscopoOperacoes> comando,Consumer<Exception> erro){
     var entityManager=getManager();
     var escopo=new EscopoDeOperacoes(entityManager);
     var transacao=entityManager.getTransaction();
        try {
            transacao.begin();
            comando.accept(escopo);
            transacao.commit();
        } catch (Exception e) {
            if(transacao.isActive()){
            transacao.rollback();
            }
            erro.accept(e);
        } finally {
            entityManager.clear();
            entityManager.close();
            escopo.limparReferenciaAEntityManager();
        }
    
    }
    
    public void finalizar(){
     synchronized(lock){
       
     fabricaGerencidoresDeEntidadde.close();
     fabricaGerencidoresDeEntidadde=null;
     instancia=null;
       
       }
    
     
   }
}

