package smartpark.ppf.mdl

import smartpark.ppf.mdl.TipoVeiculo

/* Class para representar Veiculo */

data class Veiculo(
  val id: Int,
  val cadastroId: Int,
  val nome: String,
  val placa: String,
  val marca: String,
  val tipo: TipoVeiculo,
  val ativo: Boolean
)