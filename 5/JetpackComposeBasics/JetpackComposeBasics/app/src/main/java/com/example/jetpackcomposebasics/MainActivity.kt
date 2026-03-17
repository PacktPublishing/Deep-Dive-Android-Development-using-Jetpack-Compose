package com.example.jetpackcomposebasics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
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
import com.example.jetpackcomposebasics.ui.theme.JetpackComposeBasicsTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp()
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun NicerGreeting(name: String, modifier: Modifier = Modifier) {
    Column {
        Text(
            text = "Hello, $name!",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun TextModifiersDemo(modifier: Modifier = Modifier) {
    Text(
        text = "Hello, Compose! Hello, Compose! Hello, Compose! Hello, Compose!",
        modifier = Modifier
//            .padding(14.dp)
            .background(Color.LightGray)
            .padding(14.dp)
            .fillMaxWidth(),
        color = Color.Blue,
        fontSize = MaterialTheme.typography.bodyLarge.fontSize, // Use theme's font size
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        style = MaterialTheme.typography.headlineMedium
    )
}

@Composable
fun DecoratedText(name: String) {
    Text(
        text = "Hello, $name!",
        style = MaterialTheme.typography.bodyLarge.copy(
            textDecoration = TextDecoration.Underline // You can also use .LineThrough or .None
        ),
        modifier = Modifier.padding(16.dp)
    )
}

@Composable
fun DecoratedTextExamples() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Underline Example
        Text(
            text = "Hello, Elmo!",
            style = MaterialTheme.typography.bodyLarge.copy(
                textDecoration = TextDecoration.Underline
            ),
            modifier = Modifier.padding(8.dp)
        )

        // LineThrough Example
        Text(
            text = "Hello, Cookie Monster!",
            style = MaterialTheme.typography.bodyLarge.copy(
                textDecoration = TextDecoration.LineThrough
            ),
            modifier = Modifier.padding(8.dp)
        )

        // None Example
        Text(
            text = "Hello, Big Bird!",
            style = MaterialTheme.typography.bodyLarge.copy(
                textDecoration = TextDecoration.None
            ),
            modifier = Modifier.padding(8.dp)
        )

        // Combination Example: Underline and LineThrough
        Text(
            text = "Hello, Bert!",
            style = MaterialTheme.typography.bodyLarge.copy(
                textDecoration = TextDecoration.combine(
                    listOf(TextDecoration.Underline, TextDecoration.LineThrough)
                )
            ),
            modifier = Modifier.padding(8.dp)
        )
    }
}


@Composable
fun ItalicText(name: String) {
    Text(
        text = "Hello, ${name}!",
        style = MaterialTheme.typography.bodyLarge.copy(
            fontStyle = FontStyle.Italic
        ),
        modifier = Modifier.padding(16.dp)
    )
}


// Define reusable shape for rounded corners
val roundedCornerShape = RoundedCornerShape(16.dp)

@Composable
fun TextWithShadowAndShape(name: String) {
    Text(
        text = "Hello, $name!",
        style = MaterialTheme.typography.bodyLarge.copy(
            color = Color.White
        ),
        modifier = Modifier
            .padding(16.dp)
            .shadow(
                elevation = 8.dp, // Shadow elevation
                shape = roundedCornerShape // Shape should match the background shape
            )
            .background(
                color = Color.Red,
                shape = roundedCornerShape // Custom shape
            )
            .padding(16.dp)
    )
}

@Composable
fun ClickableText(
    name: String,
    modifier: Modifier = Modifier
) {
    // State to track the current background color
    var isRed by remember { mutableStateOf(true) }

    Text(
        text = "Hello, $name!",
        modifier = modifier // Pass modifier directly
            .clickable {
                isRed = !isRed // Toggle the color
                println("$name clicked! Color changed to ${if (isRed) "Red" else "Blue"}")
            }
            .padding(16.dp)
            .background(
                color = if (isRed) Color.Red.copy(0.3f) else Color.Blue.copy(0.3f),
                shape = roundedCornerShape // Use reusable shape
            )
            .border(
                width = 2.dp,
                color = if (isRed) Color.Red else Color.Blue,
                shape = roundedCornerShape // Use reusable shape
            )
            .clip(roundedCornerShape)
            .padding(16.dp)
            .fillMaxWidth(),
        style = MaterialTheme.typography.bodyLarge
    )
}

@Composable
fun GradientText(name: String, modifier: Modifier = Modifier) {
    val gradientColors = listOf(Color.Red, Color.Magenta, Color.Yellow)
    Text(
        text = "Hello $name! Enjoy this gradient text.",
        style = TextStyle(
            brush = Brush.linearGradient(colors = gradientColors),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        ),
        modifier = modifier.padding(8.dp)
    )
}

@Composable
fun ShadowText(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name! This text has a shadow effect.",
        style = TextStyle(
            shadow = Shadow(
                color = Color.Gray,
                offset = Offset(4f, 4f),
                blurRadius = 6f
            ),
            fontSize = 24.sp,
            fontWeight = FontWeight.Medium
        ),
        modifier = modifier.padding(8.dp)
    )
}

