package com.example.mushcap.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mushcap.R
import com.example.mushcap.ui.icons.common.arrow_back
import com.example.mushcap.ui.theme.MushCapTheme

@Composable
fun BackArrow(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    tint: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {

    Row(
        modifier = modifier
            .background(
                Color.Transparent,
                shape = CircleShape
            )
            .clickable(
                onClick = onBackClick
            ),
    ) {

        Icon(
            modifier = Modifier
                //-4dp to make icon inside stick to left edge
                .offset(x = (-4).dp)
            ,
            imageVector = arrow_back,
            contentDescription = stringResource(R.string.back_arrow),
            tint = tint
        )
    }

}

@Preview
@Composable
fun BackArrowPreview() {
    MushCapTheme {
        BackArrow(
            onBackClick = {  },
        )
    }
}