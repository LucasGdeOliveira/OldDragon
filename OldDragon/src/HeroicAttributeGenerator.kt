package org.olddragon

import kotlin.random.Random

class HeroicAttributeGenerator : AtributoGenerator {
    private fun roll4d6DropLowest(): Int {
        val rolls = mutableListOf<Int>()
        repeat(4) { rolls.add(Random.nextInt(1, 7)) }
        rolls.sort()
        return rolls[1] + rolls[2] + rolls[3]
    }

    override fun generate(): Atributo {
        println("Gerando 6 valores para atributos no método Heróico (4d6, descarta o menor):")
        val scores = mutableListOf<Int>()
        repeat(6) { scores.add(roll4d6DropLowest()) }
        println("Valores gerados: ${scores.joinToString(", ")}")

        println("Por favor, distribua esses valores para os atributos (FOR, DES, CON, INT, SAB, CAR).")
        println("Você deve usar cada valor exatamente uma vez.")

        val assignedScores = mutableMapOf<String, Int>()
        val attributeNames = listOf("FOR", "DES", "CON", "INT", "SAB", "CAR")
        val availableScores = scores.toMutableList()

        for (attrName in attributeNames) {
            var valid = false
            while (!valid) {
                println("Valores disponíveis: ${availableScores.joinToString(", ")}")
                print("Escolha um valor para $attrName: ")
                val input = readLine()?.toIntOrNull()
                if (input != null && availableScores.remove(input)) {
                    assignedScores[attrName] = input
                    valid = true
                } else {
                    println("Valor inválido ou não disponível. Tente novamente.")
                }
            }
        }
        return Atributo(
            assignedScores["FOR"]!!,
            assignedScores["DES"]!!,
            assignedScores["CON"]!!,
            assignedScores["INT"]!!,
            assignedScores["SAB"]!!,
            assignedScores["CAR"]!!
        )
    }
}
