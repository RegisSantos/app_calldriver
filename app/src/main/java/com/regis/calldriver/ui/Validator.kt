package com.regis.calldriver.util

object Validator {

    /**
     * Valida o e-mail de acordo com as regras do CallDriver:
     * - Mínimo 6 caracteres
     * - Deve conter '@' e '.com' (em ordem correta)
     * - No mínimo 2 letras entre o '@' e o '.com'
     */
    fun isValidEmail(email: String): Boolean {
        if (email.length < 6) return false
        if (!email.contains("@") || !email.contains(".com")) return false

        val atIndex = email.indexOf("@")
        val comIndex = email.indexOf(".com")

        // Garante que o '@' vem antes do '.com'
        if (atIndex >= comIndex) return false

        // Extrai o texto que ficou entre o '@' e o '.com'
        val entreAtECom = email.substring(atIndex + 1, comIndex)

        // Conta quantas letras existem nesse intervalo
        val quantidadeLetras = entreAtECom.count { it.isLetter() }

        return quantidadeLetras >= 2
    }

    /**
     * Valida a senha:
     * - Mínimo 6 caracteres
     */
    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }
}