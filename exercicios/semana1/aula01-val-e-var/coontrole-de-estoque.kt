// Crie um programa para controlar um produto de loja:
// Nome do produto (fixo)
// Código de barras (fixo)
// Quantidade em estoque (começa em 50)
// Preço unitário (começa em 29.90)
// Mostre o estado inicial. Depois, atualize a quantidade em estoque para 42 (após uma venda) e aplique um reajuste no preço para 34.90. Mostre o estado atualizado.

fun main (){
    val produto = "Mouse"
    val codigo = 1001
    var quantidade = 50
    var preco = 29.90
    println("Produto: $produto")
    println("Codigo do Produto: $codigo")
    println("Quantidade: $quantidade")
    println("Preço: $preco")
    quantidade -= 8
    preco = 34.90
    println("Quantidade: $quantidade")
    println("Preço: $preco")
}