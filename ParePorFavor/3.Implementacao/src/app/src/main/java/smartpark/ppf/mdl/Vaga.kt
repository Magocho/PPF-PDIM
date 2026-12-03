package smartpark.ppf.mdl

import smartpark.ppf.mdl.TipoVeiculo

/* Class para representar as vagas */

data class Vaga(
  val id: Int,
  val ocupada: Boolean,
  val tipoVaga: TipoVeiculo
)