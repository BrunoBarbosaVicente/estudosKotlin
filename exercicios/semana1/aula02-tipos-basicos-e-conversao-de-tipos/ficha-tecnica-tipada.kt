// Crie um programa que descreva um produto eletrônico (como um console ou celular) declarando o **tipo explicitamente** em todas as variáveis (`: Tipo`):
// - Nome do produto (`String`)
// - Ano de lançamento (`Int`)
// - Preço (`Double`)
// - Selo de classificação (`Char`, ex: `'A'`)
// - Em estoque (`Boolean`)
// - Número de série gigante (`Long`)
// Exiba todas as informações organizadas no console.

fun main(){
    val produto: String = "Mouse"
    val anoLancamento: Int = 2020
    var preco: Double = 199.99
    val classificacao: Char = 'A'
    var estoque: Boolean = true
    val serialNumber: Long = 4575485L
    println("Produto: $produto")
    println("Ano de Lançamento: $anoLancamento")
    println("Preço: $preco")
    println("Classificação: $classificacao")
    println("Estoque: $estoque")
    println("Numero de Serie: $serialNumber")
}