/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb;

import com.example.MeuNegocioProjetoIntegradorWeb.bd.daos.DaoEntidadeCliente;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.ResultadoIo;
import org.aspectj.lang.annotation.After;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;

/**
 *
 * @author ramon
 */
public class TesteSelectUsuarios {
    private static GerenciadorDeEntidades gerenciadorDeEntidades;
    private static DaoEntidadeCliente clienteDao;
    
     public TesteSelectUsuarios() {
    }
     
    @BeforeAll 
    public static void montarClases(){
    gerenciadorDeEntidades= GerenciadorDeEntidades.getInstancia();
    clienteDao = new  DaoEntidadeCliente(gerenciadorDeEntidades);
    }  
    /**testa se o banco de dados retorna uma lista com dados */
    @Test
    public void testarLista(){
    var lista = clienteDao.listaDeClientes();
    assertFalse(lista.isEmpty());
    }
    /**
     * vaida se o metodo obtem um cliente conhecido
     * Obs o metodo retorna ResultadoIo.Ok caso aja um cliente e 
     * ResultadoIo.Erro caso aja algum erro
     */
    @Test
    public void selectCliente(){
     var cliente = clienteDao.obterCliente(1L);
        assertEquals(ResultadoIo.OK.class,cliente.getClass());
    }
    /**
     * Testa se a calsse retorno ResultadoIO.Erro para cleintes inesistentes
     */
    @Test
    public void selectClienteInesistente(){
     var cliente = clienteDao.obterCliente(1000L);
        assertEquals(ResultadoIo.Erro.class,cliente.getClass());
    }
    
    
}
