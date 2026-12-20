import Combo from "./Combo.js"
import Service from "./Service.js"

class Paginas {

    constructor() {
        this.main = document.querySelector("main")
        this.conteudo = document.querySelector("#conteudo")
        this.elementoNav = document.querySelector("nav")
        this.elementoFooter = document.querySelector("footer")
        this.combo = new Combo()
        this.service = new Service()
    }


    //ESTRUTURA

    inicio() {
        this.conteudo.innerHTML = `
        <h2>Bem-vindo ao Sistema de Gerenciamento de Eventos</h2>
        <p>Este sistema permite gerenciar eventos, equipes, funcionários, ingressos, participantes e patrocinadores.</p>
        <p>Utilize o menu de navegação para acessar as diferentes funcionalidades do sistema.</p>
        `
    }

    nav() {

        this.elementoNav.innerHTML = `
        <button type="button" data-pagina="painelGestaoIngressos">Gestão de Ingressos</button>
           <button type="button" data-pagina="cadastros">Cadastrar</button>
            <button type="button" data-pagina="listar">Listar</button>
            <button type="button" data-pagina="procurar">Procurar</button>
            <button type="button" data-pagina="eventosPatrocinados">Eventos Patrocinados</button>
            <button type="button" data-pagina="transferirIngressos">Transferir Ingressos</button>
            <button type="button" data-pagina="usuarios">Usuários</button>
          
                    `
    }

    footer() {

        this.elementoFooter.innerHTML = `
            <p>EventoApp - Sistema de Gerenciamento de Eventos</p>
   
        `
    }


    //ACESSO AO SISTEMA

    acesso() {
        this.conteudo.innerHTML = `
        <h2>Acesso ao Sistema</h2>

        <form id="formLogin">
            <label for="email">E-mail</label>
            <input type="email" id="email" name="email" required>

            <label for="senha">Senha</label>
            <input type="password" id="senha" name="senha" required>

            <button type="submit">Entrar</button>
        </form>
    `
    }


    //NAVEGADOR

    cadastros() {

        this.conteudo.innerHTML = `
        <div id="botoesCadastro">
            <h2>Cadastros</h2>
           <button type="button" data-pagina="formEvento">Evento</button>
            <button type="button" data-pagina="formEquipe">Equipe</button>
            <button type="button" data-pagina="formFuncionario">Funcionário</button>
            <button type="button" data-pagina="formIngresso">Ingresso</button>
            <button type="button" data-pagina="formParticipante">Participante</button>
            <button type="button" data-pagina="formPatrocinador">Patrocinador</button>
    
                    </div>`
    }


    painelGestaoIngressos() {

        this.conteudo.innerHTML = `

        <h2>Gestão de Ingressos</h2>
        <form id="formGestaoIngressos">
            <select id="evento" name="evento" required>
                <option value="">Selecione um evento</option>
            </select>
            <button type="submit">Consultar</button>
        </form>
        <section>
            <h3>Resumo dos Ingressos</h3>
            <article>
                <h4>Total de Ingressos</h4>
                <p id="totalIngressos">0</p>
            </article>
            <article>
                <h4>Ingressos Vendidos</h4>
                <p id="ingressosVendidos">0</p>
            </article>
            <article>
                <h4>Ingressos Disponíveis</h4>
                <p id="ingressosDisponiveis">0</p>
            </article>
        </section>
        <section>
            <h3>Desempenho das Vendas</h3>
            <article>
                <h4>Percentual de Ingressos Vendidos</h4>
                <p id="percentualVendido">0%</p>
            </article>
            <article>
                <h4>Receita Arrecadada</h4>
                <p id="receitaArrecadada">R$ 0,00</p>
            </article>
        </section>
        <button type="button" data-pagina="voltar" data-destino="acesso">
            Voltar
        </button>

    `
    }


