package com.example.botmarcianojp

class MarcianoAvancado : Marciano() {
    fun responda(comando: String, oper1: Double?, oper2: Double?): String {
        if (oper1 != null && oper2 != null) {
            val res = when (comando.lowercase()) {
                "some" -> oper1 + oper2
                "subtraia" -> oper1 - oper2
                "multiplique" -> oper1 * oper2
                "divida" -> if (oper2 != 0.0) oper1 / oper2 else return "Não posso dividir por zero."
                else -> return "Operação desconhecida."
            }
            return "Essa eu sei. $res"
        } else {
            return super.responda(comando)
        }
    }
}
