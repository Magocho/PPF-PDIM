package smartpark.ppf.mdl

/* Class para representar Cadastro */

data class Cadastro(
  val id: Int,
  val pront: String,
  val email: String,
  val senha: String,
  val ativo: Boolean,
  val admin: Boolean
)