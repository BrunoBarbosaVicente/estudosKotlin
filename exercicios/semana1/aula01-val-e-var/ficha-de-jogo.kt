// Crie um programa que guarde as seguintes informações de um personagem de jogo, escolhendo corretamente entre val e var:
// Nome do personagem (não muda)
// Pontos de vida atuais (começa em 100 e pode mudar)
// Nível atual (começa em 1 e pode mudar)
// Exiba os três valores na tela. Depois, simule que o personagem sofreu dano (mude a vida para 75) e subiu de nível (mude o nível para 2), e exiba os novos valores.

fun main(){
    val nome = "Kratos"
    var life = 100
    var nivel = 1
    println("Nome: $nome")
    println("Vida: $life")
    println("Nivel: $nivel")
    life -= 25
    nivel += 1
    println("$nome sofreu um golpe, a vida agora é $life e subiu para o nivel $nivel")
}