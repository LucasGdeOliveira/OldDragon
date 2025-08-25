package org.olddragon

data class Atributo(
    val forca: Int,
    val destreza: Int,
    val constituicao: Int,
    val inteligencia: Int,
    val sabedoria: Int,
    val carisma: Int
) {
    override fun toString(): String {
        return "FORÇA: $forca, DESTREZA: $destreza, CONSTITUIÇÃO: $constituicao, INTELIGÊNCIA: $inteligencia, SABEDORIA: $sabedoria, CARISMA: $carisma"
    }
}
