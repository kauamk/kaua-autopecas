document.getElementById("formProduto").addEventListener("submit", async function (e) {
    e.preventDefault();

    const produto = {
        nome: document.getElementById("nomeProduto").value,
        preco: parseFloat(document.getElementById("precoProduto").value),
        quantidade: parseInt(document.getElementById("quantidadeProduto").value)
    };

    try {
        const response = await fetch("http://localhost:8081/produto", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(produto)
        });

        if (response.status === 201) {
            document.getElementById("mensagemProduto").textContent = "✅ Produto cadastrado com sucesso!";
            document.getElementById("formProduto").reset();
        } else {
            document.getElementById("mensagemProduto").textContent = "❌ Erro ao cadastrar produto.";
        }
    } catch (error) {
        document.getElementById("mensagemProduto").textContent = "⚠️ Erro de conexão com o servidor.";
        console.error(error);
    }
});

async function buscarProduto() {
    const id = document.getElementById("buscarProdutoId").value;

    try {
        // Corrigido: endpoint é /produtos/{id}, não ?id=
        const response = await fetch(`http://localhost:8081/produto/${id}`);

        if (response.ok) {
            const produto = await response.json();
            document.getElementById("resultadoProduto").textContent = JSON.stringify(produto, null, 2);
        } else {
            document.getElementById("resultadoProduto").textContent = "Produto não encontrado";
        }
    } catch (error) {
        document.getElementById("resultadoProduto").textContent = "Erro ao buscar produto.";
        console.error(error);
    }
}

document.getElementById("btnBuscarProduto").addEventListener("click", buscarProduto);