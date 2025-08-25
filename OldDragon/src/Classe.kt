package org.olddragon

data class Classe(
    val nome: String,
    val pvDado: Int,
    val baInicial: Int,
    val armadurasPermitidas: List<String>,
    val armasPermitidas: List<String>,
    val habilidadesClasse: List<String>,
    val magiasPorNivel: Map<Int, Int> = emptyMap()
) {
    override fun toString(): String {
        return nome
    }
}
