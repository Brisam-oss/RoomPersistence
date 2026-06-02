package edu.itvo.roompersistence.presentation.Stadium.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Stadium
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import edu.itvo.roompersistence.domain.model.Stadium
import edu.itvo.roompersistence.presentation.core.components.BaseCard

@Composable
fun StadiumItem(
    stadium: Stadium,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {

    BaseCard {

        Column(
            modifier = Modifier.Companion.padding(16.dp)
        ) {

            Row(
                modifier = Modifier.Companion.fillMaxWidth(),
                verticalAlignment = Alignment.Companion.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {


                if (stadium.photo != null) {

                    AsyncImage(
                        model = stadium.photo,
                        contentDescription = stadium.name,
                        modifier = Modifier.Companion
                            .size(96.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Companion.Crop
                    )

                } else {

                    Box(
                        modifier = Modifier.Companion.size(96.dp),
                        contentAlignment = Alignment.Companion.Center
                    ) {

                        Icon(
                            imageVector = Icons.Default.Stadium,
                            contentDescription = null,
                            modifier = Modifier.Companion.size(48.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier.Companion.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    Text(
                        text = stadium.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Companion.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Companion.Ellipsis
                    )

                    Spacer(modifier = Modifier.Companion.height(4.dp))

                    Text(
                        text = stadium.city,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1,
                        overflow = TextOverflow.Companion.Ellipsis
                    )

                    Text(
                        text = stadium.country,
                        style = MaterialTheme.typography.bodySmall
                    )

                    Text(
                        text = "Capacity: ${stadium.capacity}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(modifier = Modifier.Companion.height(12.dp))

            HorizontalDivider()

            Row(
                modifier = Modifier.Companion.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {

                TextButton(onClick = onEditClick) {
                    Text("Edit")
                }

                TextButton(onClick = onDeleteClick) {
                    Text("Delete")
                }
            }
        }
    }
}