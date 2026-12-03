package com.example.questapi.viewmodel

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