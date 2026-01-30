package com.pomodorotimer.ui.screens

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private val pomodoro = Color(0xFFFF746C)
private val textColor = Color(0xFF2E2E2E)
private val primary = Color(0xFFFFDAD7)
private val accent = Color(0xFF4ECDC4)

@Composable
fun HomeScreen(){

    var timeLeft by remember { mutableIntStateOf(25*60) }
    var running by remember { mutableStateOf(false) }
    var state by remember { mutableStateOf("Studying") }

    LaunchedEffect(running) {
        while (running && (timeLeft>0)){
            delay(1000L)
            timeLeft-=1
        }
        if (timeLeft==0){
            running=false
        }
    }

    val minutes=timeLeft/60
    val seconds=timeLeft%60

    if (minutes==0 && seconds==0){
        state="Break"
    } else {
        state="Studying"
    }

    Column(
        modifier = Modifier
            .background(color = primary)
            .padding(top = 80.dp)
            .padding(all = 20.dp)
            .fillMaxWidth()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        Text(
            text = "Pomodoro Timer",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = accent
        )

        Spacer(modifier = Modifier.height(height = 30.dp))

        Text(
            text = state.toString(),
            fontSize = 22.sp,
            textAlign = TextAlign.Center,
            color = textColor
        )

        Spacer(modifier = Modifier.height(height = 30.dp))

        Row() { Text(
            text = minutes.toString(),
            fontSize = 70.sp,
            fontWeight = FontWeight.SemiBold,
            color = pomodoro
            )

            Text(
                text = ":",
                fontSize = 70.sp,
                fontWeight = FontWeight.Bold,
                color = pomodoro
            )

            Text(
                text = seconds.toString(),
                fontSize = 70.sp,
                fontWeight = FontWeight.Bold,
                color = pomodoro
            )


        }


        Spacer(modifier = Modifier.height(height = 30.dp))

        Row() {
            Button(onClick = {running=true},
            modifier = Modifier.size(size = 100.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = pomodoro,
                contentColor = textColor
            )) {
            Text(text = "Start",
                fontSize = 17.sp)
        }
            Spacer(modifier = Modifier.width(width = 10.dp))

            Button(onClick = {running=false
                timeLeft=25*60},
                modifier = Modifier.size(size = 100.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = pomodoro,
                    contentColor = textColor
                )) {
                Text(text = "Reset",
                    fontSize = 17.sp)}

            Spacer(modifier = Modifier.width(width = 10.dp))

            Button(onClick = {running=false},
                modifier = Modifier.size(size = 100.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = pomodoro,
                    contentColor = textColor
                )) {
                Text(text = "Pause",
                    fontSize = 17.sp)} }


    }
}

