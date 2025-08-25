package org.olddragon

class Personagem(
    val nome: String,
    val raca: Raca,
    val classe: Classe,
    val nivel: Int,
    val atributosBase: Atributo,
    val equipamento: List<String>,
    val pvIniciais: Int
) {
    val atributosFinais: Atributo
    val pvTotal: Int
    val ca: Int
    val ba: Int
    val jp: Map<String, Int>

    init {
        atributosFinais = calcularAtributosFinais()
        pvTotal = calcularPvTotal()
        ca = calcularCa()
        ba = calcularBa()
        jp = calcularJp()
    }

    private fun calcularAtributosFinais(): Atributo {
        val forca = atributosBase.forca + raca.bonusFor
        val destreza = atributosBase.destreza + raca.bonusDes
        val constituicao = atributosBase.constituicao + raca.bonusCon
        val inteligencia = atributosBase.inteligencia + raca.bonusInt
        val sabedoria = atributosBase.sabedoria + raca.bonusSab
        val carisma = atributosBase.carisma + raca.bonusCar
        return Atributo(forca, destreza, constituicao, inteligencia, sabedoria, carisma)
    }

    private fun calcularModificadorAtributo(valorAtributo: Int): Int {
        return when {
            valorAtributo >= 18 -> 3
            valorAtributo >= 16 -> 2
            valorAtributo >= 13 -> 1
            valorAtributo >= 9 -> 0
            valorAtributo >= 6 -> -1
            valorAtributo >= 3 -> -2
            else -> -3
        }
    }

    private fun calcularPvTotal(): Int {
        val modCon = calcularModificadorAtributo(atributosFinais.constituicao)
        return classe.pvDado + modCon
    }

    private fun calcularCa(): Int {
        var caBase = 10
        val modDes = calcularModificadorAtributo(atributosFinais.destreza)
        var armaduraCa = 0
        var escudoCa = 0

        for (item in equipamento) {
            when {
                "Armadura de Placas" in item -> armaduraCa = 5
                "Cota de Malha" in item -> armaduraCa = 4
                "Armadura de Couro" in item -> armaduraCa = 1
                "Escudo" in item -> escudoCa = 1
            }
        }
        return caBase + modDes + armaduraCa + escudoCa
    }

    private fun calcularBa(): Int {
        val modFor = calcularModificadorAtributo(atributosFinais.forca)
        return classe.baInicial + modFor
    }

    private fun calcularJp(): Map<String, Int> {
        val modDes = calcularModificadorAtributo(atributosFinais.destreza)
        val modCon = calcularModificadorAtributo(atributosFinais.constituicao)
        val modSab = calcularModificadorAtributo(atributosFinais.sabedoria)

        val jpBaseDes = 15
        val jpBaseCon = 14
        val jpBaseSab = 13

        var bonusJpRacial = 0
        if ("Sorte" in raca.habilidadesRaciais) bonusJpRacial += 1
        if ("Resistência a Magia" in raca.habilidadesRaciais) bonusJpRacial += 2
        if ("Resistência a Venenos" in raca.habilidadesRaciais) bonusJpRacial += 2

        return mapOf(
            "JPD" to jpBaseDes + modDes + bonusJpRacial,
            "JPC" to jpBaseCon + modCon + bonusJpRacial,
            "JPS" to jpBaseSab + modSab + bonusJpRacial
        )
    }

    override fun toString(): String {
        return """
Nome: $nome
Raça: ${raca.nome}
Classe: ${classe.nome}
Nível: $nivel
Atributos Finais: $atributosFinais
PV Total: $pvTotal
CA: $ca
BA: $ba
JP: $jp
Habilidades Raciais: ${raca.habilidadesRaciais.joinToString(", ")}
Habilidades de Classe: ${classe.habilidadesClasse.joinToString(", ")}
Equipamento: ${equipamento.joinToString(", ")}
        """.trimIndent()
    }
}