    listar() {

        this.conteudo.innerHTML = `
        <h2>Listar</h2>
        <form action="" method="GET">
        <select id="opcao" name="opcao" required>
            <option value="" disabled selected>Selecione</option>
            <option value="opcao1">Eventos</option>
            <option value="opcao2">Participantes</option>
            <option value="opcao3">Patrocinadores</option>
            <option value="opcao3">Ingressos</option>
            <option value="opcao3">Funcionários</option>
        </select>
        <button type="submit">Listar</button>
        </form>
        <table id="tabelaListagem">
            <thead>
                <tr>
                    <th>Nome</th>
                    <th>Descrição</th>
                    <th>Local</th>
                    <th>Capacidade</th>
                    <th>Data</th>
                </tr>
            </thead>
            <tbody>
                <!-- Dados da tabela serão preenchidos dinamicamente -->
            </tbody>
        </table>
          <button type="button" data-pagina="editar" data-destino="editar">Editar</button>
          <button type="button" data-pagina="excluir" data-destino="excluir">Excluir</button>
        `
    }

    procurar() {

        this.conteudo.innerHTML = `
        <h2>Procurar</h2>
        <form action="" method="GET">
        <select id="opcao" name="opcao" required>
            <option value="" disabled selected>Selecione</option>
                  <option value="opcao1">Eventos</option>
            <option value="opcao2">Participantes</option>
            <option value="opcao3">Patrocinadores</option>
            <option value="opcao4">Ingressos</option>
            <option value="opcao5">Funcionários</option>
        </select>
        <select id="opcao" name="opcao" required>
            <option value="" disabled selected>Selecione</option>
            <option value="opcao1">ID</option>
            <option value="opcao2">Nome</option>
            <option value="opcao3">Local</option>
            <option value="opcao4">CPF</option>
            <option value="opcao5">Empresa</option>
            <option value="opcao6">CNPJ</option>
            <option value="opcao7">Número</option>
        </select>
        <input type="text" name="variavel" placeholder="Digite sua pesquisa">
        <button type="submit">Listar</button>
        </form>
        <table id="tabelaListagem">
            <thead>
                <tr>
                    <th>Nome</th>
                    <th>Descrição</th>
                    <th>Local</th>
                    <th>Capacidade</th>
                    <th>Data</th>
                </tr>
            </thead>
            <tbody>
            </tbody>

        </table>
         <button type="button" data-pagina="editar" data-destino="editar">Editar</button>
          <button type="button" data-pagina="excluir" data-destino="excluir">Excluir</button>
        `
    }

    eventosPatrocinados() {

        this.conteudo.innerHTML = `
        <h2>Eventos Patrocinados</h2>
        <table id="tabelaListagem">
            <thead>
                <tr>
                    <th>Nome</th>
                    <th>Descrição</th>
                    <th>Local</th>
                    <th>Capacidade</th>
                    <th>Data</th>
                </tr>
            </thead>
            <tbody>
            </tbody>

        </table>
        <button type="button" data-pagina="formPatrocinarEvento" data-destino="formPatrocinarEvento">Patrocinar Evento</button>
        `
    }

    transferirIngressos() {

        this.conteudo.innerHTML = `
        <h2>Transferir Ingressos</h2>
        <form action="" method="GET">
        <input type="text" id="ingresso" name="ingresso" min="1" placeholder="Número do ingresso" required>
        <input type="text" id="destinatario" name="destinatario" placeholder="CPF do destinatário" required>
        <button type="submit">Transferir</button>
        </form>
        `
    }

    usuarios() {

        this.conteudo.innerHTML = `
        <h2>Usuários</h2>
        <form action="" method="GET">
        <select id="opcao" name="opcao" required>
            <option value="" disabled selected>Selecione</option>
                  <option value="opcao1">ID</option>
            <option value="opcao2">Nome</option>
            <option value="opcao3">Email</option>
        </select>
        <input type="text" name="variavel" placeholder="Digite sua pesquisa">
        <button type="submit">Listar</button>
        </form>
        <table id="tabelaListagem">
            <thead>
                <tr>
                    <th>Nome</th>
                    <th>Descrição</th>
                    <th>Local</th>
                    <th>Capacidade</th>
                    <th>Data</th>
                </tr>
            </thead>
            <tbody>
            </tbody>

        </table>
        <button type="button" data-pagina="formUsuario" data-destino="formUsuario">Cadastrar</button>
         <button type="button" data-pagina="editar" data-destino="editar">Editar</button>
          <button type="button" data-pagina="excluir" data-destino="excluir">Excluir</button>
        `
    }


