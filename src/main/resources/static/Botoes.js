class Botoes {

    constructor(paginas, sistema) {

        this.paginas = paginas
        this.sistema = sistema
        this.iniciado = false

    }

    iniciar() {

        if (this.iniciado) return

        this.iniciado = true

        document.addEventListener("click", (evento) => {

            const botao = evento.target.closest("[data-pagina]")

            if (!botao) return

            const metodo = botao.dataset.pagina

            if (metodo === "voltar") {

                const destino = botao.dataset.destino

                if (typeof this.paginas[destino] !== "function") {
                    console.error(`Método ${destino} não encontrado em Paginas.`)
                    return
                }

                this.paginas[destino]()
                return

            }

            if (metodo === "sair") {

                this.sistema.sair()
                return

            }

            if (typeof this.paginas[metodo] !== "function") {

                console.error(`Método ${metodo} não encontrado em Paginas.`)
                return

            }

            this.paginas[metodo]()

        })

    }

}

export default Botoes