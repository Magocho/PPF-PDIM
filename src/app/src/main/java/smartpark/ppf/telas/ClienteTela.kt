package smartpark.ppf.telas

import kotlinx.coroutines.launch
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.graphics.asImageBitmap

import smartpark.ppf.ctrl.ClienteCtrl
import smartpark.ppf.mdl.Cadastro
import smartpark.ppf.mdl.Veiculo
import smartpark.ppf.mdl.TipoVeiculo
import smartpark.ppf.util.QrCodeUtil

@Composable
fun ClienteTela(cadastro: Cadastro, clienteCtrl: ClienteCtrl, funcSair: () -> Unit) {
  val vrums by clienteCtrl.getListVeiculo(cadastro.id)
    .collectAsState(initial = emptyList())
  val scope = rememberCoroutineScope()

  var veiculoSelecionado by remember {
    mutableStateOf<Veiculo?>(null)
  }

  val qrCodeUtil = QrCodeUtil()
  var criarVeiculo by remember { mutableStateOf(false) }
  var editarVeiculo by remember { mutableStateOf<Veiculo?>(null) }

  // Tela de cadastro
  if (criarVeiculo) {
    CriarVeiculoTela(
      cadastroId = cadastro.id,

      funcCadastrar = { veiculo ->
        scope.launch {
          clienteCtrl.cadastrar(veiculo)
          criarVeiculo = false
        }
      },
      funcVoltar = {
        criarVeiculo = false
      }
    )
    return
  }

// Tela de edição
  editarVeiculo?.let { veiculo ->
    CriarVeiculoTela(
      cadastroId = cadastro.id,
      veiculoEdit = veiculo,
      funcCadastrar = { veiculoEditado ->
        scope.launch {
          clienteCtrl.editar(veiculoEditado)
          editarVeiculo = null
        }
      },
      funcVoltar = {
        editarVeiculo = null
      }
    )
    return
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
        onClick = { criarVeiculo = true },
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
                  onClick = { editarVeiculo = vrum }
                ) {
                  Text(
                    "Editar",
                    color = Color(0xFF30104A)
                  )
                }

                TextButton(
                  onClick = {
                    scope.launch {
                      clienteCtrl.excluir(vrum)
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
    veiculoSelecionado?.let { vrum ->

      val qrCode = remember(cadastro?.pront) {
        cadastro?.let { qrCodeUtil.gerarQRCode(it.pront, vrum.tipo.name) }
      }

      AlertDialog(
        onDismissRequest = { veiculoSelecionado = null },
        title = {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
          ) {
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
            Text("${vrum.placa}")
          }
        },
        text = {
          Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text("Nome: ${vrum.nome}")
            Text("Marca: ${vrum.marca}")

            Spacer(modifier = Modifier.height(4.dp))

            qrCode?.let {
              Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
              ) {
                Image(
                  bitmap = it.asImageBitmap(),
                  contentDescription = "QR Code",
                  modifier = Modifier.size(180.dp)
                )
              }
            }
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