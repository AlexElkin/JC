package com.example.jc.ui.screens

import android.R.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jc.R
import com.example.jc.data.Contact
import com.example.jc.ui.theme.JCTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen( //тут должно быть ContactDetails,но так как у меня это экран..пошу понять и простить.
    contact: Contact,
    onFavoriteToggle: (Boolean) -> Unit = {},
    onBack: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.contact),
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                ContactHeaderSection(
                    contact = contact,
                    onFavoriteToggle = onFavoriteToggle
                )

                Spacer(modifier = Modifier.height(24.dp))

                ContactInfoSection(contact = contact)
            }
        }
    }
}

@Composable
private fun ContactHeaderSection(
    contact: Contact,
    onFavoriteToggle: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactAvatar(
                contact = contact,
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = getFullName(contact),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            IconButton(
                onClick = { onFavoriteToggle(!contact.isFavorite) },
                modifier = Modifier.size(48.dp)
            ) {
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
    }
}

@Composable
private fun ContactInfoSection(contact: Contact) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        InfoCard(
            title = "Телефон",
            value = contact.phone,
            icon = Icons.Default.Phone
        )

        InfoCard(
            title = "Адрес",
            value = contact.address,
            icon = Icons.Default.LocationOn
        )

        contact.email?.let { email ->
            InfoCard(
                title = "E-mail",
                value = email,
                icon = Icons.Default.Email
            )
        }
    }
}

@Composable
private fun ContactAvatar(
    contact: Contact,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        if (contact.imageRes != null) {
            Image(
                painter = painterResource(id = contact.imageRes),
                contentDescription = stringResource(R.string.contacts_photo),
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
        } else {
            Image(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = stringResource(R.string.contacts_avatar),
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier
                    .fillMaxSize()
                    .size(120.dp)
            )
            Text(
                text = getInitials(contact),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun InfoCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

private fun getFullName(contact: Contact): String {
    return listOfNotNull(
        contact.familyName,
        contact.name,
        contact.surname
    ).joinToString(" ").trim()
}

private fun getInitials(contact: Contact): String {
    return listOfNotNull(
        contact.familyName,
        contact.name
    ).take(2)
        .filter { it.isNotBlank() }
        .joinToString("") { it.first().uppercase() }
        .ifEmpty { "?" }
}

@Preview(showBackground = true)
@Composable
fun ContactDetailScreenPreview() {
    JCTheme {
        ContactScreen(
            contact = Contact(
                id = 1,
                name = stringResource(R.string.test_name),
                surname = stringResource(R.string.test_surname),
                familyName = stringResource(R.string.test_familyName),
                phone = stringResource(R.string._7_123_456_78_90),
                address = stringResource(R.string.test_address),
                email = stringResource(R.string.test_email),
                isFavorite = true
            ),
            onBack = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ContactDetailScreenWithoutOptionalFieldsPreview() {
    JCTheme {
        ContactScreen(
            contact = Contact(
                id = 2,
                name = stringResource(R.string.test_name),
                familyName = stringResource(R.string.test_familyName),
                imageRes = R.drawable.treeoflight3,
                phone = stringResource(R.string._7_123_456_78_90),
                address = stringResource(R.string.test_address),
                isFavorite = false
            ),
            onBack = {}
        )
    }
}