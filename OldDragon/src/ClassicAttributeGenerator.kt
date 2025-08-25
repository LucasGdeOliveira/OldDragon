package org.olddragon

import kotlin.random.Random

class ClassicAttributeGenerator : AtributoGenerator {
    private fun roll3d6(): Int {
        return Random.nextInt(1, 7) + Random.nextInt(1, 7) + Random.nextInt(1, 7)
    }

    override fun generate(): Atributo {
        println("Gerando atributos no método Clássico (3d6 em ordem):")
        val forca = roll3d6()
        val destreza = roll3d6()
        val constituicao = roll3d6()
        val inteligencia = roll3d6()
        val sabedoria = roll3d6()
        val carisma = roll3d6()
        println("FOR: $forca, DES: $destreza, CON: $constituicao, INT: $inteligencia, SAB: $sabedoria, CAR: $carisma")
        return Atributo(forca, destreza, constituicao, inteligencia, sabedoria, carisma)
    }
}
