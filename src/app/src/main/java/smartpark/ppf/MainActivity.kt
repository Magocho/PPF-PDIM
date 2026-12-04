package smartpark.ppf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.room.Room
import kotlinx.coroutines.launch
import smartpark.ppf.ctrl.ClienteCtrl
import smartpark.ppf.ui.theme.PPFTheme

import smartpark.ppf.telas.LoginTela
import smartpark.ppf.telas.ClienteTela
import smartpark.ppf.ctrl.LoginCtrl
import smartpark.ppf.db.Db
import smartpark.ppf.mdl.Cadastro
import smartpark.ppf.telas.AdminTela

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = Room.databaseBuilder(
            applicationContext,
            Db::class.java,
            "ppf.db"
        ).build()

        val loginCtrl = LoginCtrl(db.cadastroDao())
        val clienteCtrl = ClienteCtrl(db.veiculoDao())

        setContent {
            PPFTheme {
                var conta by remember { mutableStateOf<Cadastro?>(null) }
                var criarConta by remember { mutableStateOf(false) }
                val scope = rememberCoroutineScope()
                val aux = conta

                var dbOk by remember { mutableStateOf(true) }
                // Initial database setup
                LaunchedEffect(Unit) {
                    db.cadastroDao().inserirTodos(listOf(
                        Cadastro(1, "SLteste", "teste@email.com",
                            "123", ativo = true, admin = false),
                        Cadastro(2, pront = "SLadmin", email = "admin@email.com",
                            senha = "admin123", ativo = true, admin = true)
                        )
                    )
                    dbOk = false
                }

                if(dbOk) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator() }
                } else if(aux == null) {
                    if (criarConta) {
                        CriarContaTela(
                            funcCadastrar = { cadastro ->
                                // TODO: Save cadastro using your controller
                                criarConta = false
                            }
                        )
                    } else {
                        LoginTela(
                            loginCtrl = { pront, senha ->
                                scope.launch { conta = loginCtrl.login(pront, senha) }
                            },
                            telaCriarConta = { criarConta = true }
                        )
                    }
                } else {
                    if(aux.admin) {
                        AdminTela(funcSair = { conta = null })
                    } else {
                        ClienteTela(aux, clienteCtrl, funcSair = { conta = null })
                    }
                }
            }
        }
    }
}