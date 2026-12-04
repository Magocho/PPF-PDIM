package smartpark.ppf.db

import androidx.room.TypeConverter
import smartpark.ppf.mdl.TipoVeiculo

class TipoVeiculoConverter {

  @TypeConverter
  fun fromTipo(tipo: TipoVeiculo): String {
    return tipo.name
  }

  @TypeConverter
  fun toTipo(valor: String): TipoVeiculo {
    return TipoVeiculo.valueOf(valor)
  }
}