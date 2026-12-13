package com.example.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.R
import com.example.localization.AppStrings
import com.example.model.AppLanguage
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.IslamicGeometricBackground
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

@Composable
fun AuthScreen(
    selectedLanguage: AppLanguage,
    onSelectLanguage: (AppLanguage) -> Unit,
    onAuthSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val strings = AppStrings.forLanguage(selectedLanguage)
    val isSomali = selectedLanguage.code == "so"
    val isArabic = selectedLanguage.code == "ar"

    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var isRegisterMode by remember { mutableStateOf(false) }
    var acceptedTerms by remember { mutableStateOf(false) }
    var legalDialog by remember { mutableStateOf<String?>(null) }

    val emailLabel = if (isSomali) "Email" else if (isArabic) "البريد الإلكتروني" else "Email"
    val passwordLabel = if (isSomali) "Password" else if (isArabic) "كلمة المرور" else "Password"
    val signInLabel = if (isSomali) "Gal" else if (isArabic) "تسجيل الدخول" else "Sign in"
    val registerLabel = if (isSomali) "Samee akoon" else if (isArabic) "إنشاء حساب" else "Create account"
    val showLabel = if (isSomali) "Show password" else if (isArabic) "إظهار كلمة المرور" else "Show password"
    val hideLabel = if (isSomali) "Hide password" else if (isArabic) "إخفاء كلمة المرور" else "Hide password"
    val termsLabel = if (isSomali) "Waan aqbalay Terms & Privacy Policy" else if (isArabic) "أوافق على الشروط وسياسة الخصوصية" else "I agree to the Terms & Privacy Policy"

    LaunchedEffect(Unit) {
        attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = onAuthSuccess,
            onUnauthenticated = { },
            scope = scope
        )
    }

    if (legalDialog != null) {
        AlertDialog(
            onDismissRequest = { legalDialog = null },
            title = { Text(if (legalDialog == "terms") "Terms of Use" else "Privacy Policy") },
            text = {
                Text(
                    if (legalDialog == "terms")
                        "Use this Islamic learning app respectfully and lawfully. Keep your account details secure. Do not misuse the quizzes, lessons, or community features. The app content is provided for learning and general information."
                    else
                        "Your email and account information are used to create and secure your account and provide app features. Authentication is handled by Firebase. Do not share your password. You can sign out from your profile."
                )
            },
            confirmButton = { TextButton(onClick = { legalDialog = null }) { Text("OK") } }
        )
    }

    Box(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
    ) {
        IslamicGeometricBackground()
        Column(
            modifier = Modifier.fillMaxSize().safeDrawingPadding().verticalScroll(rememberScrollState()).padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp).height(190.dp).clip(RoundedCornerShape(24.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_islamic_banner),
                    contentDescription = strings.onboardingHeadline,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier.fillMaxSize().background(
                        Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.25f), EmeraldDark.copy(alpha = 0.85f)))
                    ).padding(20.dp),
                    contentAlignment = Alignment.BottomStart
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(shape = RoundedCornerShape(50), color = Color.White.copy(alpha = 0.18f)) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.MenuBook, null, tint = Color.White, modifier = Modifier.size(16.dp))
                                Text(strings.welcomeTitle, color = Color.White, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                        Text(strings.onboardingHeadline, color = Color.White, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.Language, contentDescription = strings.selectLanguage, tint = MaterialTheme.colorScheme.primary)
                        Text(strings.selectLanguage, style = MaterialTheme.typography.titleMedium)
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AppLanguage.entries.forEach { lang ->
                            val selected = lang == selectedLanguage
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectLanguage(lang) },
                                modifier = Modifier.weight(1f).testTag("onboarding_lang_${lang.code}"),
                                label = { Text(lang.nativeLabel, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) },
                                leadingIcon = if (selected) ({ Icon(Icons.Filled.CheckCircle, null, modifier = Modifier.size(16.dp)) }) else null,
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        }
                    }
                    Text(strings.onboardingSubtitle, style = MaterialTheme.typography.bodyLarge)
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                            Icon(Icons.Filled.VerifiedUser, null, tint = EmeraldPrimary, modifier = Modifier.size(20.dp))
                            Text(strings.onboardingTrustNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth().widthIn(max = 600.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(if (isRegisterMode) registerLabel else signInLabel, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it.trim() },
                        modifier = Modifier.fillMaxWidth().testTag("email_field"),
                        label = { Text(emailLabel) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        modifier = Modifier.fillMaxWidth().testTag("password_field"),
                        label = { Text(passwordLabel) },
                        singleLine = true,
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            IconButton(onClick = { showPassword = !showPassword }) {
                                Icon(if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility, contentDescription = if (showPassword) hideLabel else showLabel)
                            }
                        }
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(checked = acceptedTerms, onCheckedChange = { acceptedTerms = it })
                        Text(termsLabel, style = MaterialTheme.typography.bodySmall)
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextButton(onClick = { legalDialog = "terms" }) { Text("Terms") }
                        TextButton(onClick = { legalDialog = "privacy" }) { Text("Privacy Policy") }
                    }
                    if (errorMessage != null) {
                        Surface(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.errorContainer) {
                            Text(errorMessage.orEmpty(), color = MaterialTheme.colorScheme.onErrorContainer, modifier = Modifier.padding(12.dp))
                        }
                    }
                    Button(
                        onClick = {
                            errorMessage = null
                            if (!acceptedTerms) {
                                errorMessage = if (isSomali) "Fadlan aqbal Terms & Privacy Policy." else "Please accept the Terms & Privacy Policy."
                            } else if (email.isBlank() || password.length < 6) {
                                errorMessage = if (isSomali) "Geli email sax ah iyo password ugu yaraan 6 xaraf ah." else "Enter a valid email and a password with at least 6 characters."
                            } else {
                                isLoading = true
                                scope.launch {
                                    try {
                                        if (isRegisterMode) {
                                            Firebase.auth.createUserWithEmailAndPassword(email, password).await()
                                        } else {
                                            Firebase.auth.signInWithEmailAndPassword(email, password).await()
                                        }
                                        onAuthSuccess()
                                    } catch (e: Exception) {
                                        errorMessage = e.localizedMessage ?: "Authentication failed. Please try again."
                                    } finally {
                                        isLoading = false
                                    }
                                }
                            }
                        },
                        enabled = !isLoading,
                        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("email_auth_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary, contentColor = Color.White)
                    ) {
                        if (isLoading) CircularProgressIndicator(Modifier.size(22.dp), color = Color.White, strokeWidth = 2.dp)
                        else Text(if (isRegisterMode) registerLabel else signInLabel, fontWeight = FontWeight.SemiBold)
                    }
                    TextButton(
                        onClick = { isRegisterMode = !isRegisterMode; errorMessage = null },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (isRegisterMode) "Already have an account? Sign in" else "New here? Create account")
                    }
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        HorizontalDivider(Modifier.weight(1f))
                        Text("  OR  ", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        HorizontalDivider(Modifier.weight(1f))
                    }
                    Button(
                        onClick = {
                            if (!acceptedTerms) {
                                errorMessage = if (isSomali) "Fadlan aqbal Terms & Privacy Policy." else "Please accept the Terms & Privacy Policy."
                            } else {
                                isLoading = true
                                errorMessage = null
                                onGoogleSignInClicked(
                                    context = context,
                                    credentialManager = credentialManager,
                                    onAuthSuccess = { isLoading = false; onAuthSuccess() },
                                    onAuthError = { msg -> isLoading = false; errorMessage = msg },
                                    scope = scope,
                                    onAuthCancelled = { isLoading = false }
                                )
                            }
                        },
                        enabled = !isLoading,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldDark, contentColor = Color.White),
                        modifier = Modifier.fillMaxWidth().height(54.dp).testTag("google_sign_in_button")
                    ) {
                        if (isLoading) CircularProgressIndicator(Modifier.size(22.dp), color = Color.White, strokeWidth = 2.dp)
                        else Text(strings.signInWithGoogle, style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}
