package smartpark.ppf.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

import smartpark.ppf.db.dao.CadastroDao
import smartpark.ppf.db.dao.VeiculoDao
import smartpark.ppf.mdl.Cadastro
import smartpark.ppf.mdl.Veiculo

@Database(
  entities = [
    Cadastro::class,
    Veiculo::class
  ],
  version = 1,
  exportSchema = false
)
@TypeConverters(TipoVeiculoConverter::class)
abstract class Db : RoomDatabase() {

  abstract fun cadastroDao(): CadastroDao

  abstract fun veiculoDao(): VeiculoDao
}