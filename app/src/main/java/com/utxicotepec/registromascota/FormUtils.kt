package com.utxicotepec.registromascota

import android.content.Context
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

fun convertMillisToDate(millis: Long): String {
    val dateFormatter = DateTimeFormatter
        .ofLocalizedDate(FormatStyle.SHORT)
        .withLocale(Locale.getDefault())

    return LocalDateTime.ofInstant(
        Instant.ofEpochMilli(millis),
        ZoneId.of("UTC")
    ).format(dateFormatter)
}

fun foundErrors(
    context: Context,
    name: String,
    surname: String,
    height: String
): String? {
    return if (name.isBlank() || surname.isBlank() ||
        (height.toIntOrNull() ?: 0) < context.resources.getInteger(R.integer.height_min_value)
    ) {
        context.getString(R.string.form_invalid)
    } else {
        null
    }
}

fun mascotaFormatter(mascota: Mascota): String {
    val result = StringBuilder()
    result.append("Mascota: ${mascota.nombreMascota}\n")
    result.append("Dueño: ${mascota.nombreDueno}\n")
    result.append("Peso: ${mascota.peso} kg\n")
    result.append("Fecha de nacimiento: ${convertMillisToDate(mascota.fechaNacimiento)}\n")
    result.append("Especie: ${mascota.especie}\n")
    result.append("Señas particulares: ${mascota.senasParticulares}")
    return result.toString()
}