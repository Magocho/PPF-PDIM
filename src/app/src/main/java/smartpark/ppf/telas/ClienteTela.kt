package smartpark.ppf.telas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.*
import androidx.compose.material3.SecureTextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.lazy.items

import smartpark.ppf.mdl.Veiculo
import smartpark.ppf.mdl.TipoVeiculo

@Composable
fun ClienteTela(funcSair: () -> Unit) {
  // TODO
  // Call ClienteCtrl -> getListVeiculo()

  // tmp
  var vrums by remember {
    mutableStateOf(
      listOf(
        Veiculo(1, 1, "Fusca","B12312", "KIA", TipoVeiculo.CARRO, true),
        Veiculo(2, 1, "MOTO","A12312", "Honda", TipoVeiculo.MOTO, true)
      )
    )
  }

  var veiculoSelecionado by remember {
    mutableStateOf<Veiculo?>(null)
  }

  Column(
    modifier = Modifier.fillMaxSize().padding(24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.End
    ) {
      TextButton(
        onClick = funcSair
      ) {
        Text(
          text = "Sair",
          color = Color(0xFF30104A)
        )
      }
    }

    Spacer(modifier = Modifier.height(10.dp))

    /* Cabeçalho bonito! */
    Row(modifier = Modifier.fillMaxWidth()) {
      Text(text = "Meus Veículos", style = MaterialTheme.typography.headlineMedium)

      Spacer(modifier = Modifier.weight(1f))

      /* Adicionar Veiculo */
      Button(
        onClick = { },
        shape = RoundedCornerShape(4.dp)
      ) { Text("Adicionar (+)") }
    }

    HorizontalDivider(
      modifier = Modifier.padding(vertical = 16.dp),
      thickness = 1.dp,
      color = Color.LightGray
    )

    Spacer(modifier = Modifier.height(10.dp))
    /* Lista de Veiculo */
    LazyColumn(
      modifier = Modifier.fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      /* Plano original, ao clicar no cartão,
       * retornar um pop up com o qr code e dados... */
      items(vrums, key = { it.id }) { vrum ->
        Card(
          onClick = { veiculoSelecionado = vrum },
          modifier = Modifier.fillMaxWidth(),
          shape = RoundedCornerShape(
            topStart = 0.dp,
            bottomStart = 0.dp,
            topEnd = 12.dp,
            bottomEnd = 12.dp
          ),
          elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
          )
        ) {
          Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            /* Decoração.. Pensei em Ticket de trem, muito Railroad Tycoon3  */
            Box(
              modifier = Modifier
                .width(4.dp)
                .fillMaxHeight()
                .background(Color(0xFF30104A))
            )

            // Cartões copiei daqui:
            /* https://developer.android.com/develop/ui/compose/components/card */
            Column(modifier = Modifier.padding(16.dp)) {

              Row(modifier = Modifier.fillMaxWidth()) {
                Box(
                  modifier = Modifier.size(36.dp)
                    .background(
                      Color(0xFF30104A),
                      RoundedCornerShape(14.dp)
                    ),
                  contentAlignment = Alignment.Center
                ) {
                  Text(
                    text = when (vrum.tipo) {
                      TipoVeiculo.CARRO -> "C"
                      TipoVeiculo.MOTO -> "M"
                      TipoVeiculo.ELETRICO -> "E"
                      TipoVeiculo.BICICLETA -> "B"
                    },
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                  )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                  verticalArrangement = Arrangement.Center
                ) {
                  Text(
                    text = vrum.placa,
                    style = MaterialTheme.typography.titleMedium
                  )

                  Row() {
                    Text(
                      text = vrum.nome + " (" + vrum.marca + ")",
                      style = MaterialTheme.typography.bodyMedium
                    )
                  }
                }
              }

              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
              ) {

                TextButton(
                  onClick = { }
                ) {
                  Text(
                    "Editar",
                    color = Color(0xFF30104A)
                  )
                }

                TextButton(
                  onClick = {
                    vrums = vrums.filter {
                      it.id != vrum.id
                    }
                  }
                ) {
                  Text(
                    "Excluir",
                    color = Color.Red
                  )
                }
              }
            }
          }
        }
      }
    }

    /* Pop up */
    // TODO adicionar qr code
    veiculoSelecionado?.let { vrum ->
      AlertDialog(
        onDismissRequest = { veiculoSelecionado = null },
        title = { Text("${vrum.placa}") },
        text = {
          Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
          ) {
            Text("Nome: ${vrum.nome}")
            Text("Marca: ${vrum.marca}")
            Text("Tipo: ${vrum.tipo.name}")
            Text("Ativo: ${if (vrum.ativo) "Sim" else "Não"}")
          }
        },
        confirmButton = {
          TextButton(
            onClick = { veiculoSelecionado = null }
          ) { Text("Fechar") }
        },

        shape = RoundedCornerShape(16.dp)
      )
    }
  }
}