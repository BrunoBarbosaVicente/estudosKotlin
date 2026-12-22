// O que o programa deve fazer
// - Pedir o nome do cliente (readln()).
// - Pedir os dados de 3 produtos diferentes. Para cada produto, o usuário deve digitar:
// -- Nome do produto (String)
// -- Preço unitário (Double)
// -- Quantidade comprada (Int)
// - Calcular o subtotal de cada produto e somar tudo em uma variável var totalCompra = 0.0 usando o operador +=.
// - Pedir ao usuário o percentual de desconto a ser aplicado (ex: 10 para 10%).
// - Calcular o valor do desconto em reais e atualizar o valor final usando -=.
// - Exibir um Cupom Fiscal organizado no terminal com:
// -- Nome do cliente
// -- Lista dos 3 produtos (nome, preço, quantidade e subtotal de cada um)
// -- Total bruto, valor do desconto e Valor Final a pagar (dica: use "%.2f".format(valor) para deixar os reais sempre com 2 casas decimais).

fun main() {
    print("Digite o seu nome: ")
    val nome = readln()
    println("Olá $nome")
    print("Digite o nome do primeiro produto: ")
    val produto1 = readln()
    print("Digite o valor de $produto1: ")
    val valorProduto1 = readln().toDouble()
    print("Digite a quantidade de $produto1 comprada(o): ")
    val quantidadeProduto1 = readln().toInt()
    print("Digite o nome do segundo produto: ")
    val produto2 = readln()
    print("Digite o valor de $produto2: ")
    val valorProduto2 = readln().toDouble()
    print("Digite a quantidade de $produto2 comprada(o): ")
    val quantidadeProduto2 = readln().toInt()
    print("Digite o nome do terceiro produto: ")
    val produto3 = readln()
    print("Digite o valor de $produto3: ")
    val valorProduto3 = readln().toDouble()
    print("Digite a quantidade de $produto3 comprada(o): ")
    val quantidadeProduto3 = readln().toInt()
    
    val subtotalProduto1 = valorProduto1 * quantidadeProduto1
    val subtotalProduto2 = valorProduto2 * quantidadeProduto2
    val subtotalProduto3 = valorProduto3 * quantidadeProduto3
    var totalCompra = 0.0
    totalCompra += subtotalProduto1
    totalCompra += subtotalProduto2
    totalCompra += subtotalProduto3
    
    print("Digite o percentual de desconto a ser aplicado: ")
    val percentual = readln().toDouble()
    
    val desconto = totalCompra * (percentual / 100)
    totalCompra -= desconto
    
    println("========= Cupom Fiscal ==========")
    println("")
    println("Cliente: $nome")
    println("Produto: $produto1")
    println("Preço: $valorProduto1")
    println("Quantidade: $quantidadeProduto1")
    println("Subtotal: %.2f".format(subtotalProduto1))
    println("")
    println("Produto: $produto2")
    println("Preço: $valorProduto2")
    println("Quantidade: $quantidadeProduto2")
    println("Subtotal: %.2f".format(subtotalProduto2))
    println("")
    println("Produto: $produto3")
    println("Preço: $valorProduto3")
    println("Quantidade: $quantidadeProduto3")
    println("Subtotal: %.2f".format(subtotalProduto3))
    println("")
    println("Valor Total: %.2f".format(totalCompra + desconto))
    println("")
    println("Valor do desconto: %.2f".format(desconto))
    println("")
    println("Total a pagar: %.2f".format(totalCompra))
}