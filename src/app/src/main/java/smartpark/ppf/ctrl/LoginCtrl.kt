package smartpark.ppf.ctrl

import smartpark.ppf.db.dao.CadastroDao
import smartpark.ppf.mdl.Cadastro

class LoginCtrl( private val cadastroDao: CadastroDao) {
  suspend fun login(pront: String, senha: String): Cadastro? {
    return cadastroDao.login(pront, senha)
  }

  suspend fun buscarPorPront( pront: String): Cadastro? {
    return cadastroDao.buscarPorPront(pront)
  }
}