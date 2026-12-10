package com.example.MeuNegocioProjetoIntegradorWeb;

import com.example.MeuNegocioProjetoIntegradorWeb.bd.daos.DaoEntidadeCliente;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.daos.DaosEndereco;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.daos.DaosEntidadeRequisicao;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.daos.DaosTelefone;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeCliente;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeEndereco;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeEstado;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeRequisicao;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.entidades.EntidadeTelefone;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.gerenciadorDeEntidades.GerenciadorDeEntidades;
import com.example.MeuNegocioProjetoIntegradorWeb.bd.resultados.EnunEstados;
import java.util.ArrayList;
import java.util.Arrays;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MeuNegocioProjetoIntegradorWebApplication {

	public static void main(String[] args) {
                
		SpringApplication.run(MeuNegocioProjetoIntegradorWebApplication.class, args);
              
                      
        }

}
