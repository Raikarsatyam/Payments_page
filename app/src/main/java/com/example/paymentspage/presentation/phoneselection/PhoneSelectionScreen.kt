package com.example.paymentspage.presentation.phoneselection

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.paymentspage.domain.model.Phone
import com.example.paymentspage.ui.theme.*
import com.example.paymentspage.utils.FormatUtils
import com.example.paymentspage.utils.StringResources

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhoneSelectionScreen(
    viewModel: PhoneSelectionViewModel = hiltViewModel(),
    onNavigateToPaymentDetails: (String, Double) -> Unit
) {
    val state = viewModel.state.value
    val selectedPhone = remember { mutableStateOf<Phone?>(null) }

    Scaffold(
        containerColor = BackgroundLight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = StringResources.SCREEN_TITLE_SELECT_PHONE,
                        fontWeight = FontWeight.Bold,
                        fontSize = TextSize.xxLarge
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundWhite,
                    titleContentColor = TextPrimary
                )
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = CardDimensions.elevationXLarge,
                color = BackgroundWhite
            ) {
                Button(
                    onClick = {
                        selectedPhone.value?.let {
                            onNavigateToPaymentDetails(it.name, it.price)
                        }
                    },
                    enabled = selectedPhone.value != null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Spacing.large)
                        .height(ButtonSize.height),
                    shape = RoundedCornerShape(CardDimensions.buttonCornerRadius),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlue,
                        disabledContainerColor = DisabledBackground
                    )
                ) {
                    Text(
                        text = StringResources.BUTTON_CONTINUE,
                        fontSize = TextSize.large,
                        fontWeight = FontWeight.SemiBold,
                        color = BackgroundWhite
                    )
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = Spacing.large),
            verticalArrangement = Arrangement.spacedBy(Spacing.medium),
            contentPadding = PaddingValues(vertical = Spacing.large)
        ) {
            items(state.phones) { phone ->
                PhoneCard(
                    phone = phone,
                    isSelected = selectedPhone.value == phone,
                    onSelect = { selectedPhone.value = phone }
                )
            }
        }
    }
}

@Composable
fun PhoneCard(
    phone: Phone,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect() },
        shape = RoundedCornerShape(CardDimensions.cornerRadius),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) CardDimensions.elevationLarge else CardDimensions.elevationSmall
        ),
        colors = CardDefaults.cardColors(
            containerColor = BackgroundWhite
        ),
        border = if (isSelected)
            BorderStroke(CardDimensions.borderWidth, PrimaryBlue)
        else
            null
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Spacing.large),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Phone Icon
            Box(
                modifier = Modifier
                    .size(IconSize.large)
                    .clip(RoundedCornerShape(CardDimensions.cornerRadius))
                    .background(IconBackground),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Phone,
                    contentDescription = null,
                    tint = IconGray,
                    modifier = Modifier.size(IconSize.medium)
                )
            }

            Spacer(modifier = Modifier.width(Spacing.large))

            // Phone Details
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = phone.name,
                    fontSize = TextSize.normal,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(Spacing.extraSmall))
                Text(
                    text = FormatUtils.formatCurrencyDecimal(phone.price),
                    fontSize = TextSize.extraLarge,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryBlue
                )
            }

            // Selection Indicator
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = StringResources.LABEL_SELECTED,
                    tint = PrimaryBlue,
                    modifier = Modifier.size(IconSize.medium)
                )
            }
        }
    }
}
