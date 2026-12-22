import Combo from "./Combo.js"
import Service from "./Service.js"
import Req from "./Req.js"
import Mensagem from "./Mensagem.js"

class Paginas {

    constructor() {
        this.main = document.querySelector("main")
        this.conteudo = document.querySelector("#conteudo")
        this.elementoNav = document.querySelector("nav")
        this.elementoFooter = document.querySelector("footer")
        this.combo = new Combo()
        this.service = new Service()
        this.req = new Req()
    }


    //ESTRUTURA

 inicio() {
    this.conteudo.innerHTML = `
        <h2>Bem-vindo ao Sistema de Gerenciamento de Eventos</h2>
        <p>Este sistema permite gerenciar eventos, equipes, funcionários, ingressos, participantes e patrocinadores.</p>
        <p>Utilize o menu de navegação para acessar as diferentes funcionalidades do sistema.</p>
    `

    Mensagem.mensagem(
        `Você está logado como: ${this.usuario.tipo} e pode ter funcionalidades limitadas.`
    )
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
          <button data-pagina="sair">Sair</button>
                    `
    }

    footer() {

        this.elementoFooter.innerHTML = `
            <p>EventoApp - Sistema de Gerenciamento de Eventos</p>
   
        `
    }


    //ACESSO AO SISTEMA

    acesso(onLogin) {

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

        const form = document.querySelector("#formLogin")

        form.addEventListener("submit", async (event) => {

            event.preventDefault()

            const email = document.getElementById("email").value
            const senha = document.getElementById("senha").value

            try {

                await onLogin(email, senha)

            } catch (erro) {

                console.error(erro)
                Mensagem.erro("Não foi possível realizar o login.")

            }

        })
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
    `

        this.combo.equipe()

        const form = document.querySelector("#formGestaoIngressos")

        const evento = document.querySelector("#evento")

        form.addEventListener("submit", async (e) => {

            e.preventDefault()

            const eventoId = evento.value

            const resposta = await fetch(`http://localhost:8080/gestao/ingressos/${eventoId}`)

            if (!resposta.ok) {
                throw new Error("Erro ao consultar gestão de ingressos")
            }

            const dados = await resposta.json()

            document.querySelector("#totalIngressos").textContent =
                dados.totalIngressos

            document.querySelector("#ingressosVendidos").textContent =
                dados.ingressosVendidos

            document.querySelector("#ingressosDisponiveis").textContent =
                dados.ingressosDisponiveis

            document.querySelector("#percentualVendido").textContent =
                dados.percentualVendido.toFixed(2) + "%"

            document.querySelector("#receitaArrecadada").textContent =
                dados.valorArrecadado.toLocaleString("pt-BR", {
                    style: "currency",
                    currency: "BRL"
                })

        })

    }

