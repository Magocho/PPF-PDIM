package smartpark.ppf.telas

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import smartpark.ppf.mdl.Veiculo
import smartpark.ppf.mdl.TipoVeiculo

@Composable
fun CriarVeiculoTela( cadastroId: Int, funcCadastrar: (Veiculo) -> Unit, funcVoltar: () -> Unit ) {
  var nome by remember { mutableStateOf("") }
  var placa by remember { mutableStateOf("") }
  var marca by remember { mutableStateOf("") }
  var tipoSelecionado by remember { mutableStateOf(TipoVeiculo.CARRO) }

  Column(
    modifier = Modifier.fillMaxSize().padding(24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
  ) {
    Text(
      text = "Registrar Veículo",
      style = MaterialTheme.typography.headlineMedium
    )

    Spacer(modifier = Modifier.height(24.dp))

    OutlinedTextField(
      value = nome,
      onValueChange = { nome = it },
      label = { Text("Nome do carro") },
      modifier = Modifier.fillMaxWidth(),
      singleLine = true
    )

    Spacer(modifier = Modifier.height(12.dp))

    OutlinedTextField(
      value = placa,
      onValueChange = { placa = it.uppercase() },
      label = { Text("Placa") },
      modifier = Modifier.fillMaxWidth(),
      singleLine = true
    )

    Spacer(modifier = Modifier.height(12.dp))

    OutlinedTextField(
      value = marca,
      onValueChange = { marca = it },
      label = { Text("Marca") },
      modifier = Modifier.fillMaxWidth(),
      singleLine = true
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
      text = "Tipo de Veículo",
      style = MaterialTheme.typography.titleMedium
    )

    TipoVeiculo.entries.forEach { tipo ->
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
      ) {
        RadioButton(
          selected = tipoSelecionado == tipo,
          onClick = { tipoSelecionado = tipo }
        )

        Text(tipo.name)
      }
    }

    Spacer(modifier = Modifier.height(24.dp))

    Button(
      onClick = {
        val veiculo = Veiculo(id = 0, cadastroId = cadastroId, nome = nome,
          placa = placa, marca = marca, tipo = tipoSelecionado, ativo = true)

        funcCadastrar(veiculo)
      },
      modifier = Modifier.fillMaxWidth(),
      enabled = nome.isNotBlank() && placa.isNotBlank() && marca.isNotBlank()
    ) { Text("Cadastrar Veículo") }

    TextButton( onClick = funcVoltar) { Text("Voltar") }
  }
}