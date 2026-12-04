package smartpark.ppf.ctrl

import smartpark.ppf.db.dao.VeiculoDao
import smartpark.ppf.mdl.Veiculo

class ClienteCtrl( private val veiculoDao: VeiculoDao ) {
  fun getListVeiculo(cadastroId: Int) = veiculoDao.listarPorCadastro(cadastroId)

  suspend fun cadastrar(veiculo: Veiculo) {
    veiculoDao.inserir(veiculo)
  }

  suspend fun editar(veiculo: Veiculo) {
    veiculoDao.atualizar(veiculo)
  }

  suspend fun excluir(veiculo: Veiculo) {
    veiculoDao.excluir(veiculo)
  }
}