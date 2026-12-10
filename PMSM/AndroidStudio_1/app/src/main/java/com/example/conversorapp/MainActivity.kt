package com.example.conversorapp

import android.content.ClipData
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.conversorapp.ui.theme.ConversorAppTheme
import com.example.conversorapp.ui.theme.ResultAccent
import com.example.conversorapp.ui.theme.ResultBackgroundEnd
import com.example.conversorapp.ui.theme.ResultBackgroundStart
import com.example.conversorapp.ui.theme.ResultSecondaryText
import java.math.BigDecimal
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConversorAppTheme {
                Conversor()
            }
        }
    }
}

@Composable
private fun Conversor(
    initialAmount: String = "",
    initiallySubmitted: Boolean = false
) {
    var amount by rememberSaveable { mutableStateOf(initialAmount) }
    var submitted by rememberSaveable { mutableStateOf(initiallySubmitted) }
    val dollars = remember(amount) { convertToUsd(amount) }
    val showError = dollars == null &&
        (submitted || (amount.isNotBlank() && !isIncompleteAmount(amount)))

    val focusManager = LocalFocusManager.current
    val submit = {
        submitted = true
        if (dollars != null) {
            focusManager.clearFocus()
        }
    }

    Scaffold(contentWindowInsets = WindowInsets.safeDrawing) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 520.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                ConverterHeader()
                AmountForm(
                    amount = amount,
                    showError = showError,
                    onAmountChange = {
                        amount = it
                        submitted = false
                    },
                    onConvert = submit
                )
                ConversionResult(dollars = if (submitted) dollars else null)
            }
        }
    }
}

@Composable
private fun ConverterHeader() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = stringResource(R.string.converter_title),
            modifier = Modifier.semantics { heading() },
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CurrencyBadge(stringResource(R.string.eur_code))
            Text(
                text = "→",
                modifier = Modifier.clearAndSetSemantics {},
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.titleMedium
            )
            CurrencyBadge(stringResource(R.string.usd_code))
        }
    }
}

@Composable
private fun CurrencyBadge(code: String) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        shape = RoundedCornerShape(percent = 50)
    ) {
        Text(
            text = code,
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun AmountForm(
    amount: String,
    showError: Boolean,
    onAmountChange: (String) -> Unit,
    onConvert: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = amount,
                onValueChange = onAmountChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(stringResource(R.string.amount_label)) },
                placeholder = { Text(stringResource(R.string.amount_placeholder)) },
                prefix = { Text(stringResource(R.string.euro_symbol)) },
                trailingIcon = if (amount.isNotEmpty()) {
                    {
                        TextButton(onClick = { onAmountChange("") }) {
                            Text(stringResource(R.string.clear_amount))
                        }
                    }
                } else {
                    null
                },
                supportingText = {
                    val message = when {
                        !showError -> R.string.amount_hint
                        amount.isBlank() -> R.string.amount_required
                        else -> R.string.amount_invalid
                    }
                    Text(
                        text = stringResource(message),
                        modifier = Modifier.semantics {
                            if (showError) liveRegion = LiveRegionMode.Polite
                        }
                    )
                },
                isError = showError,
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { onConvert() })
            )
            Button(
                onClick = onConvert,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = stringResource(R.string.convert),
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }
    }
}

@Composable
private fun ConversionResult(dollars: BigDecimal?) {
    val result = dollars?.let { stringResource(R.string.usd_amount, formatDecimal(it)) }
    val clipboard = LocalClipboard.current
    val coroutineScope = rememberCoroutineScope()
    var copied by remember(result) { mutableStateOf(false) }
    val title = stringResource(R.string.result_title)
    val noResult = stringResource(R.string.result_empty)
    val rate = remember { formatDecimal(EUR_TO_USD_RATE) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.horizontalGradient(listOf(ResultBackgroundStart, ResultBackgroundEnd)))
    ) {
        Canvas(Modifier.matchParentSize()) {
            val center = Offset(size.width * 0.9f, size.height * 0.12f)
            for (radius in listOf(34.dp, 55.dp, 76.dp)) {
                drawCircle(
                    color = ResultAccent.copy(alpha = 0.12f),
                    radius = radius.toPx(),
                    center = center,
                    style = Stroke(width = 1.dp.toPx())
                )
            }
        }
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 22.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                modifier = Modifier.semantics { heading() },
                color = ResultSecondaryText,
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = result ?: "—",
                modifier = if (result == null) {
                    Modifier.clearAndSetSemantics { contentDescription = noResult }
                } else {
                    Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                },
                color = Color.White,
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold
            )
            HorizontalDivider(color = ResultSecondaryText.copy(alpha = 0.28f))
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = stringResource(R.string.fixed_rate_label),
                    color = ResultSecondaryText,
                    style = MaterialTheme.typography.labelMedium
                )
                Text(
                    text = stringResource(R.string.fixed_rate_value, rate),
                    color = ResultAccent,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
            if (result != null) {
                TextButton(
                    onClick = {
                        coroutineScope.launch {
                            clipboard.setClipEntry(ClipEntry(ClipData.newPlainText(title, result)))
                            copied = true
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = ResultAccent),
                    modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
                ) {
                    Text(stringResource(if (copied) R.string.result_copied else R.string.copy_result))
                }
            }
        }
    }
}

@Preview(name = "Inicio", widthDp = 390, heightDp = 760, showBackground = true)
@Composable
private fun ConversorPreview() {
    ConversorAppTheme {
        Conversor()
    }
}

@Preview(
    name = "Resultado en modo oscuro",
    widthDp = 390,
    heightDp = 760,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
private fun ConversorDarkPreview() {
    ConversorAppTheme {
        Conversor(initialAmount = "25,50", initiallySubmitted = true)
    }
}

@Preview(name = "Entrada inválida", widthDp = 320, heightDp = 620, showBackground = true)
@Composable
private fun ConversorErrorPreview() {
    ConversorAppTheme {
        Conversor(initialAmount = "12,3,4")
    }
}
