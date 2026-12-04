package smartpark.ppf.db.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import smartpark.ppf.mdl.Veiculo

@Dao
interface VeiculoDao {

  @Insert
  suspend fun inserir(veiculo: Veiculo): Long

  @Update
  suspend fun atualizar(veiculo: Veiculo)

  @Delete
  suspend fun excluir(veiculo: Veiculo)

  @Query("""
        SELECT * FROM veiculos
        WHERE cadastroId = :cadastroId
    """)
  fun listarPorCadastro(cadastroId: Int): Flow<List<Veiculo>>

  @Query("SELECT * FROM veiculos WHERE placa = :placa LIMIT 1")
  suspend fun buscarPorPlaca(placa: String): Veiculo?
}