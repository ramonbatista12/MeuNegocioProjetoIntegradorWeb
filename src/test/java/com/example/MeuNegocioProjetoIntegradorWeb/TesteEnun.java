/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb;

import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.Par;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.EnunEstados;
import java.util.stream.Stream;
import net.bytebuddy.asm.Advice;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/**
 *
 * @author ramon
 */

public class TesteEnun {
 /*Valida se  a classe conseque obter os resultados coretos*/
@ParameterizedTest(name = "Teste para ids validos {index} ID {0} deve retornar {1}")
@MethodSource("idsValidos")
public void teste(Long id,String estado){
 var estadoEnun = EnunEstados.getEstado(id);
    assertEquals(estadoEnun.getDescricao(), estado);
}
/*Valida se  a classe lanca Runtime execption para valores invalidos espera-se que o argumento 1L falhe pois ele e um valor valido*/
@ParameterizedTest(name = "Teste de execoes")
@MethodSource("execoes")
public void testeExecoes(Long id){
 Assertions.assertThrows(RuntimeException.class, ()->EnunEstados.getEstado(id));
}


static Stream<Arguments> idsValidos(){
return Stream.of( Arguments.of(1L,"Cancelado"),
                  Arguments.of(2L,"Pendente"),
                  Arguments.of(3L,"Entreque"),
                  Arguments.of(4L,"Aprovado"));}

static Stream<Arguments> execoes(){
 return Stream.of(Arguments.of((Long)null),
                  Arguments.of(10L),
                  Arguments.of(11L),
                  Arguments.of(-1L),
                  Arguments.of(0L),
                  Arguments.of(1000L),
                  Arguments.of(1L));

}

}
