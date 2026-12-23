// Crie um programa que peça a idade do passageiro (Int) e use when retornando o valor direto para uma variável (val categoria = when { ... } ou when (idade)):
// - Menor que 0: "Idade inválida"
// - De 0 a 5 anos: "Isento (Grátis)"
// - De 6 a 17 anos: "Meia-tarifa (Estudante)"
// - De 18 a 59 anos: "Tarifa Inteira"
// - 60 anos ou mais: "Isento (Idoso)"
// Ao final, imprima a categoria encontrada com um único println.

fun main() {
  print("Digite a idade do passageiro: ")  
  val idade = readln().toInt()
  var categoria = "" 
  when{
      idade < 0 -> categoria = "Idade Invalida"
      idade in 0..5 -> categoria = "Isento (Grátis)"
      idade in 6..17 -> categoria = "Meia-tarifa (Estudante)"
      idade in 18..59 -> categoria = "Tarifa Inteira"
      idade >= 60 -> categoria = "Isento (Idoso)"
  }
  println(categoria)
}