    //FORMULARIOS CADASTRO

    formEquipe() {

        this.conteudo.innerHTML = `
        <h2>Cadastrar Equipe</h2>

        <form id="formCadastro">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome" maxlength="15" required>

            <label for="evento">Evento:</label>
            <select id="evento" name="evento_id">
                <option value="">Selecione um evento</option>
            </select>

            <button id="formEquipe" type="submit">Cadastrar</button>

        </form>
        <button type="button" data-pagina="voltar" data-destino="cadastros">Voltar</button>
        `
        this.combo.equipe()
        this.service.cadastrar("equipes")
    }

    formEvento() {

        this.conteudo.innerHTML = `
        <h2>Cadastrar Evento</h2>

        <form id="formCadastro">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome" maxlength="45" required>

            <label for="descricao">Descrição:</label>
            <textarea id="descricao" name="descricao" maxlength="255" required></textarea>

            <label for="local">Local:</label>
            <input type="text" id="local" name="local" maxlength="45" required>

            <label for="capacidade">Capacidade:</label>
            <input type="number" id="capacidade" name="capacidade" min="1" required>

            <label for="data">Data:</label>
            <input type="date" id="data" name="data" required>

            <button type="submit">Cadastrar</button>

        </form>

        <button type="button" data-pagina="voltar" data-destino="cadastros">Voltar</button>
    `
        this.service.cadastrar("eventos")

    }

    formFuncionario() {

        this.conteudo.innerHTML = `
        <h2>Cadastrar Funcionário</h2>

        <form id="formCadastro">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome" maxlength="45" required>

            <label for="email">E-mail:</label>
            <input type="email" id="email" name="email" maxlength="45" required>

            <label for="telefone">Telefone:</label>
            <input type="tel" id="telefone" name="telefone" maxlength="11" required>

            <label for="cpf">CPF:</label>
            <input type="text" id="cpf" name="cpf" maxlength="11" required>

            <label for="nascimento">Data de nascimento:</label>
            <input type="date" id="nascimento" name="nascimento" required>

            <label for="setor">Setor:</label>
            <input type="text" id="setor" name="setor" maxlength="10">

            <label for="equipe">Equipe:</label>


            <select id="equipe" name="equipe_id">
                <option value="">Selecione uma equipe</option>
            </select>

            <button id="formFuncionario" type="submit">Cadastrar</button>

        </form>
         <button type="button" data-pagina="voltar" data-destino="cadastros">Voltar</button>
        `

        this.combo.funcionario()
        this.service.cadastrar("funcionarios")
    }

    formIngresso() {

        this.conteudo.innerHTML = `
        <h2>Cadastrar Ingresso</h2>

        <form id="formCadastro">

            <label for="tipo">Tipo:</label>
            <input type="text" id="tipo" name="tipo" maxlength="10" required>

            <label for="valor">Valor:</label>
            <input type="number" id="valor" name="valor" min="0" step="0.01" required>

            <label for="disponibilidade">Disponibilidade:</label>
            <select id="disponibilidade" name="disponibilidade" required>
                <option value="">Selecione</option>
                <option value="SIM">SIM</option>
                <option value="NAO">NÃO</option>
            </select>

            <label for="numero">Número:</label>
            <input type="text" id="numero" name="numero" maxlength="5" required>

            <label for="participante">Participante:</label>
            <select id="participante" name="participante_id">
                <option value="">Selecione um participante</option>
            </select>

            <label for="evento">Evento:</label>
            <select id="evento" name="evento_id">
                <option value="">Selecione um evento</option>
            </select>

            <button id="formIngresso" type="submit">Cadastrar</button>

        </form>
         <button type="button" data-pagina="voltar" data-destino="cadastros">Voltar</button>
        `

        this.combo.ingresso()
        this.service.cadastrar("ingressos")
    }

