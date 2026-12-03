/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb;

import com.example.MeuNegocioProjetoIntegradorWeb.bd.daos.DaosEndereco;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeEndereco;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.ResultadoIo;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;

/**
 *
 * @author ramon
 */
public class testesEnEnderecos {
    private static GerenciadorDeEntidades gerenciadorDeEntidades;
    private static DaosEndereco enderecoDao;
    @BeforeAll
    public static void caregarClasses(){
    gerenciadorDeEntidades = GerenciadorDeEntidades.getInstancia();
    enderecoDao= new DaosEndereco(gerenciadorDeEntidades);
    }
    public testesEnEnderecos() {
    }
    
    @Test
    public void inserirEnderecos(){
    var entidade = new EntidadeEndereco();
    entidade.setId(null);
    entidade.setCidade("Cidade teste");
    entidade.setBairro("Bairo teste");
    entidade.setRua("Rua de teste ");
    entidade.setNumero("12");
    entidade.setComplemento("casa");
    entidade.setEstado("Sao paulo");
    entidade.setCep("15520-000");
    entidade.setIdCliente(12L);
    var resultado = enderecoDao.inserirEndereco(entidade);
    assertEquals(ResultadoIo.OK.class,resultado.getClass());
    }
    
}
