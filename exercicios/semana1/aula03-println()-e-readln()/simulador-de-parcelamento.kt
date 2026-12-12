// Crie um programa que peça ao usuário:
// O nome do cliente (String)
// O valor total de uma compra (Double)
// Em quantas parcelas ele quer dividir (Int)
// Calcule o valor de cada parcela e exiba uma mensagem clara, por exemplo:
// "Olá, [cliente]! Sua compra de R$ [valor] em [parcelas]x ficará em parcelas de R$ [valorParcela]."

fun main(){
    print("Digite o nome do cliente: ")
    val cliente = readln()
    print("Digite o valor total da compra: ")
    val totalCompra = readln().toDouble()
    print("Em quantas parcelar ele quer dividir: ")
    val parcelas = readln().toInt()
    val valorMensal = totalCompra / parcelas
    println("Olá, $cliente! Sua compra de R$ $totalCompra em $parcelas X ficará em parcelas de R$ $valorMensal")
}