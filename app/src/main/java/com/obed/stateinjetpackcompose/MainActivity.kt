package com.obed.stateinjetpackcompose

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.obed.stateinjetpackcompose.ui.theme.StateInJetpackComposeTheme

class MainActivity : ComponentActivity() {

    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val myViewModel = viewModel<ViewModelMy>()
                Column (
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    val count = myViewModel.count//by rememberSaveable{mutableStateOf(0)}

                    MyButton(currentCount = count)
                    {myViewModel.adder()}
                }

        }
    }
}

// val count = mutableStateOf(0)


@Composable
fun MyButton(currentCount: Int, updateCount:(Int)->Unit){

    val context = LocalContext.current


    Button(onClick = {
        updateCount(currentCount)
        Toast.makeText(context, "Clicked Button $currentCount", Toast.LENGTH_SHORT).show()
    },
        contentPadding = PaddingValues(16.dp),
        border = BorderStroke(10.dp, Color.Blue),
        colors = ButtonDefaults.textButtonColors()
    ) {
        Text("Count is: $currentCount",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(5.dp)
        )
    }
}

/*
@Preview
@Composable
fun MyBut(){
    MyButton()
}*/