    formParticipante() {

        this.conteudo.innerHTML = `
        <h2>Cadastrar Participante</h2>

        <form id="formCadastro">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome" maxlength="45" required>

            <label for="email">E-mail:</label>
            <input type="email" id="email" name="email" maxlength="45" required>

            <label for="telefone">Telefone:</label>
            <input type="tel" id="telefone" name="telefone" maxlength="11" required>

            <label for="cpf">CPF:</label>
            <input type="text" id="cpf" name="cpf" maxlength="11" required>

            <label for="nascimento">Data de nascimento:</label>
            <input type="date" id="nascimento" name="nascimento" required>

            <button id="formParticipante" type="submit">Cadastrar</button>

        </form>
         <button type="button" data-pagina="voltar" data-destino="cadastros">Voltar</button>
        `

        this.service.cadastrar("participantes")
    }

    formPatrocinador() {

        this.conteudo.innerHTML = `
        <h2>Cadastrar Patrocinador</h2>

        <form id="formCadastro">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome" maxlength="45" required>

            <label for="email">E-mail:</label>
            <input type="email" id="email" name="email" maxlength="45" required>

            <label for="telefone">Telefone:</label>
            <input type="tel" id="telefone" name="telefone" maxlength="11" required>

            <label for="cnpj">CNPJ:</label>
            <input type="text" id="cnpj" name="cnpj" maxlength="14" required>

            <label for="responsavel">Responsável:</label>
            <input type="text" id="responsavel" name="responsavel" maxlength="45" required>

            <button id="formPatrocinador" type="submit">Cadastrar</button>

        </form>
         <button type="button" data-pagina="voltar" data-destino="cadastros">Voltar</button>
        `

        this.service.cadastrar("patrocinadores")
    }

    formUsuario() {

        this.conteudo.innerHTML = `
        <h2>Cadastrar Usuário</h2>

        <form id="formCadastro">

            <label for="email">E-mail:</label>
            <input type="email" id="email" name="email" maxlength="45" required>

            <label for="senha">Senha:</label>
            <input type="password" id="senha" name="senha" maxlength="10" required>

            <label for="tipo">Tipo:</label>
            <select id="tipo" name="tipo" required>
                <option value="">Selecione o tipo</option>
                <option value="ADMINISTRADOR">Administrador</option>
                <option value="FUNCIONARIO">Funcionário</option>
            </select>

            <button id="formUsuario" type="submit">Cadastrar</button>

        </form>
         <button type="button" data-pagina="usuarios" data-destino="usuarios">Voltar</button>
        `

        this.service.cadastrar("usuarios")
    }

    formPatrocinarEvento() {

        this.conteudo.innerHTML = `
                <form id="formCadastro">
                <input type="text" placeholder="Nome do Evento">
                <input type="text" placeholder="CNPJ do patrocinador">
                <input type="text" placeholder="Valor do patrocínio">
                <button id="formPatrocinarEvento" type="submit">Patrocinar</button>
                </form>
                <button type="button" data-pagina="eventosPatrocinados" data-destino="eventosPatrocinados">Voltar</button>
        `

        this.combo.equipe()
        this.service.cadastrar("eventospatrocinados")

    }

    //FORMULARIO EDICAO
    
    formEquipeEditar(id) {

        this.conteudo.innerHTML = `
        <h2>Cadastrar Equipe</h2>

        <form id="formCadastro">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome" maxlength="15" required>

            <label for="evento">Evento:</label>
            <select id="evento" name="evento_id">
                <option value="">Selecione um evento</option>
            </select>

            <button id="formEquipe" type="submit">Cadastrar</button>

        </form>
        <button type="button" data-pagina="voltar" data-destino="cadastros">Voltar</button>
        `
        this.combo.equipe()
        this.service.editar("equipes")
    }
}

export default Paginas

