package se.magictechnology.pia14android18feb

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun PIAScreen3() {

    var fruit = "Banana"

    var foods = listOf("Apple", "Banana", "Orange", "Kiwi")

    var things = mutableListOf("Bord", "Stol", "Lampa")

    var mynumber by remember { mutableStateOf(0) }
    var otherthings = remember { mutableStateListOf<String>() }




    fun dostuff() {


        things.add("Matta")



    }

    Column(modifier = Modifier.fillMaxSize()) {

        Text("$fruit")

        foods.forEach { thefood ->
            Text(thefood)
        }

        Row(modifier = Modifier.height(50.dp)) {}

        Button(onClick = {
            otherthings.add("ABC")
        }) {
            Text("ADD THING")
        }

        otherthings.forEach { thething ->
            Text(thething)
        }

    }

}

@Preview(showBackground = true)
@Composable
fun PIAScreen3Preview() {
    PIAScreen3()
}