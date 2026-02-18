package se.magictechnology.pia14android18feb

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PIAScreen2() {

    var mynumber by remember { mutableStateOf(0) }

    var usertextnumber by remember { mutableStateOf("") }

    fun doplus() {
        /*
        val addnumber = usertextnumber.toIntOrNull()

        if (addnumber != null) {
            mynumber += addnumber
        }
        */

        usertextnumber.toIntOrNull()?.let { nicenumber ->
            mynumber += nicenumber
        }
    }

    fun dominus() {
        usertextnumber.toIntOrNull()?.let { nicenumber ->
            mynumber -= nicenumber
        }
    }

    fun doublenumber(number : Int) : Int {
        return number*2
    }

    fun docalc(calcmode : String) {
        usertextnumber.toIntOrNull()?.let { nicenumber ->
            if(calcmode == "minus") {
                mynumber -= nicenumber
            }
            if(calcmode == "plus") {
                mynumber += nicenumber
            }
            if(calcmode == "mult") {
                mynumber *= nicenumber
            }
            if(calcmode == "div") {
                mynumber /= nicenumber
            }
            if(calcmode == "double") {
                mynumber = doublenumber(mynumber)
            }
        }
    }


    Column(modifier = Modifier.fillMaxSize().padding(10.dp)) {


        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(top = 30.dp)
            ,
            horizontalArrangement = Arrangement.Center
        ) {
            Text("$mynumber", fontSize = 40.sp)
        }

        TextField(modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp)
            ,
            value = usertextnumber,
            onValueChange = { usertextnumber = it }
        )


        Row(modifier = Modifier
            .fillMaxWidth()
        ) {
            Button(modifier = Modifier.weight(1f).padding(horizontal = 5.dp),
                onClick = {
                docalc(calcmode = "minus")
            }) {
                Text("MINUS")
            }
            Button(modifier = Modifier.weight(1f).padding(horizontal = 5.dp),
                onClick = {
                docalc(calcmode = "plus")
            }) {
                Text("PLUS")
            }
        }

        Row(modifier = Modifier
            .fillMaxWidth()
        ) {
            Button(modifier = Modifier.weight(1f).padding(horizontal = 5.dp),
                onClick = {
                    docalc(calcmode = "mult")
                }) {
                Text("MULTIPLY")
            }
            Button(modifier = Modifier.weight(1f).padding(horizontal = 5.dp),
                onClick = {
                    docalc(calcmode = "div")
                }) {
                Text("DIVIDE")
            }
        }


        Row(modifier = Modifier.fillMaxWidth()) {

            Button(modifier = Modifier.weight(1f),
                onClick = {
                docalc(calcmode = "double")
            }) {
                Text("DOUBLE")
            }

        }

    }
}


@Preview(showBackground = true)
@Composable
fun PIAScreen2Preview() {
    PIAScreen2()
}