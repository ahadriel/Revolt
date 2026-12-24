package app.seb3thehacker.gearslip.car

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import app.seb3thehacker.gearslip.R
import app.seb3thehacker.gearslip.mirror.PhoneMirror

/**
 * Projects the regular Google Maps phone app to the receiving display.
 *
 * This is intentionally a user-consented MediaProjection session, not Google's native
 * Android Auto navigation surface. Touches are relayed by Gearslip's accessibility service.
 */
@Composable
fun GoogleMapsMirrorScreen() {
    val context = LocalContext.current
    val active by PhoneMirror.active.collectAsState()
    val mapsInstalled = remember(context) {
        runCatching {
            context.packageManager.getApplicationInfo(GOOGLE_MAPS_PACKAGE, 0)
        }.isSuccess
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = stringResource(R.string.google_maps_mirror_title),
            style = MaterialTheme.typography.headlineMedium,
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = stringResource(
                if (!mapsInstalled) R.string.google_maps_mirror_missing
                else if (active) R.string.google_maps_mirror_active
                else R.string.google_maps_mirror_body
            ),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(24.dp))
        Button(
            enabled = mapsInstalled,
            onClick = {
                if (active) PhoneMirror.requestStop()
                else PhoneMirror.open(context, GOOGLE_MAPS_PACKAGE)
            },
        ) {
            Text(
                stringResource(
                    if (active) R.string.google_maps_mirror_stop
                    else R.string.google_maps_mirror_start
                )
            )
        }
    }
}

private const val GOOGLE_MAPS_PACKAGE = "com.google.android.apps.maps"
