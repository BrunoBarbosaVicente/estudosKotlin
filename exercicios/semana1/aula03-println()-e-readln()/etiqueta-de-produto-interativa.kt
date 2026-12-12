// Crie um programa que leia do usuário:
// O nome de um produto (String)
// O preço unitário dele (Double)
// A quantidade comprada (Int)
// Ao final, imprima uma etiqueta organizada mostrando o nome do produto, o preço, a quantidade e o valor total (preco * quantidade).

fun main(){
    print("Digite o nome do produto: ")
    val produto = readln()
    print("Defina um preço para $produto: ")
    var preco = readln().toDouble()
    print("Quantidade de $produto comprada: ")
    var quantidade = readln().toInt()
    val valorTotal = preco * quantidade
    println("========Etiqueta========")
    println()
    println("Nome do Produto: $produto")
    println("Preço do $produto: $preco")
    println("Quantidade de $produto comprada: $quantidade")
    println("Valor total da compra: $valorTotal")
    println("========================")
}