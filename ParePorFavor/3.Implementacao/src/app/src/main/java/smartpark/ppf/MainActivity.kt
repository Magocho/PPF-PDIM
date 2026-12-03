package smartpark.ppf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import smartpark.ppf.ui.theme.PPFTheme

import smartpark.ppf.telas.LoginTela
import smartpark.ppf.telas.ClienteTela
import smartpark.ppf.ctrl.LoginCtrl
import smartpark.ppf.mdl.Cadastro
import smartpark.ppf.telas.AdminTela

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val loginCtrl = LoginCtrl()

        setContent {
            PPFTheme {
                var conta by remember { mutableStateOf<Cadastro?>(null) }
                var criarConta by remember { mutableStateOf(false) }

                val aux = conta

                if(aux == null) {
                    if (criarConta) {
                        CriarContaTela(
                            funcCadastrar = { cadastro ->
                                // TODO: Save cadastro using your controller
                                criarConta = false
                            }
                        )
                    } else {
                        LoginTela(
                            loginCtrl = { pront, senha -> conta = loginCtrl.login(pront, senha) },
                            telaCriarConta = { criarConta = true }
                        )
                    }
                } else {
                    if(aux.admin) {
                        AdminTela(funcSair = { conta = null })
                    } else {
                        ClienteTela(aux, funcSair = { conta = null })
                    }
                }
            }
        }
    }
}