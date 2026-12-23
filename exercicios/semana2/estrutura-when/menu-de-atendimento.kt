// Crie um programa que mostre o menu abaixo e leia a opção digitada (Int):
// 1 - Consultar Saldo
// 2 - Fazer Depósito
// 3 - Fazer Saque
// 4 - Falar com Atendente
// Usando when (opcao), exiba uma mensagem correspondente à opção escolhida. Se o usuário digitar qualquer outro número, exiba "Opção inválida.".


fun main(){
    println("1 - Consultar Saldo")
    println("2 - Fazer Depósito")
    println("3 - Fazer Saque")
    println("4 - Falar com Atendente")
    print("Digite a opção desejada: ")
    val opcao = readln().toInt()
    when(opcao){
        1 -> println("Consultar Saldo")
        2 -> println("Fazer Depósito")
        3 -> println("Fazer Saque")
        4 -> println("Falar com Atendente")
        else -> println("Opção inválida")
    }
}