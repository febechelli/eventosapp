class Botoes {

    constructor(paginas) {
        this.paginas = paginas
    }

    iniciar() {

        document.addEventListener("click", (evento) => {

            const botao = evento.target.closest("[data-pagina]")
            if (!botao) return

            const metodo = botao.dataset.pagina

            if (metodo === "voltar") {

                const destino = botao.dataset.destino
                this.paginas[destino]()

            } else {

                this.paginas[metodo]()

            }
        })
    }
}

export default Botoes