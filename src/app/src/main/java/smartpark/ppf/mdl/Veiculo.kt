package smartpark.ppf.mdl

import smartpark.ppf.mdl.TipoVeiculo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

/* Class para representar Veiculo */

@Entity(
  tableName = "veiculos",
  foreignKeys = [
    ForeignKey(
      entity = Cadastro::class,
      parentColumns = ["id"],
      childColumns = ["cadastroId"],
      onDelete = ForeignKey.CASCADE
    )
  ],
  indices = [Index("cadastroId")]
)
data class Veiculo(
  @PrimaryKey(autoGenerate = true)
  val id: Int,
  val cadastroId: Int,
  val nome: String,
  val placa: String,
  val marca: String,
  val tipo: TipoVeiculo,
  val ativo: Boolean
)