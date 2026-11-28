package dev.kdown.android.ui.settings
import dev.kdown.android.*
import dev.kdown.android.ui.*
import dev.kdown.android.ui.queue.*
import dev.kdown.android.ui.settings.*
import dev.kdown.android.ui.newtask.*

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.PasswordVisualTransformation
import dev.kdown.android.data.*
import dev.kdown.android.platform.StoredAndroidCredential
import dev.kdown.android.viewmodel.*
import dev.kdown.android.ui.i18n.*

@Composable
internal fun CredentialEditorDialog(
    onDismiss: () -> Unit,
    onSave: (String, StoredAndroidCredential) -> Unit,
) {
    val language = LocalLanguage.current
    var reference by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var privateKeyPem by remember { mutableStateOf("") }
    var passphrase by remember { mutableStateOf("") }
    var usePrivateKey by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    FluxDialog(
        title = tr(Str.CredentialEditorTitle), onDismiss = onDismiss,
        content = {
            Column(Modifier.verticalScroll(rememberScrollState()).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                FluxField(tr(Str.FieldCredentialRef), reference, { reference = it })
                FluxField(tr(Str.CredentialUsername), username, { username = it })
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = usePrivateKey, onCheckedChange = { usePrivateKey = it })
                    Text(tr(Str.SftpPrivateKeyAuth), fontSize = 12.sp)
                }
                if (usePrivateKey) {
                    FluxField(tr(Str.CredentialPrivateKey), privateKeyPem, { privateKeyPem = it }, lines = 4)
                    FluxField(tr(Str.CredentialPassphrase), passphrase, { passphrase = it }, visualTransformation = PasswordVisualTransformation())
                } else {
                    FluxField(tr(Str.CredentialPassword), password, { password = it }, visualTransformation = PasswordVisualTransformation())
                }
                error?.let { Text(it, color = FluxPalette.danger, fontSize = 11.sp) }
            }
        },
        footer = {
            Button(modifier = Modifier.fillMaxWidth().height(46.dp), shape = androidx.compose.foundation.shape.CircleShape, onClick = {
                val normalizedReference = reference.trim()
                val normalizedUsername = username.trim()
                error = when {
                    normalizedReference.isEmpty() -> trIn(language, Str.CredentialRefRequired)
                    normalizedReference.length > 128 -> trIn(language, Str.CredentialRefTooLong)
                    normalizedUsername.isEmpty() -> trIn(language, Str.UsernameRequired)
                    usePrivateKey && (!privateKeyPem.contains("PRIVATE KEY") || privateKeyPem.length > 256 * 1024) -> trIn(language, Str.InvalidPrivateKey)
                    else -> null
                }
                if (error == null) {
                    onSave(
                        normalizedReference,
                        if (usePrivateKey) StoredAndroidCredential(normalizedUsername, privateKeyPem = privateKeyPem.trim(), passphrase = passphrase.trim().ifEmpty { null })
                        else StoredAndroidCredential(normalizedUsername, password = password),
                    )
                }
            }) { Text(tr(Str.Save)) }
        },
    )
}
