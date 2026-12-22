// Crie um programa que peça ao usuário uma quantidade total de **minutos** (número inteiro, por exemplo: `135`).
// Usando apenas **divisão inteira (`/`)** e **resto da divisão (`%`)**, calcule e exiba quantas **horas inteiras** e quantos **minutos restantes** existem nesse total.
// - *Exemplo de entrada:* `135`
// - *Exemplo de saída:* `"135 minutos equivalem a 2 hora(s) e 15 minuto(s)."`

fun main(){
    print("Adicione a quantidade de minutos para converter em horas: ")
    val minutos = readln().toInt()
    val horas =  minutos / 60
    val minuto = minutos % 60
    println("$minutos minutos equivalem a $horas hora(s) e $minuto minuto(s)")
}