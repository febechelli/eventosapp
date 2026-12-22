class Mensagem {

    static mostrar(texto, cor, botoes) {

        const fundo = document.createElement("div")
        fundo.className = "mensagemFundo"

        fundo.innerHTML = `
            <div class="mensagemPopup ${cor}">
                <p>${texto}</p>
                <div class="mensagemBotoes">
                    ${botoes}
                </div>
            </div>
        `

        document.body.appendChild(fundo)
        document.body.style.overflow = "hidden"

        return fundo
    }

    static fechar(popup) {
        popup.remove()
        document.body.style.overflow = ""
    }

    static mensagem(texto) {

        const popup = this.mostrar(
            texto,
            "verde",
            `<button class="btnMensagem">Fechar</button>`
        )

        popup.querySelector("button").onclick = () => this.fechar(popup)
    }

    static simNao(texto) {

        return new Promise((resolve) => {

            const popup = this.mostrar(
                texto,
                "verde",
                `
                    <button class="btnMensagem btnSim">Sim</button>
                    <button class="btnMensagem btnNao">Não</button>
                `
            )

            popup.querySelector(".btnSim").onclick = () => {
                this.fechar(popup)
                resolve(true)
            }

            popup.querySelector(".btnNao").onclick = () => {
                this.fechar(popup)
                resolve(false)
            }

        })
    }

    static ok(texto) {

        const popup = this.mostrar(
            texto,
            "verde",
            `<button class="btnMensagem">OK</button>`
        )

        popup.querySelector("button").onclick = () => this.fechar(popup)
    }

    static erro(texto) {

        const popup = this.mostrar(
            texto,
            "vermelho",
            `<button class="btnMensagem">Fechar</button>`
        )

        popup.querySelector("button").onclick = () => this.fechar(popup)
    }

    static validacao(texto) {

        const popup = this.mostrar(
            texto,
            "amarelo",
            `<button class="btnMensagem">OK</button>`
        )

        popup.querySelector("button").onclick = () => this.fechar(popup)
    }

}

export default Mensagem
