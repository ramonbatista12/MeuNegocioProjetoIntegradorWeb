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
                
		//SpringApplication.run(MeuNegocioProjetoIntegradorWebApplication.class, args);
                var gerencidorDeEntidades= GerenciadorDeEntidades.getInstancia();
                System.out.println("aqui esta os testes realizados em main asim como a etapa 6 pede \nteste em cliente dao \n---------//--------------------//----  ");
                
                var clienteDao = new DaoEntidadeCliente(gerencidorDeEntidades);
                var listaClientes=clienteDao.listaDeClientes();
                listaClientes.stream().forEach((cli)->{System.out.println("Cliente :"+cli.getNome()+" documento cpf :"+cli.getCnpj()+" cnpj "+cli.getCnpj());});
                var listaDeIds=listaClientes.stream().map((cli)->cli.getId()).toList();
                System.out.println("\n \n ------//------//---- \ntelefone e endereco para o primeiro cliente \n -----Telefone----\n");
                var telefoneDao= new DaosTelefone(gerencidorDeEntidades);
                var enderecoDao= new DaosEndereco(gerencidorDeEntidades);
                var streamsTelefones= telefoneDao.getTelefonesPorCliente(listaDeIds.getFirst()).stream();
                streamsTelefones.forEach((tel)->System.out.println("  Telefone :"+tel.getTelefone()));
                System.err.println("\n-----Endereco----\n");
                var enderecos = enderecoDao.getEnderecosPorCLiente(listaDeIds.getFirst());
                enderecos.stream().forEach((end)->{
                    System.out.println("Endereco : "+end.getNumero()+" numero "+end.getNumero()+
                                       "\nbairo "+end.getBairro()+
                                        " "+end.getEstado()+" "+end.getCidade()+" "+end.getCep());
                });
                
               System.out.println("-------inserido cliente------\n");
               var clienteNovo = new EntidadeCliente();
               clienteNovo.setNome("Novo teste insercao");
               clienteNovo.setCpf("111.111.111-11");
               clienteNovo.setCnpj("11.111.111/1234-12");
               
               System.out.println("--inserindo telefone--");
               var novoTelefone=new EntidadeTelefone();
               novoTelefone.setTelefone("11 12122-1212");
               var novoEndereco = new EntidadeEndereco();
               novoEndereco.setBairro("bairro teste");
               novoEndereco.setCep("15520-000");
               novoEndereco.setComplemento("casa");
               novoEndereco.setEstado("Sao Paulo");
               novoEndereco.setNumero("545");
               novoEndereco.setRua("Rua de teste ");
               novoEndereco.setCidade("Cidade nova");
               clienteDao.salvarCliente(clienteNovo,
                                        Arrays.asList(novoEndereco),
                                        Arrays.asList(novoTelefone)
                                        );
               listaClientes=clienteDao.listaDeClientes();
              System.out.println("--------//------//-----\n--listando requisicoes---"); 
              var daoRequisicao=  new DaosEntidadeRequisicao(gerencidorDeEntidades);
              var listaDeRequisicoes= daoRequisicao.listarTodasAsRequisicoes();
              listaDeRequisicoes.forEach((req)->System.out.println("Requisicao :"+req.getId()+
                                                                   "\nDescricao :"+req.getDescricao()+
                                                                    "\nobs: "+req.getObservacao()));
              System.out.println("\n-----Adicionando requisicao---------");
              
              var entidadeEstado= new EntidadeEstado();
              entidadeEstado.setDescricao(EnunEstados.Pendendte.getDescricao());
              entidadeEstado.setId(EnunEstados.Pendendte.getId().longValue());
              var requisicao= new EntidadeRequisicao();
              
              requisicao.setCliente(listaClientes.getLast());
              requisicao.setDescricao("teste de requisicao");
              requisicao.setEstado(entidadeEstado);
              requisicao.setObservacao("teste de requisicoes");
                      
        }

}
