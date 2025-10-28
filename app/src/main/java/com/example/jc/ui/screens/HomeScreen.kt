package com.example.jc.ui.screens

import android.R.drawable
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.jc.R
import com.example.jc.data.Contact
import com.example.jc.navigation.navigateAddToContact
import com.example.jc.navigation.navigateToContact
import com.example.jc.ui.view_model.HomeViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = koinViewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.selectContacts()
    }

    val contacts by viewModel.selectedContacts.collectAsState()
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .wrapContentSize()
                .padding(horizontal = 26.dp, vertical = 8.dp)
                .padding(top = 26.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = stringResource(R.string.contacts),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier
                    .padding(end = 10.dp)
                    .weight(1f)
            )
            IconButton(
                onClick = { navController.navigateAddToContact() },
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = stringResource(R.string.create_contact),
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
        LazyColumn {
            items(contacts.size) { index ->
                val contact = contacts[index]
                ContactView(
                    contact = contact,
                    onClick = { contact ->
                        navController.navigateToContact(contact.id)
                    }
                )
                Divider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}

@Composable
fun ContactView(
    contact: Contact,
    onClick: (Contact) -> Unit
) {
    val fio = "${contact.familyName} ${contact.name} ${contact.surname ?: ""}".trim()
    val initials = getFirstLettersAdvanced(fio)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .clickable { onClick(contact) },
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.wrapContentSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = stringResource(R.string.contacts_avatar),
                colorFilter = ColorFilter.tint(Color.Gray)
            )
            Text(
                text = initials,
                fontSize = 20.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = fio,
            fontSize = 20.sp,
            modifier = Modifier.padding(start = 16.dp),
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold
        )

        if (contact.isFavorite) {
            Image(
                painter = painterResource(id = drawable.star_big_on),
                contentDescription = stringResource(R.string.remove_from_favorites),
                modifier = Modifier.size(32.dp)
            )
        } else {
            Image(
                painter = painterResource(id = drawable.star_big_off),
                contentDescription = stringResource(R.string.add_to_favorites),
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

fun getFirstLettersAdvanced(text: String): String {
    return text.trim()
        .split("\\s+".toRegex())
        .filter { it.isNotBlank() }
        .joinToString("") { it.first().uppercase() }
}