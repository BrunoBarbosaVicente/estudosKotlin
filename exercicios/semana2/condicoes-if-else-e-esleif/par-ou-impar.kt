// Crie um programa que peça um número inteiro ao usuário (readln().toInt()).
// Usando o operador de resto (%) e if/else, verifique se o número é par ou ímpar e exiba a mensagem na tela.

fun main() {
    print("Digite um numero: ")
    val numero = readln().toInt()
    if(numero % 2 == 0){
        println("$numero é Par")
    }
    else{
        println("$numero é Ímpar")
    }
}