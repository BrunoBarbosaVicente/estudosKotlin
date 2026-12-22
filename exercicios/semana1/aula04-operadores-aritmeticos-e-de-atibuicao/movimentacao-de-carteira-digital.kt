// Crie um programa que comece com var saldo = 500.0. Usando operadores de atribuição composta (+=, -=, *=), faça o seguinte passo a passo, imprimindo o saldo atualizado após cada etapa:
// Peça ao usuário um valor de depósito e some ao saldo (+=).
// Peça ao usuário o valor de uma compra e subtraia do saldo (-=).
// Aplique um rendimento de 10% sobre o saldo atual multiplicando o saldo por 1.10 (*=).

fun main(){
    var saldo = 500.0
    println("Seu saldo é: $saldo")
    print("Digite uma valor para deposito: ")
    var entrada = readln().toDouble()
    saldo += entrada
    println("Seu saldo é: $saldo")
    print("Digite o valor de uma compra: ")
    entrada = readln().toDouble()
    saldo -= entrada
    println("seu saldo é: $saldo")
    saldo *= 1.10
    println("Seu saldo rendeu 10% o saldo atual é $saldo")
}