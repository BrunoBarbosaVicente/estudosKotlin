// Crie um programa que:
// Peça para o usuário digitar o nome dele.
// Peça para o usuário digitar a cidade onde ele mora.
// Exiba a frase: "Olá, [nome]! Bem-vindo(a) ao sistema. Que legal saber que você é de [cidade]!"

fun main(){
    print("Digite seu nome: ")
    val nome = readln()
    print("Digite a cidade onde mora: ")
    val cidade = readln()
    println("Olá, $nome! Bem-vindo(a) ao sistema. Que legal saber que você é de $cidade")
}