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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import app.seb3thehacker.gearslip.R
import app.seb3thehacker.gearslip.mirror.PhoneMirror

/**
 * Experimental Google Maps entry point.
 *
 * Maps does not expose its Android Auto car surface to an unofficial host. This deliberately
 * uses Gearslip's existing, user-consented MediaProjection path instead: the phone launches
 * Google Maps and its display is mirrored to the car. The phone will ask for screen-capture
 * consent before the map opens.
 */
@Composable
fun GoogleMapsMirrorScreen() {
    val context = LocalContext.current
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
            text = stringResource(R.string.google_maps_mirror_body),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(24.dp))
        Button(onClick = {
            PhoneMirror.open(context, GOOGLE_MAPS_PACKAGE)
        }) {
            Text(stringResource(R.string.google_maps_mirror_start))
        }
    }
}

private const val GOOGLE_MAPS_PACKAGE = "com.google.android.apps.maps"
