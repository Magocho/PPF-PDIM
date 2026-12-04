package smartpark.ppf.db.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import smartpark.ppf.mdl.Cadastro

@Dao
interface CadastroDao {
  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun inserirTodos(cadastros: List<Cadastro>)

  @Insert
  suspend fun inserir(cadastro: Cadastro): Long

  @Query("""
        SELECT * FROM cadastros
        WHERE pront = :pront
        AND senha = :senha
        AND ativo = 1
        LIMIT 1
    """)
  suspend fun login(pront: String, senha: String): Cadastro?

  @Query("SELECT * FROM cadastros WHERE pront = :pront LIMIT 1")
  suspend fun buscarPorPront(pront: String): Cadastro?

  @Query("SELECT * FROM cadastros")
  fun listarTodos(): Flow<List<Cadastro>>
}