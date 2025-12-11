document.getElementById("formCompra").addEventListener("submit", async function(event) {
    event.preventDefault(); // Evita recarregar a página

    const usuarioId = parseInt(document.getElementById("usuarioId").value);
    const produtosInput = document.getElementById("produtosIds").value;

    // transforma "1,2,3" em [1,2,3]
    const produtosIds = produtosInput.split(",").map(id => parseInt(id.trim()));

    const compra = {
        usuarioId: usuarioId,
        produtosIds: produtosIds
    };

    try {
        const response = await fetch("http://localhost:8081/compras", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(compra)
        });

        if (response.ok) {
            const data = await response.json();
            document.getElementById("mensagemCompra").textContent =
                "Compra registrada com sucesso! ID: " + data.id +
                " | Valor Total: R$ " + data.valorTotal.toFixed(2);
        } else {
            document.getElementById("mensagemCompra").textContent = "Erro ao registrar compra.";
        }
    } catch (error) {
        document.getElementById("mensagemCompra").textContent = "Erro de conexão com o servidor.";
        console.error(error);
    }
});
