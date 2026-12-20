import Paginas from "./Paginas.js"
import Usuario from "./Usuario.js"
import Botoes from "./Botoes.js"

class Sistema {

    constructor() {

        this.paginas = new Paginas()
        this.botoes = new Botoes(this.paginas)
        this.usuario = new Usuario()
    }

    montarSistema() {

        this.paginas.nav()
        this.paginas.inicio()
        this.paginas.footer()

        this.botoes.iniciar()
    }

}

export default Sistema