import Req from "./Req.js"
import Mensagem from "./Mensagem.js"

class Service {

    constructor(req) {
        this.req = new Req()
    }

async cadastrar(dados, tabela) {

    try {

        const resultado = await this.req.cadastrar(dados, tabela)

        return resultado

    } catch (erro) {

        console.error("Erro no Service:", erro)
        throw erro

    }

}
    

    editar(tabela) {

        const formularioEditar = document.querySelector("#formEditar")

        formularioEditar.addEventListener("submit", async (evento) => {

            evento.preventDefault()

            const dados = Object.fromEntries(new FormData(formularioEditar))
            const id = dados.id_ingresso



            console.log("DADOS:", dados)
            console.log("ID:", id)
            console.log("TABELA:", tabela)



            const resultado = await this.req.editar(dados, id, tabela)

            formularioEditar.reset()

            console.log("EDITADO")

            return Mensagem.ok(resultado)
        })
    }

    async excluir(tabela, id) {

        console.log("ID:", id)
        console.log("TABELA:", tabela)

        try {

            const resultado = await this.req.excluir(id, tabela)

            console.log("EXCLUÍDO")

            return resultado

        } catch (erro) {

            console.error("Erro no Service:", erro)

            throw erro

        }

    }
}

export default Service

