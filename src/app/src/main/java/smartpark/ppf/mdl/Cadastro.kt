package smartpark.ppf.mdl

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index
/* Class para representar Cadastro */
@Entity(
  tableName = "cadastros",
  indices = [Index(value = ["pront"], unique = true)]
)
data class Cadastro(
  @PrimaryKey(autoGenerate = true)
  val id: Int = 0,
  val pront: String,
  val email: String,
  val senha: String,
  val ativo: Boolean,
  val admin: Boolean
)