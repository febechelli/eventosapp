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

async editar(dados, id, tabela) {

    try {

        const resultado = await this.req.editar(dados, id, tabela)

        console.log("EDITADO")

        return resultado

    } catch (erro) {

        console.error("Erro no Service ao editar:", erro)

        throw erro

    }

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

