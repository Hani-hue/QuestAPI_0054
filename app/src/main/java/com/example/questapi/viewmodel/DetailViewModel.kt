package com.example.questapi.viewmodel

import android.annotation.SuppressLint

fun getSatuSiswa(){
    viewModelScope.launch {
        statusUIDetail = StatusUIDetail.Loading
        statusUIDetail = try {
            StatusUIDetail.Success(satusiswa = repositoryDataSiswa.getSatuSiswa(idSiswa))
        }
        catch (e: IOException){
            StatusUIDetail.Error
        }
        catch (e: HttpException){
            StatusUIDetail.Error
        }
    }
}

@SuppressLint("SuspiciousIndentation")
suspend fun hapusSatuSiswa() {
    val resp: Response<Void> = repositoryDataSiswa.hapusSatuSiswa(idSiswa)

    if (resp.isSuccessful){
        println("Sukses Hapus Data : ${resp.message()}")
    } else {
        println("Gagal Hapus Data : ${resp.errorBody()}")
    }
}
