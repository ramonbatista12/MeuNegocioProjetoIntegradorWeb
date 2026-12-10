class Endereco{
    rua;
    numero;
    bairro;
    cidade;
    estado;
    cep;
    complemento;
}

class Telefone{
    numero;
}

let enderecos = [];
let telefones = [];

function abrirModalEndereco(){
    const dialog = document.getElementById('dialogo_endereco');
    dialog.showModal();
}

function fecharModalEndereco(){
    const dialog = document.getElementById('dialogo_endereco');
    document.getElementById('rua').value = '';
    document.getElementById('numero').value = '';
    document.getElementById('bairro').value = '';
    document.getElementById('cidade').value = '';
    document.getElementById('estado').value = '';
    document.getElementById('cep').value = '';
    document.getElementById('complemento').value = '';
    dialog.close();
}

function abrirModalTelefone(){
    const dialog = document.getElementById('dialogo_telefone');
    dialog.showModal();
}

function fecharModalTelefone(){
    const dialog = document.getElementById('dialogo_telefone');
    dialog.close();
    document.getElementById('telefone').value = '';
}

function abrirModalDadosDoCliente(){
    const dialog = document.getElementById('dialogo_dados_cliente');
    dialog.showModal();
}

function fecharModalDadosDoCliente(){
    const dialog = document.getElementById('dialogo_dados_cliente');
    dialog.close();
    document.getElementById('nome').value = '';
    document.getElementById('cpf').value = '';
    document.getElementById('cnpj').value = '';
}

function salvarEndereco(){
  let endereco = new Endereco();
  endereco.rua = document.getElementById('rua').value;
  endereco.numero = document.getElementById('numero').value;
  endereco.bairro = document.getElementById('bairro').value;
  endereco.cidade = document.getElementById('cidade').value;
  endereco.estado = document.getElementById('estado').value;
  endereco.cep = document.getElementById('cep').value;
  endereco.complemento = document.getElementById('complemento').value;
  enderecos.push(endereco);
  atualizarEnderecos();
  fecharModalEndereco();
 
}


function atualizarEnderecos(){
  let listaEnderecos = document.getElementById('lista_enderecos');
  listaEnderecos.innerHTML = '';
  if(enderecos.length == 0){
    let li = document.createElement('li');
    li.classList.add('list-group-item');
    li.style.backgroundColor = '#f3f3fa';
    let avisoListaVasia= document.createElement('p');
    avisoListaVasia.textContent = 'Nenhum endereço cadastrado';
    avisoListaVasia.style.fontSize = '12px';
    avisoListaVasia.style.color = 'gray';
    li.appendChild(avisoListaVasia);
    listaEnderecos.appendChild(li);
    return;
  }
  for (const endereco of enderecos) {
    let li = document.createElement('li');
    li.classList.add('list-group-item');
    li.style.backgroundColor = '#f3f3fa';
    let row = document.createElement('div');
    row.classList.add('row');
    linhaRua(endereco,row);
    linhaBairo(endereco,row);
    li.appendChild(row);
    listaEnderecos.appendChild(li);
}
}

function linhaRua(endereco,linha){
    const colunaRua= document.createElement('div');
    colunaRua.classList.add('col-9');
    const colunaBotoes = document.createElement('div');
    colunaBotoes.classList.add('col-3');
    const botaoEditar = document.createElement('img');
    botaoEditar.src = '/imagens/ic_editar.svg';
    botaoEditar.style.width = '20px';
    botaoEditar.style.height = '20px';
    const botaoExcluir = document.createElement('img');
    botaoExcluir.src = '/imagens/ic_delete.svg';
    botaoExcluir.style.width = '20px';
    botaoExcluir.style.height = '20px';
    colunaBotoes.appendChild(botaoEditar);
    colunaBotoes.appendChild(botaoExcluir);
    const paragrafoRua = document.createElement('p');
    paragrafoRua.textContent = endereco.rua+' N:'+endereco.numero;
    paragrafoRua.style.fontSize = '12px';
    colunaRua.appendChild(paragrafoRua);
    linha.appendChild(colunaRua);
    linha.appendChild(colunaBotoes);

}

function linhaBairo(endereco,linha){
    const colunaBairro= document.createElement('div');
    colunaBairro.classList.add('col-9');
    const bairo=document.createElement('p');
    bairo.textContent ='Bairo:'+ endereco.bairro+"-"+endereco.cep+"-"+endereco.cidade+"-"+endereco.estado;
    bairo.style.fontSize = '12px';
    colunaBairro.appendChild(bairo);
    linha.appendChild(colunaBairro); 
}
function salvarTelefone(){
  let telefone = new Telefone();
  telefone.numero = document.getElementById('telefone').value;
  telefones.push(telefone);
  atualizarTelefones();
  fecharModalTelefone();}

 function atualizarTelefones(){
  let listaTelefones = document.getElementById('lista_telefones');
  listaTelefones.innerHTML = '';
  if(telefones.length == 0){
    let li = document.createElement('li');
    li.classList.add('list-group-item');
    li.style.backgroundColor = '#f3f3fa';
    let avisoListaVasia= document.createElement('p');
    avisoListaVasia.textContent = 'Nenhum telefone cadastrado';
    avisoListaVasia.style.fontSize = '12px';
    avisoListaVasia.style.color = 'gray';
    li.appendChild(avisoListaVasia);
    listaTelefones.appendChild(li);
    return;
  }
  for (const telefone of telefones) {
    let li = document.createElement('li');
    li.classList.add('list-group-item');
    li.style.backgroundColor = '#f3f3fa';
    let row = document.createElement('div');
    row.classList.add('row');
    linhaTelefone(telefone,row);
    li.appendChild(row);
    listaTelefones
    listaTelefones.appendChild(li);
}
function linhaTelefone(telefone,linha){
    const colunaTelefone= document.createElement('div');
    colunaTelefone.classList.add('col-9');
    const colunaBotoes = document.createElement('div');
    colunaBotoes.classList.add('col-3');
    const botaoEditar = document.createElement('img');
    botaoEditar.src = '/imagens/ic_editar.svg';
    botaoEditar.style.width = '20px';
    botaoEditar.style.height = '20px';
    const botaoExcluir = document.createElement('img');
    botaoExcluir.src = '/imagens/ic_delete.svg';
    botaoExcluir.style.width = '20px';
    botaoExcluir.style.height = '20px';
    colunaBotoes.appendChild(botaoEditar);
    colunaBotoes.appendChild(botaoExcluir);
    const paragrafoTelefone = document.createElement('p');
    paragrafoTelefone.textContent = telefone.numero;
    paragrafoTelefone.style.fontSize = '12px';
    colunaTelefone.appendChild(paragrafoTelefone);
    linha.appendChild(colunaTelefone);
    linha.appendChild(colunaBotoes);
}
}
atualizarEnderecos();
atualizarTelefones();