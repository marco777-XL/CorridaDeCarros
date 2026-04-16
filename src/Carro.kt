class Carro(
    var modelo: String,
    var velocidade: Int,
    var aceleracao: Int,
    var freio: Int,
    var tanque: Int,
    var consumo: Int,
    var resistencia: Int,
    var piloto: Piloto
) {

    fun desempenho(): Int {
        // cálculo simples de desempenho
        return velocidade + aceleracao + resistencia + piloto.habilidade - consumo
    }
}