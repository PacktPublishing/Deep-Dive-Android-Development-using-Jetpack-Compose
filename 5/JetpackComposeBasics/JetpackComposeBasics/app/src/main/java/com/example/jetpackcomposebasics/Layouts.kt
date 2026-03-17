
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.capitalize
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackcomposebasics.R
import com.example.jetpackcomposebasics.ui.theme.JetpackComposeBasicsTheme

@Composable
fun ImageAboveTextsAndCircle() {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.Gray)
            .padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.sample_image),
            contentDescription = "Sample Image",
            modifier = Modifier.size(100.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.Red, shape = CircleShape)
            )

            Text(text = "Hello World", modifier = Modifier.padding(end = 8.dp))

//            Column(modifier = Modifier.padding(0.dp)) {
//                // Bold material theme for the first row
//                Text(
//                    text = "Hello World",
//                    style = MaterialTheme
//                        .typography
//                        .headlineMedium
//                        .copy(fontWeight = FontWeight.Bold, color = Color.Yellow),
//                    modifier = Modifier.padding(bottom = 4.dp)
//                )
//
//                // Secondary material theme for the second row
//                Text(
//                    text = "This is a secondary text",
//                    style = MaterialTheme
//                        .typography
//                        .bodyMedium
//                        .copy(color = MaterialTheme.colorScheme.secondary)
//                )
//            }

            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.Blue, shape = RoundedCornerShape(5))
            )
        }
    }
}



@Preview
@Composable
private fun LayoutDemo() {
    ImageAboveTextsAndCircle()
}

@Composable
fun GradientBackground(alpha: Float) = Brush.linearGradient(
    colors = listOf(
        Color.Red.copy(alpha = alpha),
        Color.Magenta.copy(alpha = alpha),
        Color.Green.copy(alpha = alpha),
        Color.Yellow.copy(alpha = alpha)
    ),
    start = Offset(0f, 0f),
    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
)

//@Composable
//fun LayoutsExample() {
//    // Manage animation state
//    var targetAlpha by remember { mutableStateOf(0f) }
//    val animatedAlpha by animateFloatAsState(
//        targetValue = targetAlpha,
//        animationSpec = androidx.compose.animation.core.tween(durationMillis = 1000) // 1 second
//    )
//
//    // Trigger the animation when composable appears
//    LaunchedEffect(Unit) {
//        targetAlpha = 0.7f
//    }
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(brush = GradientBackground(alpha = animatedAlpha))
//    ) {
//        Box(
//            contentAlignment = Alignment.Center,
//            modifier = Modifier.fillMaxSize()
//        ) {
//            Text(
//                text = "Jetpack Compose Basics",
//                style = MaterialTheme.typography.titleLarge,
//                color = Color.White,
//                textAlign = TextAlign.Center
//            )
//        }
//    }
//}




@Composable
fun LayoutsExample() {
    // Manage animation states
    var targetAlpha by remember { mutableStateOf(0f) }
    val animatedAlpha by animateFloatAsState(
        targetValue = targetAlpha,
        animationSpec = tween(durationMillis = 2000) // 1 second
    )

    var targetTextColor by remember { mutableStateOf(Color.Black) }
    val animatedTextColor by animateColorAsState(
        targetValue = targetTextColor,
        animationSpec = tween(durationMillis = 2000) // 1 second
    )

    // Trigger animations when composable appears
    LaunchedEffect(Unit) {
        targetAlpha = 0.7f
        targetTextColor = Color.White
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = GradientBackground(alpha = animatedAlpha))
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "Jetpack Compose Basics",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                color = animatedTextColor,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LayoutsExamplePreview() {
    LayoutsExample()
}
