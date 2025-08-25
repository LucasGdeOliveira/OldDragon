package org.olddragon  //o programa pode trocar o modo de geração sem mudar o resto do código.

class AdventurerAttributeGenerator : AtributoGenerator {
    override fun generate(): Atributo {
        println("Distribuindo 75 pontos para os atributos (FOR, DES, CON, INT, SAB, CAR) no método Aventureiro.")
        println("Cada atributo deve ter um valor entre 3 e 18. Você tem 75 pontos para distribuir.")

        val attributeNames = listOf("FOR", "DES", "CON", "INT", "SAB", "CAR")
        val assignedScores = mutableMapOf<String, Int>()
        var remainingPoints = 75

        for (attrName in attributeNames) {
            var valid = false
            while (!valid) {
                println("Pontos restantes: $remainingPoints")
                print("Digite o valor para $attrName (3-18): ")
                val input = readLine()?.toIntOrNull()
                if (input != null && input >= 3 && input <= 18) {
                    val currentTotal = assignedScores.values.sum() + input
                    if (currentTotal <= 75) {
                        assignedScores[attrName] = input
                        remainingPoints = 75 - currentTotal
                        valid = true
                    } else {
                        println("A soma dos atributos excede 75 pontos. Tente um valor menor.")
                    }
                } else {
                    println("Valor inválido. Digite um número entre 3 e 18.")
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
