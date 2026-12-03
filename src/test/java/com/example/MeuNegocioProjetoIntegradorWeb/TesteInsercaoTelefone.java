/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb;

import com.example.MeuNegocioProjetoIntegradorWeb.bd.daos.DaosTelefone;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeTelefone;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.ResultadoIo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeAll;

/**
 *
 * @author ramon
 */
public class TesteInsercaoTelefone {
    private static GerenciadorDeEntidades gerenciadorDeEntidades;
    private static DaosTelefone telefoneDao;
    @BeforeAll
    public static void caregarClasses(){
    gerenciadorDeEntidades= GerenciadorDeEntidades.getInstancia();
    telefoneDao= new DaosTelefone(gerenciadorDeEntidades);
        
    }
    
    public TesteInsercaoTelefone() {
    }
    
    
    @Test
    public void selecionarTelefonesPorId(){
     var lista= telefoneDao.getTelefonesPorCliente(1L);
        assertFalse(lista.isEmpty());
    }
    @Test
    public void insertTelefone(){
    var entidade = new EntidadeTelefone();
    entidade.setId(null);
    entidade.setIdCliente(12L);
    entidade.setTelefone("12 12345-1234");
    var resultado = telefoneDao.salvarTelefone(entidade);
    assertEquals(ResultadoIo.OK.class,resultado.getClass());
    }
    
}
