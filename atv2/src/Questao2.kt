fun main() {
    // Testes básicos
    val port1 = PortaAND(false, true)
    println("AND(false, true) = ${port1.calcular()}")

    val port2 = PortaOR(false, true)
    println("OR(false, true) = ${port2.calcular()}")

    val port3 = PortaNOT(false)
    println("NOT(false) = ${port3.calcular()}")

    // Agora o circuito: NOT((A AND B) OR C)
    val A = true
    val B = false
    val C = true

    val and1 = PortaAND(A, B)
    val or1 = PortaOR(and1.calcular(), C)
    val not1 = PortaNOT(or1.calcular())

    println("Saída final (A=$A, B=$B, C=$C): ${not1.calcular()}") // Esperado: false

    // Segunda combinação de teste
    val and2 = PortaAND(true, true)
    val or2 = PortaOR(and2.calcular(), false)
    val not2 = PortaNOT(or2.calcular())

    println("Saída final (A=true, B=true, C=false): ${not2.calcular()}") // Esperado: false
}

abstract class PortaLogica {
    abstract fun calcular(): Boolean
}

class PortaAND(private val A: Boolean, private val B: Boolean) : PortaLogica() {
    override fun calcular(): Boolean = A && B
}

class PortaOR(private val A: Boolean, private val B: Boolean) : PortaLogica() {
    override fun calcular(): Boolean = A || B
}

class PortaNOT(private val A: Boolean) : PortaLogica() {
    override fun calcular(): Boolean = !A
}
