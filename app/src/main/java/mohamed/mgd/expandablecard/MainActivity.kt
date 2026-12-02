package mohamed.mgd.expandablecard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import mohamed.mgd.expandablecard.ui.ExpandableCard
import mohamed.mgd.expandablecard.ui.theme.ExpandableCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExpandableCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ExpandableCard(
                        modifier = Modifier
                            .padding(innerPadding)
                            .padding(16.dp),
                        title = stringResource(R.string.what_is_jetpack_compose),
                        desc = stringResource(R.string.jetpack_compose_desc)
                    )
                }
            }
        }
    }
}