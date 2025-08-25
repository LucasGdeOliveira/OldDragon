package org.olddragon

fun main() {
    // Instanciando Raças
    val humano = Raca("Humano", 0, 0, 0, 0, 0, 0, emptyList())
    val elfo = Raca("Elfo", 0, 1, -1, 0, 0, 0, listOf("Infravisão", "Resistência a Magia", "Detectar Portas Secretas", "Imunidade a Paralisia"))
    val anao = Raca("Anão", 0, -1, 1, 0, 0, 0, listOf("Infravisão", "Resistência a Venenos", "Detectar Armadilhas e Construções"))
    val halfling = Raca("Halfling", -1, 1, 0, 0, 0, 0, listOf("Sorte", "Esconder-se", "Pequeno"))

    val racas = mapOf(
        1 to humano,
        2 to elfo,
        3 to anao,
        4 to halfling
    )

    // Instanciando Classes
    val guerreiro = Classe("Guerreiro", 8, 1, listOf("Todas"), listOf("Todas"), listOf("Especialização em Armas", "Ataques Múltiplos", "Grito de Guerra"))
    val clerigo = Classe("Clérigo", 6, 0, listOf("Leves", "Médias", "Escudos"), listOf("Contundentes"), listOf("Afastar Mortos-Vivos", "Magias Divinas"), mapOf(1 to 1))
    val ladrao = Classe("Ladrão", 4, 0, listOf("Leves"), listOf("Pequenas"), listOf("Talentos de Ladrão", "Ataque Furtivo"))
    val mago = Classe("Mago", 4, 0, listOf("Nenhuma"), listOf("Simples"), listOf("Magias Arcanas", "Grimório", "Memorização de Magias"), mapOf(1 to 2))

    val classes = mapOf(
        1 to guerreiro,
        2 to clerigo,
        3 to ladrao,
        4 to mago
    )

    println("Bem-vindo ao Criador de Personagens Old Dragon!")

    // 1. Escolha da estratégia de geração de atributos
    println("\nEscolha a estratégia de geração de atributos:")
    println("1. Clássica (3d6 em ordem)")
    println("2. Heróica (4d6, descarta o menor, livre distribuição)")
    println("3. Aventureiro (75 pontos para distribuir, máx 18 por atributo)")
    print("Sua escolha: ")

    val generatorChoice = readLine()?.toIntOrNull()
    val attributeGenerator: AtributoGenerator = when (generatorChoice) {
        1 -> ClassicAttributeGenerator()
        2 -> HeroicAttributeGenerator()
        3 -> AdventurerAttributeGenerator()
        else -> {
            println("Escolha inválida. Usando estratégia Clássica por padrão.")
            ClassicAttributeGenerator()
        }
    }

    val atributosGerados = attributeGenerator.generate()

    // 2. Escolha da Raça
    println("\nEscolha a Raça do personagem:")
    racas.forEach { (key, value) -> println("$key. ${value.nome}") }
    print("Sua escolha: ")
    val racaChoice = readLine()?.toIntOrNull()
    val racaEscolhida = racas[racaChoice] ?: humano

    // 3. Escolha da Classe
    println("\nEscolha a Classe do personagem:")
    classes.forEach { (key, value) -> println("$key. ${value.nome}") }
    print("Sua escolha: ")
    val classeChoice = readLine()?.toIntOrNull()
    val classeEscolhida = classes[classeChoice] ?: guerreiro

    // 4. Nome do Personagem
    print("\nDigite o nome do personagem: ")
    val nomePersonagem = readLine()?.trim()?.takeIf { it.isNotBlank() } ?: "Personagem Sem Nome"

    // Equipamento inicial simplificado
    val equipamentoInicial = when (classeEscolhida.nome) {
        "Guerreiro" -> listOf("Armadura de Placas", "Escudo", "Espada Longa", "Mochila", "tochas (6)", "odre", "pederneira", "rações de viagem (7 dias)")
        "Clérigo" -> listOf("Cota de Malha", "Escudo", "Maça", "Símbolo sagrado", "mochila", "tochas (6)", "odre", "pederneira", "rações de viagem (7 dias)")
        "Ladrão" -> listOf("Armadura de Couro", "Adaga", "Ferramentas de ladrão", "mochila", "tochas (6)", "odre", "pederneira", "rações de viagem (7 dias)")
        "Mago" -> listOf("Adaga", "Grimório", "mochila", "tochas (6)", "odre", "pederneira", "rações de viagem (7 dias)")
        else -> emptyList()
    }

    val personagemFinal = Personagem(
        nome = nomePersonagem,
        raca = racaEscolhida,
        classe = classeEscolhida,
        nivel = 1,
        atributosBase = atributosGerados,
        equipamento = equipamentoInicial,
        pvIniciais = classeEscolhida.pvDado
    )

    println("\n" + "=".repeat(40))
    println("RELATÓRIO DO PERSONAGEM CRIADO")
    println("=".repeat(40))
    println(personagemFinal)
    println("=".repeat(40))
}
