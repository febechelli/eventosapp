class Req {

    constructor() {
        this.url = "http://localhost:8080"
    }

    async cadastrar(obj, tabela) {

        const resposta = await fetch(`${this.url}/${tabela}/salvar`, {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(obj)

        })

        if (!resposta.ok) {

            const erro = await resposta.text()

            console.error("Erro retornado pelo Spring:", erro)

            throw new Error("Erro ao cadastrar: " + resposta.status)
        }

        return resposta.status === 204
    }

    async editar(obj, id, tabela) {

        console.log("REQ RECEBEU:", obj, id, tabela)

        const resposta = await fetch(`${this.url}/${tabela}/editar/${id}`, {

            method: "PUT",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(obj)

        })
 
        if (!resposta.ok) {

            const erro = await resposta.text()

            console.error("Erro retornado pelo Spring:", erro)

            throw new Error("Erro ao editar: " + resposta.status)

        }

        if (resposta.status === 204) {
            return true
        }

        return await resposta.json()

    }

    async excluir(id, tabela) {

        const resposta = await fetch(`${this.url}/${tabela}/excluir/${id}`, {
            method: "DELETE"
        })

        if (!resposta.ok) {
            throw new Error("Erro ao excluir: " + resposta.status)
        }

        return resposta.status === 204
    }


    async buscarTodos(tabela) {

        const resposta = await fetch(`${this.url}/${tabela}/buscar_todos_completo_dto`)

        if (!resposta.ok) {
            throw new Error("Erro ao buscar: " + resposta.status)
        }

        return await resposta.json()
    }


    async buscarId(id, tabela) {

        const resposta = await fetch(`${this.url}/${tabela}/buscar_id/${id}`)

        if (!resposta.ok) {
            throw new Error("Erro ao buscar ID: " + resposta.status)
        }

        return await resposta.json()
    }

    async buscarPorCampo(tabela, campo, valor) {

        const resposta = await fetch(`${this.url}/${tabela}/buscar/${campo}/${valor}`)

        if (!resposta.ok) {
            throw new Error("Erro ao buscar por campo: " + resposta.status)
        }

        return await resposta.json()
    }

    async buscarIdCompletoDto(id, tabela) {

        const resposta = await fetch(
            `${this.url}/${tabela}/buscar_id_completo_dto/${id}`
        )

        if (!resposta.ok) {
            throw new Error(`Erro ao buscar ID completo: ${resposta.status}`)
        }

        return await resposta.json()
    }

    async buscarLogin(email, senha) {

    const resposta = await fetch("http://localhost:8080/usuarios/login", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            email: email,
            senha: senha
        })

    })

    if (!resposta.ok) {
        throw new Error("E-mail ou senha incorretos.")
    }

    return await resposta.json()

}

}

export default Req