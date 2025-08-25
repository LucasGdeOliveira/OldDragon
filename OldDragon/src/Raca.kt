package org.olddragon

data class Raca(
    val nome: String,
    val bonusFor: Int,
    val bonusDes: Int,
    val bonusCon: Int,
    val bonusInt: Int,
    val bonusSab: Int,
    val bonusCar: Int,
    val habilidadesRaciais: List<String>
) {
    override fun toString(): String {
        return nome
    }
}
