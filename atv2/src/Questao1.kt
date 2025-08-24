fun main() {
    val func1 = Funcionario("Jean", listOf("TI", "RH"), 8, 18)
    val func2 = Funcionario("Carlos", listOf("Financeiro"), 9, 17)

    func1.autenticar()
    println("${func1.nome} pode acessar TI às 10h? ${func1.podeAcessar("TI", 10)}")   // true
    println("${func1.nome} pode acessar Financeiro às 10h? ${func1.podeAcessar("Financeiro", 10)}") // false

    println("${func2.nome} pode acessar Financeiro às 16h? ${func2.podeAcessar("Financeiro", 16)}") // false (não autenticado)
    func2.autenticar()
    println("${func2.nome} pode acessar Financeiro às 16h? ${func2.podeAcessar("Financeiro", 16)}") // true
    println("${func2.nome} pode acessar Financeiro às 18h? ${func2.podeAcessar("Financeiro", 18)}") // false (fora do horário)
}

class Funcionario(
    val nome: String,
    val salas: List<String>,
    var horTrabEntrada: Int,
    var horTrabSaida: Int
) {
    private var autenticado: Boolean = false

    fun autenticar() {
        autenticado = true
    }

    fun deslogar() {
        autenticado = false
    }

    fun podeAcessar(sala: String, horarioAtual: Int): Boolean {
        return autenticado &&
               salas.contains(sala) &&
               (horarioAtual in horTrabEntrada..horTrabSaida)
    }
}
