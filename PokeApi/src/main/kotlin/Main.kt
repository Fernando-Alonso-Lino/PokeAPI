import com.google.gson.Gson
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.util.Scanner

fun main(){

    val leitor = Scanner(System.`in`)
    print("Digite um ID: ")
    val buscador = leitor.nextInt()

    val client: HttpClient = HttpClient.newHttpClient()
    val request = HttpRequest.newBuilder()
        .uri(URI.create("https://pokeapi.co/api/v2/pokemon/$buscador"))
        .build()

    val response = client.send( request, HttpResponse.BodyHandlers.ofString())
    val dados = response.body()

    val gson = Gson()

    val buscaAPI = gson.fromJson(dados, Informacoes::class.java)

    val meuPokemon_1 = Pokemon(nome = buscaAPI.name, habilidades = buscaAPI .abilities, experiencia = buscaAPI.base_experience)

    println(meuPokemon_1)
    println("----------")

    print("Digite outro ID: ")
    val buscador2 = leitor.nextInt()

    val request2 = HttpRequest.newBuilder()
        .uri(URI.create("https://pokeapi.co/api/v2/pokemon/$buscador2"))
        .build()

    val response2 = client.send(request2, HttpResponse.BodyHandlers.ofString())
    val dados2 = response2.body()
    val buscaAPI2 = gson.fromJson(dados2, Informacoes::class.java)
    val meuPokemon_2 = Pokemon(nome = buscaAPI2.name, habilidades = buscaAPI2.abilities, experiencia = buscaAPI2.base_experience)


    println(meuPokemon_2)
    println("----------")

    val vencedor = if (meuPokemon_1.experiencia > meuPokemon_2.experiencia) {
        meuPokemon_1
    } else if (meuPokemon_2.experiencia > meuPokemon_1.experiencia) {
        meuPokemon_2
    } else {
        null
    }

    if (vencedor != null) {
        println("O vencedor é ${vencedor.nome} com ${vencedor.experiencia} de XP!")
    } else {
        println("Empate! Ambos possuem ${meuPokemon_1.experiencia} de XP.")
    }
    val Habilidades1 = meuPokemon_1.habilidades.size
    val Habilidades2 = meuPokemon_2.habilidades.size


    val forcaHabilidades1 = meuPokemon_1.experiencia + meuPokemon_1.habilidades.sumOf { it.ability.name.length }
    val forcaHabilidades2 = meuPokemon_2.experiencia + meuPokemon_2.habilidades.sumOf { it.ability.name.length }

    println("===== Análise do Campo de Batalha =====")
    println("${meuPokemon_1.nome.uppercase()} possui $Habilidades1 habilidade(s) (Poder de Ataque: $forcaHabilidades1)")
    println("${meuPokemon_2.nome.uppercase()} possui $Habilidades2 habilidade(s) (Poder de Ataque: $forcaHabilidades2)")
    println("----------------------------------------")


    if (Habilidades1 > Habilidades2) {
        println("🏆 VENCEDOR: ${meuPokemon_1.nome.uppercase()}!")
        println("Motivo: Possui maior quantidade de habilidades em combate ($Habilidades1 contra $Habilidades2).")
    }
    else if (Habilidades2 > Habilidades1) {
        println("🏆 VENCEDOR: ${meuPokemon_2.nome.uppercase()}!")
        println("Motivo: Possui maior quantidade de habilidades em combate ($Habilidades2 contra $Habilidades1).")
    }

    else {
        println("Empate na quantidade de técnicas! Avaliando a força das habilidades...")

        if (forcaHabilidades1 > forcaHabilidades2) {
            println("🏆 VENCEDOR: ${meuPokemon_1.nome.uppercase()}!")
            println("Motivo: Suas habilidades combinadas demonstraram maior poder destrutivo ($forcaHabilidades1 vs $forcaHabilidades2).")
        } else if (forcaHabilidades2 > forcaHabilidades1) {
            println("🏆 VENCEDOR: ${meuPokemon_2.nome.uppercase()}!")
            println("Motivo: Suas habilidades combinadas demonstraram maior poder destrutivo ($forcaHabilidades2 vs $forcaHabilidades1).")
        } else {
            println("🤝 EMPATE ABSOLUTO! Ambos os Pokémon possuem a mesma quantidade e intensidade de habilidades.")
        }
    }

}

