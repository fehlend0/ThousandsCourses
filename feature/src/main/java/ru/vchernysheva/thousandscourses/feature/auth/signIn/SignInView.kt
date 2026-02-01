package ru.vchernysheva.thousandscourses.feature.auth.signIn

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.vchernysheva.thousandscourses.feature.R
import ru.vchernysheva.thousandscourses.core.links.ExternalLinks
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.FilledButton
import ru.vchernysheva.thousandscourses.core.ui.reusable.textElements.Headline
import ru.vchernysheva.thousandscourses.core.ui.reusable.textElements.InputField
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.ImageButton
import ru.vchernysheva.thousandscourses.core.ui.reusable.buttons.InlineButton
import androidx.core.net.toUri

@Composable
fun SignInView(viewModel: SignInViewModel, navigateToMainView: () -> Unit) {
    val context = LocalContext.current

    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val emailErrorRes by viewModel.emailError.collectAsState()
    val passwordErrorRes by viewModel.passwordError.collectAsState()
    val isEnabled by viewModel.isSignInEnabled.collectAsState()

    fun redirect(url: String) {
        context.startActivity(
            Intent(Intent.ACTION_VIEW, url.toUri())
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.size(100.dp))

        Headline(text = stringResource(R.string.sign_in), textAlign = TextAlign.Left)

        Spacer(modifier = Modifier.size(28.dp))

        InputField(
            value = email,
            onValueChange = viewModel::onEmailChanged,
            modifier = Modifier
                .fillMaxWidth(),
            label = stringResource(R.string.email_label),
            placeholder = { Text(stringResource(R.string.example_gmail_com)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            errorText = emailErrorRes?.let { stringResource(it) }
        )

        Spacer(modifier = Modifier.size(8.dp))

        InputField(
            value = password,
            onValueChange = viewModel::onPasswordChanged,
            modifier = Modifier
                .fillMaxWidth(),
            label = stringResource(R.string.password),
            placeholder = { Text(stringResource(R.string.enter_password)) },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = PasswordVisualTransformation(),
            errorText = passwordErrorRes?.let { stringResource(it) }
        )

        Spacer(modifier = Modifier.size(24.dp))

        FilledButton(
            text = stringResource(R.string.sign_in),
            onClick = { navigateToMainView() },
            enabled = isEnabled
        )

        Spacer(modifier = Modifier.size(16.dp))

        InlineButton(
            onClick = {},
            text = stringResource(R.string.no_account),
            buttonText = stringResource(R.string.sign_up)
        )

        Spacer(modifier = Modifier.size(8.dp))

        InlineButton(
            onClick = {},
            buttonText = stringResource(R.string.forgot_password)
        )

        Spacer(modifier = Modifier.size(32.dp))

        HorizontalDivider(
            modifier = Modifier.fillMaxWidth(),
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(modifier = Modifier.size(32.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ImageButton(
                onClick = { redirect(url = ExternalLinks.VK) },
                image = painterResource(R.drawable.vk),
                contentDescription = stringResource(R.string.vk),
                modifier = Modifier.weight(1f)
            )
            ImageButton(
                onClick = { redirect(url = ExternalLinks.OK) },
                image = painterResource(R.drawable.ok),
                contentDescription = stringResource(R.string.ok),
                modifier = Modifier.weight(1f)
            )
        }
    }
}