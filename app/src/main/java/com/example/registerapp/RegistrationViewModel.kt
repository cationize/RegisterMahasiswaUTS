package com.example.registerapp

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*

class RegistrationViewModel : ViewModel() {

    // States
    private val _nim = MutableStateFlow("")
    val nim: StateFlow<String> = _nim.asStateFlow()

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _phone = MutableStateFlow("")
    val phone: StateFlow<String> = _phone.asStateFlow()

    private val _gender = MutableStateFlow("Laki-laki")
    val gender: StateFlow<String> = _gender.asStateFlow()

    private val _kelas = MutableStateFlow("RKS 2A")
    val kelas: StateFlow<String> = _kelas.asStateFlow()

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword: StateFlow<String> = _confirmPassword.asStateFlow()

    // Validation States (Supporting Text)
    val nimError: StateFlow<String?> = _nim.map {
        if (it.isEmpty()) null
        else if (it.length < 8) "NIM minimal 8 digit"
        else if (!it.all { c -> c.isDigit() }) "NIM harus berupa angka"
        else null
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val nameError: StateFlow<String?> = _name.map {
        if (it.isEmpty()) null
        else if (it.length < 8) "Nama minimal 8 karakter"
        else null
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val phoneError: StateFlow<String?> = _phone.map {
        if (it.isEmpty()) null
        else if (it.length < 10 || it.length > 13) "Nomor telepon 10-13 digit"
        else if (!it.all { c -> c.isDigit() }) "Harus berupa angka"
        else null
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val emailError: StateFlow<String?> = _email.map {
        if (it.isEmpty()) null
        else if (!Patterns.EMAIL_ADDRESS.matcher(it).matches()) "Format email tidak valid"
        else null
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val passwordError: StateFlow<String?> = _password.map {
        if (it.isEmpty()) null
        else if (it.length < 8) "Password minimal 8 karakter"
        else null
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val confirmPasswordError: StateFlow<String?> = combine(_password, _confirmPassword) { p, cp ->
        if (cp.isEmpty()) null
        else if (p != cp) "Konfirmasi password tidak cocok"
        else null
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // Main logic for the Register Button
    val canSubmit: StateFlow<Boolean> = combine(
        _nim, _name, _phone, _email, _password, _confirmPassword
    ) { values ->
        val n = values[0]
        val nm = values[1]
        val ph = values[2]
        val em = values[3]
        val pw = values[4]
        val cpw = values[5]

        val nValid = n.length >= 8 && n.all { it.isDigit() }
        val nmValid = nm.length >= 8
        val phValid = ph.length in 10..13 && ph.all { it.isDigit() }
        val emValid = Patterns.EMAIL_ADDRESS.matcher(em).matches()
        val pwValid = pw.length >= 8
        val cpwValid = cpw == pw && cpw.isNotEmpty()

        nValid && nmValid && phValid && emValid && pwValid && cpwValid
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    // Update Functions
    fun updateNim(value: String) { _nim.value = value }
    fun updateName(value: String) { _name.value = value }
    fun updatePhone(value: String) { _phone.value = value }
    fun updateGender(value: String) { _gender.value = value }
    fun updateKelas(value: String) { _kelas.value = value }
    fun updateEmail(value: String) { _email.value = value }
    fun updatePassword(value: String) { _password.value = value }
    fun updateConfirmPassword(value: String) { _confirmPassword.value = value }

    fun resetForm() {
        _nim.value = ""
        _name.value = ""
        _phone.value = ""
        _gender.value = "Laki-laki"
        _kelas.value = "RKS 2A"
        _email.value = ""
        _password.value = ""
        _confirmPassword.value = ""
    }
}
