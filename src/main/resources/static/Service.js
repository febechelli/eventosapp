import Req from "./Req.js"

class Service {

    constructor() {
   this.req = new Req()
    }

    cadastrar(tabela) {

        const formulario = document.querySelector("#formCadastro")

        formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()
            const dados = Object.fromEntries(new FormData(formulario))
            const resultado = await this.req.cadastrar(dados, tabela)
            formulario.reset()
            alert("Objeto criado com sucesso!")
        })
    }

     editar() {

        this.formulario.addEventListener("submit", async (evento) => {

            evento.preventDefault()
            const dados = Object.fromEntries(new FormData(this.formulario))
            const resultado = await this.req.editar(dados, this.tabela)
            this.formulario.reset()
            alert(resultado)
        })
    }
}

export default Service

