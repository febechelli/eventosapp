class Combo {

    constructor() { }

    async equipe() {

        const select = document.getElementById("evento");

        try {

            const resposta = await fetch("http://localhost:8080/eventos/buscar_todos_dto");

            if (!resposta.ok) {
                throw new Error("Erro ao buscar eventos");
            }

            const eventos = await resposta.json();

            select.innerHTML = `<option value="">Selecione um evento</option>`;

            eventos.forEach(evento => {

                select.innerHTML += `
                    <option value="${evento.id}">
                        ${evento.nome}
                    </option>
                `;

            });

        } catch (erro) {

            console.error(erro);

            select.innerHTML = `
                <option value="">Erro ao carregar eventos</option>
            `;
        }
    }

    async funcionario() {

        const select = document.getElementById("equipe");

        try {

            const resposta = await fetch("http://localhost:8080/equipes/buscar_todos_completo_dto");

            if (!resposta.ok) {
                throw new Error("Erro ao buscar equipes: " + resposta.status);
            }

            const equipes = await resposta.json();

            select.innerHTML = `<option value="">Selecione uma equipe</option>`;

            equipes.forEach(equipe => {

                select.innerHTML += `
            <option value="${equipe.id}">
                ${equipe.nome}
            </option>
        `;

            });

        } catch (erro) {

            console.error(erro);

            select.innerHTML = `
        <option value="">Erro ao carregar equipes</option>
    `;
        }

    }

    async ingresso() {

        const select = document.getElementById("evento");

        try {

            const resposta = await fetch("http://localhost:8080/eventos/buscar_todos_dto");

            if (!resposta.ok) {
                throw new Error("Erro ao buscar evento: " + resposta.status);
            }

            const eventos = await resposta.json();

            select.innerHTML = `<option value="">Selecione um evento</option>`;

            eventos.forEach(evento => {

                select.innerHTML += `
                    <option value="${evento.id}">
                        ${evento.nome}
                    </option>
                `;

            });

        } catch (erro) {

            console.error(erro);

            select.innerHTML = `
                <option value="">Erro ao carregar eventos</option>
            `;
        }


        const selectP = document.getElementById("participante");

        try {

            const resposta = await fetch("http://localhost:8080/participantes/buscar_todos_dto");

            if (!resposta.ok) {
                throw new Error("Erro ao buscar participante: " + resposta.status);
            }

            const participantes = await resposta.json();

            selectP.innerHTML = `<option value="">Selecione um participante</option>`;

            participantes.forEach(participante => {

                selectP.innerHTML += `
                    <option value="${participante.id}">
                        ${participante.nome}
                    </option>
                `;

            });

        } catch (erro) {

            console.error(erro);

            selectP.innerHTML = `
                <option value="">Erro ao carregar participantes</option>
            `;
        }

    }

    async evento() {
        // Carregar patrocinadores
    }

}

export default Combo