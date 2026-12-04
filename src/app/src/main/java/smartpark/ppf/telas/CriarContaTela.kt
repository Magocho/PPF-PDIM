package smartpark.ppf

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

import smartpark.ppf.mdl.Cadastro

@Composable
fun CriarContaTela( funcCadastrar: (Cadastro) -> Unit, funcVoltar: () -> Unit) {
  var pront by remember { mutableStateOf("") }
  var email by remember { mutableStateOf("") }
  var senha by remember { mutableStateOf("") }

  Column(modifier = Modifier.fillMaxSize().padding(24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
  ) {
    Text(
      text = "Criar Conta",
      style = MaterialTheme.typography.headlineMedium
    )

    Spacer(modifier = Modifier.height(24.dp))

    /* Prontuário */
    OutlinedTextField(
      value = pront,
      onValueChange = { pront = it },
      label = { Text("Prontuário") },
      modifier = Modifier.fillMaxWidth(),
      singleLine = true
    )

    Spacer(modifier = Modifier.height(12.dp))

    /* Email */
    OutlinedTextField(
      value = email,
      onValueChange = { email = it },
      label = { Text("Email") },
      modifier = Modifier.fillMaxWidth(),
      keyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.Email
      ),
      singleLine = true
    )

    Spacer(modifier = Modifier.height(12.dp))

    /* Senha */
    OutlinedTextField(
      value = senha,
      onValueChange = { senha = it },
      label = { Text("Senha") },
      modifier = Modifier.fillMaxWidth(),
      visualTransformation = PasswordVisualTransformation(),
      keyboardOptions = KeyboardOptions(
        keyboardType = KeyboardType.Password
      ),
      singleLine = true
    )

    Spacer(modifier = Modifier.height(24.dp))

    Button(
      onClick = {
        val cadastro = Cadastro(id = 0, pront = pront,
          email = email, senha = senha, false, false
        )
        funcCadastrar(cadastro)
      },
      modifier = Modifier.fillMaxWidth()
    ) {
      Text("Criar Conta")
    }

    TextButton(
      onClick = { funcVoltar() }
    ) {
      Text(text = "Sair",
        color = Color(0xFF30104A)
      )
    }
  }
}