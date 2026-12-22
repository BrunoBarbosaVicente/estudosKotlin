// Crie um programa que peça uma nota decimal (Double, de 0.0 a 10.0) e classifique o aluno seguindo estas regras:
// Nota menor que 0.0 ou maior que 10.0: "Nota inválida"
// Nota 9.0 ou mais: "Excelente"
// Nota 7.0 ou mais (até menos de 9.0): "Aprovado"
// Nota 5.0 ou mais (até menos de 7.0): "Recuperação"
// Abaixo de 5.0: "Reprovado"
// Atenção: Teste mentalmente com valores quebrados como 8.95 e 6.99 para garantir que nenhum aluno caia na faixa errada!

fun main() {
    print("Digite uma nota: ")
    val nota = readln().toDouble()
    if(nota < 0.0 || nota > 10.0){
        println("Nota inválida")
    }
    else if(nota >= 9.0) {
        println("Excelente")
    }
    else if(nota >= 7.0 && nota < 9.0) {
        println("Aprovado")
    }
    else if(nota >= 5.0 && nota < 7.0) {
        println("Recuperação")
    }
    else{
        println("Reprovado")
    }
}