@Composable
fun ItalicText(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name! This text is italicized.",
        style = MaterialTheme.typography.bodyLarge.copy(
            fontStyle = FontStyle.Italic
        ),
        modifier = modifier.padding(8.dp)
    )
}

@Composable
fun CapitalizedText(name: String, modifier: Modifier = Modifier) {
    val capitalizedName = name.uppercase()
    Text(
        text = "HELLO $capitalizedName! Welcome to the uppercase world.",
        style = MaterialTheme.typography.headlineMedium.copy(
            fontWeight = FontWeight.ExtraBold
        ),
        modifier = modifier.padding(8.dp)
    )
}

@Composable
fun BasicStyledText(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name! This is a basic styled text.",
        style = MaterialTheme.typography.bodyLarge.copy(
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.primary
        ),
        modifier = modifier.padding(8.dp)
    )
}

//@Composable
//fun NicerGreetingStrike(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        style = MaterialTheme.typography.bodyLarge.copy(
//            textDecoration = TextDecoration.LineThrough + TextDecoration.Underline + TextDecoration.None
//        ),
//        color = MaterialTheme.colorScheme.secondary
//    )
//}
@Composable
fun RichGreeting(name: String, modifier: Modifier = Modifier) {
    val greetingText = buildAnnotatedString {
        append("Hello ")

        withStyle(
            style = SpanStyle(
//                color = MaterialTheme.colorScheme.secondary,
                color = Color.Blue,
                textDecoration = TextDecoration.Underline
            )
        ) {
            append(name)
        }

        append("!")

        withStyle(
            style = SpanStyle(
                color = Color.Magenta,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        ) {
            append(" ✌️ Peace and Love. ")
        }
    }

    Text(
        text = greetingText,
        style = MaterialTheme.typography.headlineLarge,
        modifier = modifier
    )
}

@Composable
fun MyApp() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.SpaceEvenly
//                verticalArrangement = Arrangement.SpaceBetween // Replaces Spacer with spacedBy
            ) {
                RichGreeting("Ernie")
                GradientText("Bert")
                ShadowText("Ernie")
                ItalicText("Oscar")
                CapitalizedText("Big Bird")
                BasicStyledText("Cookie Monster")


                Greeting("Everyone")
                NicerGreeting("Alice")
                TextModifiersDemo()
                DecoratedText("Mary")
                DecoratedTextExamples()
                ItalicText("jetpack compose")
                TextWithShadowAndShape("Alex")
                ClickableText("Oscar")
//                NicerGreetingStrike("Ron")
                RichGreeting("Hummus")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Preview() {
    JetpackComposeBasicsTheme {
        MyApp()
    }
}
