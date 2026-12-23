// Crie um programa que peça ao usuário:
// - O primeiro número (Double)
// - O segundo número (Double)
// - O símbolo da operação desejada (String: "+", "-", "*" ou "/")
// Usando when (operacao), calcule e exiba o resultado da conta. Se o usuário digitar um símbolo que não existe, exiba "Operação inválida.".

fun main() {
    print("Digite o primeiro numero: ")
    val n1 = readln().toDouble()
    print("Digite o segundo numero: ")
    val n2 = readln().toDouble()
    print("Digite o operador desejado ex: +, -, *, /, %: ")
    val operacao = readln()
    when(operacao){
        "+" -> println("A soma de $n1 + $n2 = ${n1 + n2}")
        "-" -> println("A subtração de $n1 - $n2 = ${n1 - n2}")
        "*" -> println("A multiplicação de $n1 x $n2 = ${n1 * n2}")
        "/" -> println("A divisão de $n1 / $n2 = ${n1 / n2}")
        "%" -> println("O resto da divisão de $n1 % $n2 = ${n1 % n2}")
        else -> println("Operação inválida")
    }
}