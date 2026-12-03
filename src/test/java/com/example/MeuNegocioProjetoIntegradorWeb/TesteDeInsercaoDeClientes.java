/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb;

import com.example.MeuNegocioProjetoIntegradorWeb.bd.daos.DaoEntidadeCliente;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeCliente;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeEndereco;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeTelefone;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.ResultadoIo;
import java.util.Arrays;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;

/**
 *
 * @author ramon
 */
public class TesteDeInsercaoDeClientes {
    private static GerenciadorDeEntidades gerenciadorDeEntidades;
    private static DaoEntidadeCliente clienteDao;
    public TesteDeInsercaoDeClientes() {
    }
    
    @BeforeAll
    public static void criarClases(){
    gerenciadorDeEntidades= GerenciadorDeEntidades.getInstancia();
    clienteDao= new DaoEntidadeCliente(gerenciadorDeEntidades);
    }
    /**testa o salvar cleitne com o metodo merge*/   
    @Test
    public void salvarCliente(){
     var entidadeCliente = new EntidadeCliente();
     entidadeCliente.setNome("Cliente de teste");
     entidadeCliente.setCnpj("12.1234.123/1234-12");
     entidadeCliente.setId(null);
     entidadeCliente.setTelefones(Arrays.asList(new EntidadeTelefone[]{}));
     entidadeCliente.setEnderecos(Arrays.asList(new EntidadeEndereco[]{}));
     var resultado= clienteDao.salvarCliente(entidadeCliente);
     assertEquals(ResultadoIo.OK.class,resultado.getClass());
    }
    /**testa o salvar cleitne com o metodo Perssit*/   
    @Test
    public void salvarClienteMetodoPersist(){
     var entidadeCliente = new EntidadeCliente();
     entidadeCliente.setNome("Cliente de teste");
     entidadeCliente.setCnpj("12.1234.123/1234-12");
     entidadeCliente.setCpf("131.131.131-12");
     entidadeCliente.setId(null);
     entidadeCliente.setTelefones(Arrays.asList(new EntidadeTelefone[]{}));
     entidadeCliente.setEnderecos(Arrays.asList(new EntidadeEndereco[]{}));
     var resultado= clienteDao.salvarCliente(entidadeCliente,Arrays.asList(new EntidadeEndereco[]{}),Arrays.asList(new EntidadeTelefone[]{}));
     assertEquals(ResultadoIo.OK.class,resultado.getClass());
     switch(resultado){
         case ResultadoIo.OK<?> ok-> {
             assertNotNull(((EntidadeCliente)ok.r()).getId());
         } 
         default->{}
     }
    }
    
    
}