    async listar() {

        this.conteudo.innerHTML = `
        <h2>Listar</h2>

        <form id="formListar">

            <select id="opcao" name="opcao" required>
                <option value="" disabled selected>Selecione</option>
                <option value="eventos">Eventos</option>
                <option value="participantes">Participantes</option>
                <option value="patrocinadores">Patrocinadores</option>
                <option value="ingressos">Ingressos</option>
                <option value="funcionarios">Funcionários</option>
            </select>

            <button type="submit">Listar</button>

        </form>

        <table id="tabelaListagem">

            <thead></thead>

            <tbody></tbody>

        </table>

        <button type="button" data-pagina="editar">
            Editar
        </button>

        <button type="button" data-destino="excluir">
            Excluir
        </button>
    `

        const form = document.getElementById("formListar")

        form.addEventListener("submit", async (event) => {

            event.preventDefault()

            const dados = Object.fromEntries(new FormData(form))

            const opcao = dados.opcao

            this.tabelaSelecionada = opcao
            this.idSelecionado = null

            let lista

            try {

                lista = await this.req.buscarTodos(opcao)

            } catch (erro) {

                console.error(erro)

                Mensagem.erro("Não foi possível buscar os registros.")

                return
            }

            const tabela = document.getElementById("tabelaListagem")
            const thead = tabela.querySelector("thead")
            const tbody = tabela.querySelector("tbody")

            thead.innerHTML = ""
            tbody.innerHTML = ""

            switch (opcao) {

                case "eventos": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Descrição</th>
                        <th>Local</th>
                        <th>Capacidade</th>
                        <th>Data do Evento</th>
                    </tr>
                `

                    lista.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.nome}</td>
                            <td>${element.descricao}</td>
                            <td>${element.local}</td>
                            <td>${element.capacidade}</td>
                            <td>${element.data ? element.data.split("-").reverse().join("/") : ""}</td>
                        </tr>
                    `

                    })

                    break
                }

                case "participantes": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Email</th>
                        <th>Telefone</th>
                        <th>CPF</th>
                        <th>Nascimento</th>
                    </tr>
                `

                    lista.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.nome}</td>
                            <td>${element.email}</td>
                            <td>${element.telefone}</td>
                            <td>${element.cpf}</td>
                            <td>${element.nascimento ? element.nascimento.split("-").reverse().join("/") : ""}</td>
                        </tr>
                    `

                    })

                    break
                }

                case "patrocinadores": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Email</th>
                        <th>Telefone</th>
                        <th>CNPJ</th>
                        <th>Responsável</th>
                    </tr>
                `

                    lista.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.nome}</td>
                            <td>${element.email}</td>
                            <td>${element.telefone}</td>
                            <td>${element.cnpj}</td>
                            <td>${element.responsavel}</td>
                        </tr>
                    `

                    })

                    break
                }

                case "ingressos": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Tipo</th>
                        <th>Valor</th>
                        <th>Disponibilidade</th>
                        <th>Número</th>
                        <th>Participante</th>
                        <th>Evento</th>
                    </tr>
                `

                    lista.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.tipo}</td>
                            <td>${element.valor}</td>
                            <td>${element.disponibilidade}</td>
                            <td>${element.numero}</td>
                            <td>${element.participante_nome}</td>
                            <td>${element.evento_nome}</td>
                        </tr>
                    `

                    })

                    break
                }

                case "funcionarios": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Email</th>
                        <th>Telefone</th>
                        <th>CPF</th>
                        <th>Nascimento</th>
                        <th>Setor</th>
                        <th>Equipe</th>
                    </tr>
                `

                    lista.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.nome}</td>
                            <td>${element.email}</td>
                            <td>${element.telefone}</td>
                            <td>${element.cpf}</td>
                            <td>${element.nascimento ? element.nascimento.split("-").reverse().join("/") : ""}</td>
                            <td>${element.setor}</td>
                            <td>${element.equipe_nome}</td>
                        </tr>
                    `

                    })

                    break
                }

            }

        })

        // SELEÇÃO DA LINHA

        const tbody = document.querySelector("#tabelaListagem tbody")

        this.idSelecionado = null

        tbody.addEventListener("click", (event) => {

            const linha = event.target.closest("tr")

            if (!linha) return

            if (linha.classList.contains("selecionada")) {

                linha.classList.remove("selecionada")
                this.idSelecionado = null

            } else {

                tbody.querySelectorAll("tr").forEach(tr => {
                    tr.classList.remove("selecionada")
                })

                linha.classList.add("selecionada")
                this.idSelecionado = linha.dataset.id

            }

            console.log("ID selecionado:", this.idSelecionado)

        })




        // BOTÃO EXCLUIR

        const botaoExcluir = document.querySelector('[data-destino="excluir"]')
        botaoExcluir.disabled = this.usuario?.tipo?.trim().toUpperCase() !== "GERENTE"
        botaoExcluir.addEventListener("click", () => {

            if (!this.tabelaSelecionada) {
                Mensagem.erro("Selecione algum registro para excluir!")
                return
            }

            if (!this.idSelecionado) {
                Mensagem.erro("Selecione algum registro para excluir!")
                return
            }

            this.excluir(this.tabelaSelecionada, () => this.listar())

        })

    }

    async procurar() {

        this.conteudo.innerHTML = `
        <h2>Procurar</h2>

        <form action="" method="GET" id="formProcurar">

            <select id="entidade" name="entidade" required>
                <option value="" disabled selected>Selecione a entidade</option>
                <option value="eventos">Eventos</option>
                <option value="participantes">Participantes</option>
                <option value="patrocinadores">Patrocinadores</option>
                <option value="ingressos">Ingressos</option>
                <option value="funcionarios">Funcionários</option>
            </select>

            <select id="campo" name="campo" required>
                <option value="" disabled selected>Selecione o campo</option>
                <option value="id">ID</option>
                <option value="local">Local</option>
                <option value="cpf">CPF</option>
                <option value="cnpj">CNPJ</option>
            </select>

            <input type="text" id="variavel" name="variavel"
                   placeholder="Digite sua pesquisa" required>

            <button type="submit">Procurar</button>

        </form>

        <table id="tabelaListagem">
            <thead></thead>
            <tbody></tbody>
        </table>

        <button type="button" data-pagina="editar">
            Editar
        </button>

        <button type="button" data-destino="excluir">
            Excluir
        </button>
    `

        const campos = {
            eventos: ["id", "local"],
            participantes: ["id", "cpf"],
            funcionarios: ["id", "cpf"],
            patrocinadores: ["id", "cnpj"],
            ingressos: ["id", "numero"]
        }

        let lista
        const entidade = document.getElementById("entidade")
        const campo = document.getElementById("campo")
        const variavel = document.getElementById("variavel")

        entidade.addEventListener("change", () => {

            campo.innerHTML = `
            <option value="" disabled selected>Selecione o campo</option>
        `

            campos[entidade.value].forEach(element => {

                campo.innerHTML += `
                <option value="${element}">${element.toUpperCase()}</option>
            `

            })

        })

        const form = document.getElementById("formProcurar")

        form.addEventListener("submit", async (event) => {

            event.preventDefault()

            const entidadeSel = entidade.value
            const campoSel = campo.value
            const valorPesq = variavel.value

            try {

                lista = await this.req.buscarPorCampo(
                    entidadeSel,
                    campoSel,
                    valorPesq
                )

            } catch (erro) {

                console.error(erro)

                Mensagem.erro("Não foi possível realizar a pesquisa.")

                return
            }

            const tabela = document.getElementById("tabelaListagem")
            const thead = tabela.querySelector("thead")
            const tbody = tabela.querySelector("tbody")

            thead.innerHTML = ""
            tbody.innerHTML = ""

            const dados = Array.isArray(lista) ? lista : [lista]

            switch (entidadeSel) {

                case "eventos": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Descrição</th>
                        <th>Local</th>
                        <th>Capacidade</th>
                        <th>Data do Evento</th>
                    </tr>
                `

                    dados.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.nome}</td>
                            <td>${element.descricao}</td>
                            <td>${element.local}</td>
                            <td>${element.capacidade}</td>
                            <td>${element.data ? element.data.split("-").reverse().join("/") : ""}</td>
                        </tr>
                    `

                    })

                    break
                }

                case "participantes": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Email</th>
                        <th>Telefone</th>
                        <th>CPF</th>
                        <th>Nascimento</th>
                    </tr>
                `

                    dados.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.nome}</td>
                            <td>${element.email}</td>
                            <td>${element.telefone}</td>
                            <td>${element.cpf}</td>
                            <td>${element.nascimento ? element.nascimento.split("-").reverse().join("/") : ""}</td>
                        </tr>
                    `

                    })

                    break
                }

                case "patrocinadores": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Email</th>
                        <th>Telefone</th>
                        <th>CNPJ</th>
                        <th>Responsável</th>
                    </tr>
                `

                    dados.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.nome}</td>
                            <td>${element.email}</td>
                            <td>${element.telefone}</td>
                            <td>${element.cnpj}</td>
                            <td>${element.responsavel}</td>
                        </tr>
                    `

                    })

                    break
                }

                case "ingressos": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Tipo</th>
                        <th>Valor</th>
                        <th>Disponibilidade</th>
                        <th>Número</th>
                        <th>Participante</th>
                        <th>Evento</th>
                    </tr>
                `

                    dados.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.tipo}</td>
                            <td>${element.valor}</td>
                            <td>${element.disponibilidade}</td>
                            <td>${element.numero}</td>
                            <td>${element.participante_nome}</td>
                            <td>${element.evento_nome}</td>
                        </tr>
                    `

                    })

                    break
                }

                case "funcionarios": {

                    thead.innerHTML = `
                    <tr>
                        <th>ID</th>
                        <th>Nome</th>
                        <th>Email</th>
                        <th>Telefone</th>
                        <th>CPF</th>
                        <th>Nascimento</th>
                        <th>Setor</th>
                        <th>Equipe</th>
                    </tr>
                `

                    dados.forEach(element => {

                        tbody.innerHTML += `
                        <tr data-id="${element.id}">
                            <td>${element.id}</td>
                            <td>${element.nome}</td>
                            <td>${element.email}</td>
                            <td>${element.telefone}</td>
                            <td>${element.cpf}</td>
                            <td>${element.nascimento ? element.nascimento.split("-").reverse().join("/") : ""}</td>
                            <td>${element.setor}</td>
                            <td>${element.equipe_nome}</td>
                        </tr>
                    `

                    })

                    break
                }

            }

        })


        // SELEÇÃO DA LINHA

        const tbody = document.querySelector("#tabelaListagem tbody")

        this.idSelecionado = null

        tbody.addEventListener("click", (event) => {

            const linha = event.target.closest("tr")

            if (!linha) return

            if (linha.classList.contains("selecionada")) {

                linha.classList.remove("selecionada")
                this.idSelecionado = null

            } else {

                tbody.querySelectorAll("tr").forEach(tr => {
                    tr.classList.remove("selecionada")
                })

                linha.classList.add("selecionada")
                this.idSelecionado = linha.dataset.id

            }

            console.log("ID selecionado:", this.idSelecionado)

        })


        // BOTÃO EXCLUIR

        const botaoExcluir = document.querySelector('[data-destino="excluir"]')
         botaoExcluir.disabled = this.usuario?.tipo?.trim().toUpperCase() !== "GERENTE"
        botaoExcluir.addEventListener("click", () => {

            if (!this.tabelaSelecionada) {
                Mensagem.validacao("Selecione algum registro para excluir!")
                return
            }

            if (!this.idSelecionado) {
                Mensagem.validacao("Selecione algum registro para excluir!")
                return
            }

            this.excluir(this.tabelaSelecionada, () => this.procurar())

        })

    }

    async eventosPatrocinados() {

        this.conteudo.innerHTML = `
        <h2>Eventos Patrocinados</h2>

        <table id="tabelaListagem">
            <thead></thead>
            <tbody></tbody>
        </table>

        <button type="button" data-pagina="formPatrocinarEvento" data-destino="formPatrocinarEvento">
            Patrocinar Evento
        </button>

        <button type="button" data-pagina="editar" data-destino="editar">
            Editar
        </button>

        <button type="button" data-destino="excluir">
            Excluir
        </button>
    `

        const tabela = this.conteudo.querySelector("#tabelaListagem")
        const thead = tabela.querySelector("thead")
        const tbody = tabela.querySelector("tbody")

        this.tabelaSelecionada = "eventos_patrocinadores"
        this.idSelecionado = null

        let lista

        try {

            lista = await this.req.buscarTodos("eventos_patrocinadores")

        } catch (erro) {

            console.error("Erro ao buscar eventos patrocinados:", erro)

            Mensagem.erro("Não foi possível carregar os eventos patrocinados.")

            return

        }

        const dados = Array.isArray(lista) ? lista : (lista ? [lista] : [])

        if (dados.length === 0) {

            Mensagem.validacao("Nenhum evento patrocinado encontrado.")
            return

        }

        thead.innerHTML = `
        <tr>
            <th>ID</th>
            <th>Evento</th>
            <th>Patrocinador</th>
            <th>CNPJ</th>
            <th>Valor</th>
        </tr>
    `

        dados.forEach(element => {

            tbody.innerHTML += `
            <tr data-id="${element.id}">
                <td>${element.id}</td>
                <td>${element.evento_nome}</td>
                <td>${element.patrocinador_nome}</td>
                <td>${element.patrocinador_cnpj}</td>
                <td>${element.valor}</td>
            </tr>
        `

        })

        // SELECIONAR LINHA
        tbody.addEventListener("click", (event) => {

            const linha = event.target.closest("tr")

            if (!linha) return

            if (linha.classList.contains("selecionada")) {

                linha.classList.remove("selecionada")
                this.idSelecionado = null

            } else {

                tbody.querySelectorAll("tr").forEach(tr => {
                    tr.classList.remove("selecionada")
                })

                linha.classList.add("selecionada")
                this.idSelecionado = linha.dataset.id

            }

            console.log("ID selecionado:", this.idSelecionado)

        })

        // BOTÃO EXCLUIR
        const botaoExcluir = this.conteudo.querySelector('[data-destino="excluir"]')
         botaoExcluir.disabled = this.usuario?.tipo?.trim().toUpperCase() !== "GERENTE"
        botaoExcluir.addEventListener("click", () => {

            if (!this.idSelecionado) {

                Mensagem.validacao("Selecione um evento patrocinado antes de excluir!")

                return

            }

            this.excluir(
                this.tabelaSelecionada,
                () => this.eventosPatrocinados()
            )

        })

    }

    transferirIngressos() {

        this.conteudo.innerHTML = `
        <h2>Transferir Ingressos</h2>

        <form id="formEditar">

            <input type="number" name="id_ingresso"
                   placeholder="ID do Ingresso" required>

            <input type="text" name="participante_cpf"
                   placeholder="CPF do participante" required>

            <button type="submit">Transferir</button>

        </form>
    `

        const formulario = this.conteudo.querySelector("#formEditar")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))
            const id = dados.id_ingresso

            try {

                await this.service.editar(dados, id, "ingressos")

                formulario.reset()

                Mensagem.ok("Ingresso transferido com sucesso!")

            } catch (erro) {

                console.error("Erro ao transferir ingresso:", erro)

                Mensagem.erro("Não foi possível transferir o ingresso.")

            }

        })

    }

    async usuarios() {

        this.conteudo.innerHTML = `
        <h2>Usuários</h2>

        <form id="formUsuarios">

            <select id="campo" name="campo" required>
                <option value="" disabled selected>Selecione</option>
                <option value="id">ID</option>
                <option value="email">Email</option>
            </select>

            <input type="text" name="variavel"
                   placeholder="Digite sua pesquisa" required>

            <button type="submit">Listar</button>

        </form>

        <table id="tabelaListagem">

            <thead>
                <tr>
                    <th>ID</th>
                    <th>Email</th>
                    <th>Tipo</th>
                </tr>
            </thead>

            <tbody></tbody>

        </table>

        <button type="button" data-pagina="formUsuario" data-destino="formUsuario">
            Cadastrar
        </button>

        <button type="button" data-pagina="editar" data-destino="editar">
            Editar
        </button>

        <button type="button" data-destino="excluir">
            Excluir
        </button>
    `

        const form = this.conteudo.querySelector("#formUsuarios")
        const tabela = this.conteudo.querySelector("#tabelaListagem")
        const tbody = tabela.querySelector("tbody")

        this.tabelaSelecionada = "usuarios"
        this.idSelecionado = null

        // PESQUISAR USUÁRIOS
        form.addEventListener("submit", async (event) => {

            event.preventDefault()

            const dados = Object.fromEntries(new FormData(form))

            let lista

            this.idSelecionado = null

            try {

                lista = await this.req.buscarPorCampo(
                    "usuarios",
                    dados.campo,
                    dados.variavel
                )

            } catch (erro) {

                console.error("Erro na consulta:", erro)
                Mensagem.erro("Não foi possível realizar a pesquisa.")
                return

            }

            tbody.innerHTML = ""

            const usuarios = Array.isArray(lista) ? lista : (lista ? [lista] : [])

            if (usuarios.length === 0) {
                Mensagem.validacao("Nenhum usuário encontrado.")
                return
            }

            usuarios.forEach(element => {

                tbody.innerHTML += `
                <tr data-id="${element.id}">
                    <td>${element.id}</td>
                    <td>${element.email}</td>
                    <td>${element.tipo}</td>
                </tr>
            `

            })

        })

        // SELECIONAR LINHA
        tbody.addEventListener("click", (event) => {

            const linha = event.target.closest("tr")

            if (!linha) return

            if (linha.classList.contains("selecionada")) {

                linha.classList.remove("selecionada")
                this.idSelecionado = null

            } else {

                tbody.querySelectorAll("tr").forEach(tr => {
                    tr.classList.remove("selecionada")
                })

                linha.classList.add("selecionada")
                this.idSelecionado = linha.dataset.id

            }

            console.log("ID selecionado:", this.idSelecionado)

        })

        // BOTÃO EDITAR
        const botaoEditar = this.conteudo.querySelector('[data-destino="editar"]')

        botaoEditar.addEventListener("click", () => {

            if (!this.idSelecionado) {
                Mensagem.validacao("Selecione um usuário antes de editar!")
                return
            }

            console.log("Editar registro:", this.idSelecionado)

        })

        // BOTÃO EXCLUIR
        const botaoExcluir = this.conteudo.querySelector('[data-destino="excluir"]')
         botaoExcluir.disabled = this.usuario?.tipo?.trim().toUpperCase() !== "GERENTE"
        botaoExcluir.addEventListener("click", () => {

            if (!this.idSelecionado) {
                Mensagem.validacao("Selecione um usuário antes de excluir!")
                return
            }

            this.excluir(this.tabelaSelecionada, () => this.usuarios())

        })

    }

    async excluir(tabelaExcluir, atualizarPagina) {

        if (!this.idSelecionado) {
            Mensagem.validacao("Selecione um registro para excluir.")
            return
        }

        const confirmar = await Mensagem.simNao(
            `Deseja realmente excluir o registro ${this.idSelecionado}?`
        )

        if (!confirmar) {
            return
        }

        try {

            await this.service.excluir(tabelaExcluir, this.idSelecionado)

            this.idSelecionado = null

            Mensagem.ok("Registro excluído com sucesso!")

            // atualiza a página de origianl
            await atualizarPagina()

        } catch (erro) {

            console.error("Erro ao excluir:", erro)
            Mensagem.erro("Não foi possível excluir o registro.")

        }

    }

    editar() {

        if (!this.tabelaSelecionada) {
            Mensagem.validacao("Selecione uma tabela!")
            return
        }

        if (!this.idSelecionado) {
            Mensagem.validacao("Selecione um registro!")
            return
        }

        const formularios = {
            eventos: "formEventoEditar",
            participantes: "formParticipanteEditar",
            patrocinadores: "formPatrocinadorEditar",
            ingressos: "formIngressoEditar",
            funcionarios: "formFuncionarioEditar",
            usuarios: "formUsuarioEditar"
        }

        const metodo = formularios[this.tabelaSelecionada]

        if (!metodo) {
            Mensagem.erro("Formulário não encontrado.")
            return
        }
        this[metodo](this.idSelecionado)
    }


    //FORMULARIOS CADASTRO

    async formEquipe() {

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

        <button type="button" data-pagina="voltar" data-destino="cadastros">
            Voltar
        </button>
    `

        this.combo.equipe()

        const formulario = this.conteudo.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.cadastrar(dados, "equipes")

                Mensagem.ok("Equipe cadastrada com sucesso!")

                formulario.reset()

            } catch (erro) {

                console.error("Erro ao cadastrar:", erro)
                Mensagem.erro("Não foi possível cadastrar a equipe.")

            }

        })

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
        const formulario = this.conteudo.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()
            const dados = Object.fromEntries(new FormData(formulario))
            try {

                await this.service.cadastrar(dados, "eventos")

                Mensagem.ok("Evento cadastrado com sucesso!")

                formulario.reset()

            } catch (erro) {

                console.error("Erro ao cadastrar:", erro)
                Mensagem.erro("Não foi possível cadastrar o evento.")

            }

        })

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

        const formulario = this.conteudo.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()
            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.cadastrar(dados, "funcionarios")

                Mensagem.ok("Funcinário cadastrado com sucesso!")

                formulario.reset()

            } catch (erro) {

                console.error("Erro ao cadastrar:", erro)
                Mensagem.erro("Não foi possível cadastrar o funcionário.")

            }

        })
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

        const formulario = this.conteudo.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()
            const dados = Object.fromEntries(new FormData(formulario))
            try {

                await this.service.cadastrar(dados, "ingressos")

                Mensagem.ok("Ingresso cadastrado com sucesso!")

                formulario.reset()

            } catch (erro) {

                console.error("Erro ao cadastrar:", erro)
                Mensagem.erro("Não foi possível cadastrar o ingresso.")

            }

        })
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

        const formulario = this.conteudo.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()
            const dados = Object.fromEntries(new FormData(formulario))
            try {

                await this.service.cadastrar(dados, "participantes")

                Mensagem.ok("Participante cadastrado com sucesso!")

                formulario.reset()

            } catch (erro) {

                console.error("Erro ao cadastrar:", erro)
                Mensagem.erro("Não foi possível cadastrar o participante.")

            }

        })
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

        const formulario = this.conteudo.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()
            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.cadastrar(dados, "patrocinadores")

                Mensagem.ok("Patrocinador cadastrado com sucesso!")

                formulario.reset()

            } catch (erro) {

                console.error("Erro ao cadastrar:", erro)
                Mensagem.erro("Não foi possível cadastrar o patrocinador.")

            }

        })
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

        const formulario = this.conteudo.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()
            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.cadastrar(dados, "usuarios")

                Mensagem.ok("Usuário cadastrado com sucesso!")

                formulario.reset()

            } catch (erro) {

                console.error("Erro ao cadastrar:", erro)
                Mensagem.erro("Não foi possível cadastrar o usuário.")

            }

        })
    }

    formPatrocinarEvento() {

        this.conteudo.innerHTML = `
        <h2>Patrocinar Evento</h2>

        <form id="formCadastro">

            <input type="number" name="evento_id"
                   placeholder="ID do Evento" required>

            <input type="text" name="patrocinador_cnpj"
                   placeholder="CNPJ do patrocinador" required>

            <input type="number" step="0.01" name="valor"
                   placeholder="Valor do patrocínio" required>

            <button type="submit">Patrocinar</button>

        </form>

        <button type="button" data-pagina="eventosPatrocinados"
                data-destino="eventosPatrocinados">
            Voltar
        </button>
    `

        const formulario = this.conteudo.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.cadastrar(dados, "eventos_patrocinadores")

                formulario.reset()

                Mensagem.ok("Evento patrocinado com sucesso.")

            } catch (erro) {

                console.error("Erro ao patrocinar evento:", erro)

                Mensagem.erro("Não foi possível patrocinar esse evento.")

            }

        })

    }



    //FORMULARIO EDITAR

    async formEquipeEditar(id) {

        let equipe

        try {
            equipe = await this.req.buscarId(id, "equipes")
        } catch (erro) {
            console.error(erro)
            Mensagem.erro("Não foi possível buscar a equipe.")
            return
        }

        this.conteudo.innerHTML = `
        <h2>Editar Equipe</h2>

        <form id="formEditar">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome"
                   maxlength="15" value="${equipe.nome}" required>

            <label for="evento">Evento:</label>
            <select id="evento" name="evento_id">
                <option value="">Selecione um evento</option>
            </select>

            <button type="submit">Atualizar</button>

        </form>

        <button type="button" data-pagina="voltar"
                data-destino="listar">Voltar</button>
    `

        await this.combo.equipe()

        document.querySelector("#evento").value = equipe.evento_id ?? ""

        const formulario = document.querySelector("#formEditar")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.editar(dados, id, "equipes")

                Mensagem.ok("Equipe atualizada com sucesso!")

            } catch (erro) {

                console.error(erro)
                Mensagem.erro("Não foi possível atualizar a equipe.")

            }

        })

    }


    async formEventoEditar(id) {

        let evento

        try {
            evento = await this.req.buscarIdCompletoDto(id, "eventos")
        } catch (erro) {
            console.error(erro)
            Mensagem.erro("Não foi possível buscar o evento.")
            return
        }

        this.conteudo.innerHTML = `
        <h2>Editar Evento</h2>

        <form id="formEditar">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome"
                   maxlength="45" value="${evento.nome}" required>

            <label for="descricao">Descrição:</label>
            <textarea id="descricao" name="descricao"
                      maxlength="255" required>${evento.descricao}</textarea>

            <label for="local">Local:</label>
            <input type="text" id="local" name="local"
                   maxlength="45" value="${evento.local}" required>

            <label for="capacidade">Capacidade:</label>
            <input type="number" id="capacidade" name="capacidade"
                   min="1" value="${evento.capacidade}" required>

            <label for="data">Data:</label>
            <input type="date" id="data" name="data"
                   value="${evento.data}" required>

            <button type="submit">Atualizar</button>

        </form>

        <button type="button" data-pagina="voltar"
                data-destino="listar">Voltar</button>
    `

        const formulario = document.querySelector("#formEditar")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.editar(dados, id, "eventos")

                Mensagem.ok("Evento atualizado com sucesso!")

            } catch (erro) {

                console.error(erro)
                Mensagem.erro("Não foi possível atualizar o evento.")

            }

        })

    }

    async formFuncionarioEditar(id) {

        let funcionario

        try {
            funcionario = await this.req.buscarId(id, "funcionarios")
        } catch (erro) {
            console.error(erro)
            Mensagem.erro("Não foi possível buscar o funcionário.")
            return
        }

        this.conteudo.innerHTML = `
        <h2>Editar Funcionário</h2>

        <form id="formEditar">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome"
                   maxlength="45" value="${funcionario.nome}" required>

            <label for="email">E-mail:</label>
            <input type="email" id="email" name="email"
                   maxlength="45" value="${funcionario.email}" required>

            <label for="telefone">Telefone:</label>
            <input type="tel" id="telefone" name="telefone"
                   maxlength="11" value="${funcionario.telefone}" required>

            <label for="cpf">CPF:</label>
            <input type="text" id="cpf" name="cpf"
                   maxlength="11" value="${funcionario.cpf}" required>

            <label for="nascimento">Data de nascimento:</label>
            <input type="date" id="nascimento" name="nascimento"
                   value="${funcionario.nascimento}" required>

            <label for="setor">Setor:</label>
            <input type="text" id="setor" name="setor"
                   maxlength="10" value="${funcionario.setor}">

            <label for="equipe">Equipe:</label>
            <select id="equipe" name="equipe_id">
                <option value="">Selecione uma equipe</option>
            </select>

            <button type="submit">Atualizar</button>

        </form>

        <button type="button" data-pagina="voltar"
                data-destino="listar">Voltar</button>
    `

        await this.combo.funcionario()

        document.querySelector("#equipe").value = funcionario.equipe_id ?? ""

        const formulario = document.querySelector("#formEditar")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.editar(dados, id, "funcionarios")

                Mensagem.ok("Funcionário atualizado com sucesso!")

            } catch (erro) {

                console.error(erro)
                Mensagem.erro("Não foi possível atualizar o funcionário.")

            }

        })

    }

    async formIngressoEditar(id) {

        let ingresso

        try {
            ingresso = await this.req.buscarId(id, "ingressos")
        } catch (erro) {
            console.error(erro)
            Mensagem.erro("Não foi possível buscar o ingresso.")
            return
        }

        this.conteudo.innerHTML = `
        <h2>Editar Ingresso</h2>

        <form id="formEditar">

            <label for="tipo">Tipo:</label>
            <input type="text" id="tipo" name="tipo"
                   maxlength="10" value="${ingresso.tipo}" required>

            <label for="valor">Valor:</label>
            <input type="number" id="valor" name="valor"
                   min="0" step="0.01" value="${ingresso.valor}" required>

            <label for="disponibilidade">Disponibilidade:</label>
            <select id="disponibilidade" name="disponibilidade" required>
                <option value="SIM">SIM</option>
                <option value="NAO">NÃO</option>
            </select>

            <label for="numero">Número:</label>
            <input type="text" id="numero" name="numero"
                   maxlength="5" value="${ingresso.numero}" required>

            <label for="participante">Participante:</label>
            <select id="participante" name="participante_id">
                <option value="">Selecione um participante</option>
            </select>

            <label for="evento">Evento:</label>
            <select id="evento" name="evento_id">
                <option value="">Selecione um evento</option>
            </select>

            <button type="submit">Atualizar</button>

        </form>

        <button type="button" data-pagina="voltar"
                data-destino="listar">Voltar</button>
    `

        await this.combo.ingresso()

        document.querySelector("#disponibilidade").value =
            ingresso.disponibilidade

        document.querySelector("#participante").value =
            ingresso.participante_id ?? ""

        document.querySelector("#evento").value =
            ingresso.evento_id ?? ""

        const formulario = document.querySelector("#formEditar")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.editar(dados, id, "ingressos")

                Mensagem.ok("Ingresso atualizado com sucesso!")

            } catch (erro) {

                console.error(erro)
                Mensagem.erro("Não foi possível atualizar o ingresso.")

            }

        })

    }

    async formParticipanteEditar(id) {

        let participante

        try {
            participante = await this.req.buscarIdCompletoDto(id, "participantes")
        } catch (erro) {
            console.error(erro)
            Mensagem.erro("Não foi possível buscar o participante.")
            return
        }

        this.conteudo.innerHTML = `
    <h2>Editar Participante</h2>

    <form id="formEditar">

        <label for="nome">Nome:</label>
        <input type="text" id="nome" name="nome"
               maxlength="45" value="${participante.nome}" required>

        <label for="email">E-mail:</label>
        <input type="email" id="email" name="email"
               maxlength="45" value="${participante.email}" required>

        <label for="telefone">Telefone:</label>
        <input type="tel" id="telefone" name="telefone"
               maxlength="11" value="${participante.telefone}" required>

        <label for="cpf">CPF:</label>
        <input type="text" id="cpf" name="cpf"
               maxlength="11" value="${participante.cpf}" required>

        <label for="nascimento">Data de nascimento:</label>
        <input type="date" id="nascimento" name="nascimento"
               value="${participante.nascimento}" required>

        <button type="submit">Atualizar</button>

    </form>

    <button type="button" data-pagina="voltar"
            data-destino="listar">Voltar</button>
`

        const formulario = document.querySelector("#formEditar")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {
                await this.service.editar(dados, id, "participantes")
                Mensagem.ok("Participante atualizado com sucesso!")

            } catch (erro) {
                console.error(erro)
                Mensagem.erro("Não foi possível atualizar o participante.")
            }

        })
    }

    async formPatrocinadorEditar(id) {

        let patrocinador

        try {
            patrocinador = await this.req.buscarId(id, "patrocinadores")
        } catch (erro) {
            console.error(erro)
            Mensagem.erro("Não foi possível buscar o patrocinador.")
            return
        }

        this.conteudo.innerHTML = `
        <h2>Editar Patrocinador</h2>

        <form id="formEditar">

            <label for="nome">Nome:</label>
            <input type="text" id="nome" name="nome"
                   maxlength="45" value="${patrocinador.nome}" required>

            <label for="email">E-mail:</label>
            <input type="email" id="email" name="email"
                   maxlength="45" value="${patrocinador.email}" required>

            <label for="telefone">Telefone:</label>
            <input type="tel" id="telefone" name="telefone"
                   maxlength="11" value="${patrocinador.telefone}" required>

            <label for="cnpj">CNPJ:</label>
            <input type="text" id="cnpj" name="cnpj"
                   maxlength="14" value="${patrocinador.cnpj}" required>

            <label for="responsavel">Responsável:</label>
            <input type="text" id="responsavel" name="responsavel"
                   maxlength="45" value="${patrocinador.responsavel}" required>

            <button type="submit">Atualizar</button>

        </form>

        <button type="button" data-pagina="voltar"
                data-destino="listar">Voltar</button>
    `

        const formulario = document.querySelector("#formEditar")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.editar(dados, id, "patrocinadores")

                Mensagem.ok("Patrocinador atualizado com sucesso!")

            } catch (erro) {

                console.error(erro)
                Mensagem.erro("Não foi possível atualizar o patrocinador.")

            }

        })

    }

    async formUsuarioEditar(id) {

        let usuario

        try {
            usuario = await this.req.buscarId(id, "usuarios")
        } catch (erro) {
            console.error(erro)
            Mensagem.erro("Não foi possível buscar o usuário.")
            return
        }

        this.conteudo.innerHTML = `
        <h2>Editar Usuário</h2>

        <form id="formEditar">

            <label for="email">E-mail:</label>
            <input type="email" id="email" name="email"
                   maxlength="45" value="${usuario.email}" required>

            <label for="senha">Nova senha:</label>
            <input type="password" id="senha" name="senha"
                   maxlength="10">

            <label for="tipo">Tipo:</label>
            <select id="tipo" name="tipo" required>
                <option value="ADMINISTRADOR">Administrador</option>
                <option value="FUNCIONARIO">Funcionário</option>
            </select>

            <button type="submit">Atualizar</button>

        </form>

        <button type="button" data-pagina="voltar"
                data-destino="usuarios">Voltar</button>
    `

        document.querySelector("#tipo").value = usuario.tipo

        const formulario = document.querySelector("#formEditar")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formulario))

            try {

                await this.service.editar(dados, id, "usuarios")

                Mensagem.ok("Usuário atualizado com sucesso!")

            } catch (erro) {

                console.error(erro)
                Mensagem.erro("Não foi possível atualizar o usuário.")

            }

        })

    }
}
export default Paginas

