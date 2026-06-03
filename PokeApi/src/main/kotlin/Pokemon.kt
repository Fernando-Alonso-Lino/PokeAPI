data class Pokemon(
    val nome: String,
    val habilidades: List<ListaDeHabilidades>,
    val experiencia: Int
) {
    override fun toString(): String {
        println(nome.replaceFirstChar { it.uppercase() })
        println("----------")
        println("HABILIDADES: ")
        for (i in habilidades) {
            println(i.ability.name.replaceFirstChar { it.uppercase() })

        }
        println("experiencia: $experiencia")
        return ""
    }
}