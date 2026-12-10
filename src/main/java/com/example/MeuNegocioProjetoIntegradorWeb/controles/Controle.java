/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.MeuNegocioProjetoIntegradorWeb.controles;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author ramon
 */

@Controller
public class Controle {

@GetMapping("/")
public String rotearParaRequisicoes(){
return "redirect:/requisicoes";
}

@GetMapping("/requisicoes")
public String requisicoes(){
return "requisicoes";
}

@GetMapping("/clientes")
public String clientes(){
return "clientes";
}

@GetMapping("/produtos")
public String produtos(){
return "produtos";
}
@GetMapping("/cadastro-de-clientes")
public String cadastroDeClientes(){
return "cadastrodeclientes";
}
@GetMapping("/cadastro-de-produtos")
public String cadastroDeProdutos(){
return "cadastrodeprodutos";
}
@GetMapping("/cadastro-de-requisicoes")
public String cadastroRequisicao(){
return "cadastroderequisicoes";
} 

@GetMapping("/ver-requisicao")
public String verRequisicao(){
return "visualizarrequisicao";
}
}
