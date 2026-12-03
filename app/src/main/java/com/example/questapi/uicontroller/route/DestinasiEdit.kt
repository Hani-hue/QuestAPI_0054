package com.example.questapi.uicontroller.route

import com.example.questapi.R

object DestinasiEdit {
    override val route = "item_edit"
    override val titleRes = "Edit Siswa"

    const val itemIdArg = "idSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}