//Analise o código abaixo sem rodar no computador primeiro, encontre todos os erros que existem nele e reescreva a versão corrigida explicando por que cada erro acontecia:

fun main() {
    //val cidade = "Sorocaba"
    var cidade = "Sorocaba" // cidade esta como fixo, como provavelmente é um sistema de previsão de tempo/temperatura cidade nao pode ser fixo para ser possivel consultar outras cidades
    //val temperatura = 28
    var temperatura = 28  // temperatura estava como fixo, segundo erro pois ela pode mudar.
    var pais = "Brasil"

    temperatura = 31
    // pais = 55         // pais nao pode alterar o seu tipo pois foi declarada como string, neste caso nao pode receber o tipo int
    // var cidade = "São Paulo"  para alterar a variavel não podemos adicionar var, apenas o nome dela e passar o novo valor
    cidade = "São Paulo" 

    println("Cidade: $cidade, País: $pais, Temp: $temperatura")
}