package se.magictechnology.pia14android18feb

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun PIAScreen1() {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.Blue)
    ) {

        Row(modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .background(Color.Red)
            .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text("RUBRIK",
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 10.dp)
                    .background(Color.Cyan),
                fontSize = 30.sp
            )

            Column(modifier = Modifier
                .width(100.dp)
                .height(100.dp)
                .background(Color.Yellow)
            ) { }

        } // SLUT AV ROW


        Column(modifier = Modifier
            .width(100.dp)
            .height(100.dp)
            .background(Color.White)
        ) { }

        Column(modifier = Modifier
            .weight(1f)
        ) {}

        Row(modifier = Modifier
            .fillMaxWidth()
            ,horizontalArrangement = Arrangement.Center) {
            Column(
                modifier = Modifier
                    .width(200.dp)
                    .height(80.dp)
                    .background(Color.Green)
            ) {}
        }

    }
}

@Preview(showBackground = true)
@Composable
fun PIAScreen1Preview() {
    PIAScreen1()
}

