package com.example.jettest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    private val contact = Contact(
        name = "Джасин",
        surname = null,
        familyName = "Натаэль",
        isFavorite = true,
        phone = "Еще не изобрели",
        address = "Последний раз видели в гор. Кеймлин, Андорская область.",
        email = "asmodian@shayol-ghul.com"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ContactDetails(contact) }
    }

    @Composable
    fun ContactDetails(contact: Contact) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .weight(0.25F),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ProfileIcon(contact)
                if (contact.surname != null) {
                    Text(text = "${contact.name} ${contact.surname}", fontSize = 16.sp)
                } else Text(text = contact.name, fontSize = 16.sp)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = contact.familyName, fontSize = 18.sp)
                    if (contact.isFavorite) {
                        Image(
                            painter = painterResource(android.R.drawable.star_big_on),
                            contentDescription = ""
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.75F)
            ) {
                RowInfo(title = stringResource(R.string.phone), content = contact.phone)
                RowInfo(title = stringResource(R.string.address), content = contact.address)
                if (contact.email != null) {
                    RowInfo(title = stringResource(R.string.email), content = contact.email)
                }
            }
        }
    }

    @Composable
    private fun ProfileIcon(contact: Contact) {
        if (contact.imageRes != null) {
            Image(
                painter = painterResource(id = contact.imageRes),
                contentDescription = "",
                Modifier
                    .size(150.dp)
                    .padding(all = 8.dp)
            )
        } else {
            Box(
                Modifier
                    .size(150.dp),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painter = painterResource(R.drawable.circle),
                    tint = Color.LightGray,
                    contentDescription = "null"
                )
                Text(
                    text = "${contact.name.take(1)}${contact.familyName.take(1)}",
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    @Composable
    private fun RowInfo(title: String, content: String) {
        Row(modifier = Modifier.padding(bottom = 16.dp)) {
            Text(
                modifier = Modifier.weight(0.5F),
                style = TextStyle(
                    textAlign = TextAlign.End,
                    fontStyle = FontStyle.Italic
                ),
                text = title
            )
            Text(
                modifier = Modifier
                    .weight(0.5F)
                    .padding(start = 5.dp),
                text = content
            )
        }
    }

    @Preview(name = "portrait", showSystemUi = true)
    @Composable
    private fun Contact1Preview() {
        ContactDetails(
            contact = Contact(
                name = "Евгений",
                surname = "Андреевич",
                familyName = "Лукашин",
                isFavorite = true,
                phone = "+7 495 495 95 95",
                address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                email = "ELukishin@practicum.ru"
            )
        )
    }

    @Preview(name = "portrait", showSystemUi = true)
    @Composable
    private fun Contact2Preview() {
        ContactDetails(
            contact = Contact(
                name = "Василий",
                familyName = "Кузякин",
                imageRes = R.drawable.ic_launcher_background,
                phone = "---",
                address = "Ивановская область, дер. Крутово, д. 4"
            )
        )
    }

    data class Contact(
        val name: String, //Имя
        val surname: String? = null, //Отчество
        val familyName: String, //Фамилия
        val imageRes: Int? = null, //Ресурс фотографии
        val isFavorite: Boolean = false, //Признак избранного контакта
        val phone: String, //Телефон
        val address: String, //Адрес
        val email: String? = null, //E-mail
    )

}