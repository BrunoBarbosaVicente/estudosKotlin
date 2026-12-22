// Crie um programa que peça ao usuário dois números inteiros (readln().toInt()). Exiba na tela:
// A soma
// A subtração
// A multiplicação
// A divisão inteira (/)
// O resto da divisão (%)

fun main(){
    print("Digite o primeito numero: ")
    val num1 = readln().toInt()
    print("Digite o segundo numero: ")
    val num2 = readln().toInt()
    println("Soma: ${num1 + num2}")
    println("Subtração: ${num1 - num2}")
    println("Multiplicação: ${num1 * num2}")
    println("Divisão: ${num1 / num2}")
    println("Resto da divisão: ${num1 % num2}")
}