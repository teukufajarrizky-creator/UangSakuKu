package com.kelompok5.uangsakuku.util

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val localeIndonesia: Locale =
    Locale.Builder().setLanguage("id").setRegion("ID").build()

/** 15000 -> "Rp 15.000" */
fun formatRupiah(nilai: Long): String {
    val format = NumberFormat.getCurrencyInstance(localeIndonesia)
    format.maximumFractionDigits = 0
    format.minimumFractionDigits = 0
    return format.format(nilai)
}

/** Milidetik -> "27 Nov 2026, 14:30" */
fun formatTanggal(millis: Long): String =
    SimpleDateFormat("dd MMM yyyy, HH:mm", localeIndonesia).format(Date(millis))
