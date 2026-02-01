package ru.vchernysheva.thousandscourses.feature.auth.signIn

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.vchernysheva.thousandscourses.feature.auth.validation.ValidationResult
import ru.vchernysheva.thousandscourses.feature.auth.validation.AuthInputValidator
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val validator: AuthInputValidator
) : ViewModel() {

    private val _email = MutableStateFlow("")
    val email = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    private val _emailError = MutableStateFlow<Int?>(null)
    val emailError = _emailError.asStateFlow()

    private val _passwordError = MutableStateFlow<Int?>(null)
    val passwordError = _passwordError.asStateFlow()

    private val _isSignInEnabled = MutableStateFlow(false)
    val isSignInEnabled = _isSignInEnabled.asStateFlow()

    fun onEmailChanged(newEmailRaw: String) {
        val newEmail = validator.removeCyrillicLetters(newEmailRaw)
        _email.value = newEmail

        _emailError.value = when (val res = validator.validateEmail(newEmail)) {
            ValidationResult.Valid -> null
            is ValidationResult.Invalid -> res.messageRes
        }

        checkButtonState()
    }

    fun onPasswordChanged(newPassword: String) {
        _password.value = newPassword

        _passwordError.value = when (val res = validator.validatePassword(newPassword)) {
            ValidationResult.Valid -> null
            is ValidationResult.Invalid -> res.messageRes
        }

        checkButtonState()
    }

    private fun checkButtonState() {
        val emailOk = validator.validateEmail(_email.value) is ValidationResult.Valid
        val passOk = validator.validatePassword(_password.value) is ValidationResult.Valid
        _isSignInEnabled.value = emailOk && passOk
    }
}
