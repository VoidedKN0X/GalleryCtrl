package com.vknxworks.galleryctrl.ui.gallery

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FileOpen
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.vknxworks.galleryctrl.R
import com.vknxworks.galleryctrl.container
import com.vknxworks.galleryctrl.media.ImportResult
import com.vknxworks.galleryctrl.media.NotAnExportException
import com.vknxworks.galleryctrl.media.WrongExportPasswordException
import com.vknxworks.galleryctrl.ui.components.CtrlAlertDialog
import com.vknxworks.galleryctrl.ui.components.CtrlSquareButton
import com.vknxworks.galleryctrl.ui.components.CtrlTextField
import com.vknxworks.galleryctrl.ui.lock.AppLock
import com.vknxworks.galleryctrl.ui.theme.CtrlColors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

/** How an import ended. Kept outside the screen: it goes on when you leave the vault, and says so when you're back. */
private sealed class Outcome {
    data class Done(val result: ImportResult) : Outcome()
    data class Failed(val message: Int) : Outcome()

    /** Asked again for the same file. */
    data class WrongPassword(val file: Uri) : Outcome()
}

private val outcome = MutableStateFlow<Outcome?>(null)

/** The button in the vault's top bar: pick an export made by GalleryCtrl on another phone, give its password, bring it in. */
@Composable
fun VaultImportButton() {
    val context = LocalContext.current
    val c = context.container
    val running by c.photoVault.importing.collectAsStateWithLifecycle()
    val ended by outcome.collectAsStateWithLifecycle()
    var file by rememberSaveable { mutableStateOf<Uri?>(null) }
    val pick = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? -> file = uri }

    if (running == null) {
        CtrlSquareButton(Icons.Outlined.FileOpen, stringResource(R.string.vault_import), onClick = {
            AppLock.expectReturn()
            // Few file apps know the .gcvault type, so any file can be picked; the first bytes say whether it's one.
            pick.launch(arrayOf("*/*"))
        })
    }

    val wrong = ended as? Outcome.WrongPassword
    val asking = file ?: wrong?.file
    if (asking != null && running == null) {
        PasswordDialog(
            wrong = wrong != null,
            onDismiss = { file = null; outcome.value = null },
        ) { password ->
            file = null
            outcome.value = null
            c.appScope.launch {
                outcome.value = try {
                    Outcome.Done(c.photoVault.bringIn(asking, password))
                } catch (e: WrongExportPasswordException) {
                    Outcome.WrongPassword(asking)
                } catch (e: NotAnExportException) {
                    Outcome.Failed(R.string.vault_import_not_one)
                } catch (e: Exception) {
                    Outcome.Failed(R.string.vault_import_failed)
                }
            }
        }
    }
    val text = when (val o = ended) {
        is Outcome.Done -> summary(o.result)
        is Outcome.Failed -> stringResource(o.message)
        else -> null
    }
    if (text != null) {
        CtrlAlertDialog(
            onDismissRequest = { outcome.value = null },
            title = { Text(stringResource(R.string.vault_import), style = MaterialTheme.typography.titleLarge) },
            text = { Text(text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.verticalScroll(rememberScrollState())) },
            confirmButton = { TextButton(onClick = { outcome.value = null }) { Text(stringResource(R.string.vault_import_ok)) } },
        )
    }
}

/** "3 added to the vault", under the title while it runs. */
@Composable
fun VaultImportProgress(modifier: Modifier = Modifier) {
    val running by LocalContext.current.container.photoVault.importing.collectAsStateWithLifecycle()
    running?.let {
        Text(stringResource(R.string.vault_importing, it), style = MaterialTheme.typography.bodySmall, color = CtrlColors.Muted, modifier = modifier.fillMaxWidth())
    }
}

@Composable
private fun summary(r: ImportResult): String {
    val parts = ArrayList<String>()
    parts += pluralStringResource(R.plurals.vault_import_added, r.added, r.added)
    if (r.already > 0) parts += pluralStringResource(R.plurals.vault_import_already, r.already, r.already)
    if (r.damaged > 0) parts += pluralStringResource(R.plurals.vault_import_damaged, r.damaged, r.damaged)
    if (!r.complete) parts += stringResource(R.string.vault_import_incomplete)
    return parts.joinToString("\n\n")
}

@Composable
private fun PasswordDialog(wrong: Boolean, onDismiss: () -> Unit, onConfirm: (CharArray) -> Unit) {
    var password by remember { mutableStateOf("") }
    CtrlAlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.vault_import), style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(stringResource(R.string.vault_import_body), style = MaterialTheme.typography.bodyMedium)
                CtrlTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(stringResource(R.string.vault_import_password)) },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
                    modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                )
                if (wrong) Text(stringResource(R.string.vault_import_wrong), style = MaterialTheme.typography.bodyMedium, color = CtrlColors.Error)
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(password.toCharArray()) }, enabled = password.isNotEmpty()) { Text(stringResource(R.string.vault_import_go)) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel), color = CtrlColors.Text) } },
    )
}
