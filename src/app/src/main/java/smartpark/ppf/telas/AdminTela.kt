package smartpark.ppf.telas

import android.R.attr.onClick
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material.icons.filled.CameraAlt

import smartpark.ppf.mdl.Vaga
import smartpark.ppf.mdl.Veiculo
import smartpark.ppf.mdl.TipoVeiculo

@Composable
fun AdminTela(funcSair: () -> Unit) {

  val vagas = remember {
    val tmp = mutableListOf<Vaga>()

    for (i in 0..19) {
      val tipo = when {
        i < 10 -> TipoVeiculo.CARRO
        i < 15 -> TipoVeiculo.MOTO
        i < 18 -> TipoVeiculo.ELETRICO
        else -> TipoVeiculo.BICICLETA
      }

      tmp.add(
        Vaga(
          id = i + 1,
          ocupada = false,
          tipoVaga = tipo
        )
      )
    }

    tmp
  }

  var liberarPopUp by remember { mutableStateOf(false) }

  Box(
    modifier = Modifier.fillMaxSize()
  ) {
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
        Text(text = "Estacionamento", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.weight(1f))

        /* Autorizar entrada */
        Button(
          onClick = { liberarPopUp = true },
          shape = RoundedCornerShape(4.dp)
        ) { Text("Liberar (+)") }
      }

      HorizontalDivider(
        modifier = Modifier.padding(vertical = 16.dp),
        thickness = 1.dp,
        color = Color.LightGray
      )


      /* Quadro Resumo */
      val ocupadas = vagas.count { it.ocupada }
      val livres = vagas.size - ocupadas

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text("Total: ${vagas.size}")
        Text("Livres: $livres", color = Color(0xFF2E7D32))
        Text("Ocupadas: $ocupadas", color = Color.Red)
      }

      Spacer(Modifier.height(24.dp))

      Text(
        text = "Vagas",
        style = MaterialTheme.typography.titleLarge
      )

      Spacer(modifier = Modifier.height(10.dp))

      /* Lista de Veiculo */
      LazyVerticalGrid(
        columns = GridCells.Fixed(5),
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        items(vagas, key = { it.id }) { vaga ->

          val cor = when (vaga.tipoVaga) {
            TipoVeiculo.CARRO -> Color(0xFF30104A)
            TipoVeiculo.MOTO -> Color(0xFF1565C0)
            TipoVeiculo.ELETRICO -> Color(0xFF2E7D32)
            TipoVeiculo.BICICLETA -> Color(0xFFE69500)
          }

          Box(
            modifier = Modifier
              .aspectRatio(1f)
              .background(
                color = cor.copy(
                  alpha = if (vaga.ocupada) 1f else 0.35f
                ),
                shape = RoundedCornerShape(6.dp)
              )
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
      ) {
        Text("■ Carro", color = Color(0xFF30104A))
        Text("■ Moto", color = Color(0xFF1565C0))
        Text("■ Elétrico", color = Color(0xFF2E7D32))
        Text("■ Bicicleta", color = Color(0xFFE69500))
      }

      /* Pop up */
      // TODO adicionar qr code
      if (liberarPopUp) {
        AlertDialog(
          onDismissRequest = { liberarPopUp = false },
          title = { Text("Tipo de Veículo") },
          text = {
            Column(
              verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
              // TODO checkbox tipoVeiculo e saida ou entrada...
            }
          },
          confirmButton = {
            TextButton(
              onClick = { liberarPopUp = false }
            ) { Text("Fechar") }
          },

          shape = RoundedCornerShape(16.dp)
        )
      }
    }

    FloatingActionButton(
      onClick = { },
      modifier = Modifier
        .align(Alignment.BottomEnd)
        .padding(24.dp),
      containerColor = Color(0xFF30104A),
      contentColor = Color.White
    ) {
      Icon(
        imageVector = Icons.Default.CameraAlt,
        contentDescription = "Câmera qr code"
      )
    }
  }
}