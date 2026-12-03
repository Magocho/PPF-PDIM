package smartpark.ppf.ctrl

import smartpark.ppf.mdl.Cadastro

class LoginCtrl {

  //
  private val cadastros = listOf(
    Cadastro(1, "12345", "teste@email.com",
      "123", true, false),
    Cadastro(
      2, "admin", "admin@email.com",
      "admin123", true, true)
  )

  fun login(pront: String, senha: String): Cadastro? {
    return cadastros.find {
      it.pront == pront && it.senha == senha && it.ativo
    }
  }
}