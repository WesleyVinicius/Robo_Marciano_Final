package com.example.robomarcianoapp

interface AcaoPersonalizada { fun executar() }

open class RoboMarciano {
    open fun responda(frase: String): String {
        val texto = frase.trim()
        if (texto.isEmpty()) return "Não me incomode"
        val isPergunta = texto.endsWith("?")
        val temGrito = texto.split(Regex("\\W+")).any { it.length >= 2 && it == it.uppercase() && it.matches(Regex(".*[A-ZÁÉÍÓÚÂÊÎÔÛÃÕÇ].*")) }
        val temEu = texto.contains(Regex("\\beu\\b", RegexOption.IGNORE_CASE))

        if (isPergunta && temGrito) return "Relaxa, eu sei o que estou fazendo!"
        if (temGrito) return "Opa! Calma aí!"
        if (isPergunta) return "Certamente"
        if (temEu) return "A responsabilidade é sua"
        return "Tudo bem, como quiser"
    }
}

open class RoboMarcianoAvancado : RoboMarciano() {
    fun responda(operacao: String, a: Double, b: Double): String {
        val resultado = when (operacao.lowercase()) {
            "some" -> a + b
            "subtraia" -> a - b
            "multiplique" -> a * b
            "divida" -> if (b != 0.0) a / b else return "Essa eu sei, mas não posso dividir por zero!"
            else -> return "Essa operação eu não conheço."
        }
        val formatoFinal = if (resultado % 1 == 0.0) resultado.toInt() else resultado
        return "Essa eu sei, $formatoFinal"
    }
}

class RoboMarcianoPremium(private val acao: AcaoPersonalizada) : RoboMarcianoAvancado() {
    override fun responda(frase: String): String {
        if (frase.contains(Regex("\\bagir\\b", RegexOption.IGNORE_CASE))) {
            acao.executar()
            return "É pra já!"
        }
        return super.responda(frase)
    }
}