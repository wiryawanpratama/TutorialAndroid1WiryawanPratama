package com.example.tutorialandroid3wiryawanpratama

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MahasiswaViewModel : ViewModel() {

    val nama = MutableLiveData<String>()
    val nim = MutableLiveData<String>()
    val prodi = MutableLiveData<String>()
}
