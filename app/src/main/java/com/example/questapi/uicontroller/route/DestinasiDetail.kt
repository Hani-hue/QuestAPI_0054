package com.example.questapi.uicontroller.route

import com.example.questapi.R
import com.example.questapi.uicontroller.DestinasiNavigasi

object DestinasiDetail: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = "Detail Siswa"

    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}