// Uma loja online dá frete grátis se o cliente atender a qualquer uma destas condições:
// - O valor da compra for maior ou igual a R$ 200,00; OU
// - O cliente for assinante VIP ("sim") E o valor da compra for maior ou igual a R$ 50,00.
// Crie um programa que peça o valor da compra (Double) e pergunte se o cliente é VIP ("sim" ou "nao").
// - Se tiver direito ao frete grátis, exiba "Parabéns! Você ganhou frete grátis." e o valor final (igual ao valor da compra).
// - Caso contrário, adicione R$ 25,00 de frete ao valor da compra e exiba o valor final com frete.


fun main(){
    print("Digite o valor da compra: ")
    val valorCompra = readln().toDouble()
    print("O cliente é VIP: ")
    val vip = readln()
    if(valorCompra >= 200.0 || vip == "sim" && valorCompra >= 50.0){
        println("Parabens! Você ganhou frete grátis.")
        println("Valor a pagar $valorCompra")
    }
    else{
        println("Valor a pagar ${valorCompra + 25}")
    }
}