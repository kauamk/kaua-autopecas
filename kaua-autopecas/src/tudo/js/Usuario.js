document.getElementById("formUsuario").addEventListener("submit", async function (e) {
    e.preventDefault();

    const usuario = {
        nome: document.getElementById("nomeUsuario").value,
        cpf: document.getElementById("cpfUsuario").value,
        dataNascimento: document.getElementById("dataNascimentoUsuario").value,
        email: document.getElementById("emailUsuario").value,
        telefone: document.getElementById("telefoneUsuario").value
    };

    try {
        const response = await fetch("http://localhost:8081/usuarios", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(usuario)
        });

        if (response.status === 201) {
            document.getElementById("mensagemUsuario").textContent = "Usuário cadastrado com sucesso!";
            document.getElementById("formUsuario").reset();
        } else {
            document.getElementById("mensagemUsuario").textContent = "Erro ao cadastrar usuário.";
        }
    } catch (error) {
        document.getElementById("mensagemUsuario").textContent = "Erro de conexão com o servidor.";
        console.error(error);
    }
});

async function buscarUsuario() {
    const cpf = document.getElementById("buscarCpfUsuario").value;

    try {
        const response = await fetch(`http://localhost:8081/usuarios?cpf=${cpf}`);

        if (response.ok) {
            const usuario = await response.json();
            document.getElementById("resultadoUsuario").textContent = JSON.stringify(usuario, null, 2);
        } else {
            document.getElementById("resultadoUsuario").textContent = "Usuário não encontrado";
        }
    } catch (error) {
        document.getElementById("resultadoUsuario").textContent = "Erro ao buscar usuário.";
        console.error(error);
    }
}

document.getElementById("btnBuscarUsuario").addEventListener("click", buscarUsuario);


// ============= FUNÇÃO DE MÁSCARA E VALIDAÇÃO =============

// Permite apenas números inteiros, chefe
function permitirApenasNumeros(campo) {
    campo.value = campo.value.replace(/\D/g, '');
}

function formatarData(campo){
    let valor = campo.value.replace(/\D/g, '');
    if (valor.length > 2 && valor.length <= 4)
        campo.value = valor.replace(/(\d{2})(\d{1,2})/, '$1/$2');
    else if (valor.length > 4)
        campo.value = valor.replace(/(\d{2})(\d{2})(\d{4})/, '$1/$2/$3');
    else
        campo.value = valor;
}

// Máscara de CPF: 000.000.000-00
function formatarCPF(campo) {
    let valor = campo.value.replace(/\D/g, '');
    valor = valor.replace(/(\d{3})(\d)/, '$1.$2');
    valor = valor.replace(/(\d{3})(\d)/, '$1.$2');
    valor = valor.replace(/(\d{3})(\d{1,2})/, '$1-$2');
    campo.value = valor;
}

// Máscara de telefone: (00) 00000-0000
function formatarTelefone(campo) {
    let valor = campo.value.replace(/\D/g, '');
    valor = valor.replace(/^(\d{2})(\d)/g, '($1) $2');
    valor = valor.replace(/(\d{5})(\d{4})$/, '$1-$2');
    campo.value = valor;
}