package com.example.swapi.presentation.ui.utils

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.swapi.ui.theme.BackgroundColor
import com.example.swapi.ui.theme.ListItemBackgroundColor
import com.example.swapi.ui.theme.ListItemBorderColor
import com.example.swapi.ui.theme.MainLabelColor

@Composable
fun BaseListItem(
    label: String,
    text: String,
    labelColor: Color,
    labelWeight: FontWeight
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = ListItemBackgroundColor),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, ListItemBorderColor)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = label,
                color = labelColor,
                fontWeight = labelWeight
            )
            Spacer(modifier = Modifier.padding(vertical = 5.dp))
            Text(
                text = text,
                maxLines = 3
            )
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
private fun BaseListItemPreview() {
    Column(
        modifier = Modifier.padding(
            top = 30.dp,
            start = 20.dp,
            end = 20.dp
        ).background(BackgroundColor)
    ) {
        BaseListItem(
            label = "A New Hope",
            text = "It is a period of civil war.\r\nRebel spaceships, striking\r\nfrom a hidden base, have won\r\ntheir first victory against\r\nthe evil Galactic Empire.\r\n\r\nDuring the battle, Rebel\r\nspies managed to steal secret\r\nplans to the Empire's\r\nultimate weapon, the DEATH\r\nSTAR, an armored space\r\nstation with enough power\r\nto destroy an entire planet.",
            labelColor = Color.Black,
            labelWeight = FontWeight.Bold
        )

        BaseListItem(
            label = "Luke Skywalker",
            text = "Character description",
            labelColor = MainLabelColor,
            labelWeight = FontWeight.Medium
        )

        BaseListItem(
            label = "Birth Year",
            text = "19BBY",
            labelColor = Color.Black,
            labelWeight = FontWeight.Normal
        )
    }
}