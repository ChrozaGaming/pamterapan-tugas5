package com.example.tugas5.navigation

import android.net.Uri

sealed class Routes(val route: String) {
    data object Login : Routes("login")
    data object Daftar : Routes("daftar")
    // Detail dengan arg opsional nim & nama (default "-")
    data object Detail : Routes("detail?nim={nim}&nama={nama}") {
        fun create(nim: String = "-", nama: String = "-"): String {
            val n1 = Uri.encode(if (nim.isBlank()) "-" else nim)
            val n2 = Uri.encode(if (nama.isBlank()) "-" else nama)
            return "detail?nim=$n1&nama=$n2"
        }
    }
}
