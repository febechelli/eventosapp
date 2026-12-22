import Paginas from "./Paginas.js"
import Usuario from "./Usuario.js"
import Botoes from "./Botoes.js"
import Mensagem from "./Mensagem.js"
import Req from "./Req.js"

class Sistema {

    constructor() {

        this.paginas = new Paginas()
        this.usuario = null
        this.req = new Req()
        this.botoes = new Botoes(this.paginas, this)

    }

    login() {

        this.paginas.acesso(async (email, senha) => {

            try {

                const dados = await this.req.buscarLogin(email, senha)

                this.usuario = new Usuario(
                    dados.id,
                    dados.email,
                    dados.tipo
                )

                this.paginas.usuario = this.usuario

                Mensagem.ok("Login realizado com sucesso.")

                this.montarSistema()

            } catch (erro) {

                console.error(erro)
                Mensagem.erro("E-mail ou senha incorretos.")

            }

        })

    }

sair() {

    this.usuario = null
    this.paginas.usuario = null

    // Limpa menu, conteúdo principal e rodapé
    document.querySelector("nav").innerHTML = ""
    document.querySelector("footer").innerHTML = ""

    this.paginas.acesso(async (email, senha) => {

        try {

            const dados = await this.req.buscarLogin(email, senha)

            this.usuario = new Usuario(
                dados.id,
                dados.email,
                dados.tipo
            )

            this.paginas.usuario = this.usuario

            Mensagem.ok("Login realizado com sucesso.")

            this.montarSistema()

        } catch (erro) {

            console.error(erro)
            Mensagem.erro("E-mail ou senha incorretos.")

        }

    })
}

    

    montarSistema() {

        this.paginas.nav()
        this.paginas.inicio()
        this.paginas.footer()

        this.botoes.iniciar()

    }

}

export default Sistema