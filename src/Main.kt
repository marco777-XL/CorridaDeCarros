fun main() {

    // Criando pilotos
    val piloto1 = Piloto("Ayrton", 34, 95)
    val piloto2 = Piloto("Lewis", 38, 90)
    val piloto3 = Piloto("Max", 26, 92)

    // Criando carros
    val carro1 = Carro("Ferrari", 200, 80, 70, 100, 20, 85, piloto1)
    val carro2 = Carro("Mercedes", 195, 85, 75, 100, 18, 80, piloto2)
    val carro3 = Carro("Red Bull", 198, 88, 72, 100, 19, 82, piloto3)

    // Lista de carros
    val listaCarros = mutableListOf(carro1, carro2, carro3)

    // Criando pista
    val pista = Pista("Interlagos", listaCarros, 10, "Ensolarado")

    // Exibir placar
    pista.exibirPlacar()
}