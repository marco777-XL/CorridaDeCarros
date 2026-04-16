class Pista(
    var nome: String,
    var carros: MutableList<Carro>,
    var voltas: Int,
    var clima: String
) {

    fun calcularPosicoes(): List<Carro> {
        return carros.sortedByDescending { it.desempenho() }
    }

    fun exibirPlacar() {
        val ranking = calcularPosicoes()

        println("🏁 Resultado da corrida na pista $nome")
        println("Clima: $clima | Voltas: $voltas\n")

        for ((index, carro) in ranking.withIndex()) {
            println("${index + 1}º lugar: ${carro.piloto.nome} - ${carro.modelo} (Desempenho: ${carro.desempenho()})")
        }
    }
}