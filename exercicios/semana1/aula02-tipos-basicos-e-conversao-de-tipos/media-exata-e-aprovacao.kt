// Você recebeu duas notas de um aluno, ambas armazenadas como números inteiros (Int):
// val nota1 = 7
// val nota2 = 8
// Calcule a média exata dessas duas notas (o resultado precisa ser 7.5, e não 7!).
// Crie uma variável Boolean chamada aprovado que receba o resultado da comparação se a média é maior ou igual a 7.0 (val aprovado = media >= 7.0).
// Exiba a média e o valor de aprovado na tela.

fun main(){
    val nota1 = 7
    val nota2 = 8
    val nota1Double = nota1.toDouble()
    val media = (nota1Double + nota2) / 2
    val aprovado = media >= 7.0
    println(media)
    println(aprovado)
}