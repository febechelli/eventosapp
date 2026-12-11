import Paginas from "./paginas.js"
import Usuario from "./Usuario.js"
import Botoes from "./Botoes.js"

class Sistema {

    constructor() {
        this.paginas = new Paginas()
        this.botoes = new Botoes(this.paginas)
        this.usuario = new Usuario()
    }

    montarSistema() {
        this.botoes.iniciar()
        
        this.paginas.nav()
        this.paginas.inicio()
        this.paginas.footer()
    }


}

export default Sistema