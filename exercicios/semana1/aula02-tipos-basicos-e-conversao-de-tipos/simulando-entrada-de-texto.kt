// Imagine que um sistema recebeu os seguintes dados em formato de texto (String):
// val precoUnitarioTexto = "129.90"
// val quantidadeTexto = "3"
// Converta precoUnitarioTexto para Double e quantidadeTexto para Int.
// Calcule o valor total da compra.
// Crie uma terceira variável convertendo esse valor total para Int (para simular um sistema que ignora os centavos).
// Exiba o valor total exato e o valor total sem os centavos.

fun main(){
    val precoUnitarioTexto = "129.90"
    val quantidadeTexto = "3"
    val precoUnitarioDouble = precoUnitarioTexto.toDouble()
    val quantidadeInteiro = quantidadeTexto.toInt()
    val totalCompra = precoUnitarioDouble * quantidadeInteiro
    val valorFinal = totalCompra.toInt()
    println("Valor tortal: $totalCompra")
    println("Valor Final: $valorFinal")
}