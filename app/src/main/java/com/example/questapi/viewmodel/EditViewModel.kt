package com.example.questapi.viewmodel

import com.example.questapi.modeldata.DataSiswa

class EditViewModel {
    sealed interface StatusUIDetail {
        data class Success(val satusiswa: DataSiswa) : StatusUIDetail
        object Error : StatusUIDetail
        object Loading : StatusUIDetail
    }
}