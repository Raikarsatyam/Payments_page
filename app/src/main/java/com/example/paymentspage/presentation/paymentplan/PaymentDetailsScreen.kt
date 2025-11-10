package com.example.paymentspage.presentation.paymentplan

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.paymentspage.ui.theme.*
import com.example.paymentspage.utils.FormatUtils
import com.example.paymentspage.utils.StringResources

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentDetailsScreen(
    viewModel: PaymentDetailsViewModel = hiltViewModel(),
    onNextClicked: (Int, Int) -> Unit
) {
    val state = viewModel.state.value
    val downPaymentOptions = listOf(15, 20, 30, 50)
    val monthOptions = listOf(4, 6, 9)

    Scaffold(
        containerColor = BackgroundLight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = StringResources.SCREEN_TITLE_PAYMENT_PLAN,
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
                        onNextClicked(state.downPaymentPercentage!!, state.months!!)
                    },
                    enabled = state.downPaymentPercentage != null && state.months != null,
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(Spacing.large)
        ) {
            // Phone Info Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = BackgroundWhite
                ),
                shape = RoundedCornerShape(CardDimensions.cornerRadius),
                elevation = CardDefaults.cardElevation(defaultElevation = CardDimensions.elevationSmall)
            ) {
                Column(
                    modifier = Modifier.padding(Spacing.large)
                ) {
                    Text(
                        text = state.phoneName,
                        fontSize = TextSize.large,
                        fontWeight = FontWeight.SemiBold,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(Spacing.medium))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = StringResources.LABEL_TOTAL_PRICE,
                            fontSize = TextSize.medium,
                            color = TextSecondary
                        )
                        Text(
                            text = FormatUtils.formatCurrencyDecimal(state.price),
                            fontSize = TextSize.large,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                    }
                    if (state.downPaymentPercentage != null) {
                        Spacer(modifier = Modifier.height(Spacing.small))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = StringResources.LABEL_DOWN_PAYMENT,
                                fontSize = TextSize.medium,
                                color = TextSecondary
                            )
                            Text(
                                text = FormatUtils.formatCurrencyDecimal(state.price * state.downPaymentPercentage / 100.0),
                                fontSize = TextSize.large,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryBlue
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(Spacing.extraLarge))

            // Down Payment Section
            Text(
                text = StringResources.SECTION_DOWN_PAYMENT,
                fontSize = TextSize.large,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(Spacing.medium))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.medium)
            ) {
                downPaymentOptions.forEach { percentage ->
                    OptionChip(
                        text = "$percentage%",
                        isSelected = state.downPaymentPercentage == percentage,
                        onClick = {
                            viewModel.onEvent(PaymentDetailsEvent.DownPaymentChanged(percentage))
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.extraLarge))

            // Months Section
            Text(
                text = StringResources.SECTION_PAYMENT_TERM,
                fontSize = TextSize.large,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(Spacing.medium))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.medium)
            ) {
                monthOptions.forEach { months ->
                    OptionChip(
                        text = "$months\nMonths",
                        isSelected = state.months == months,
                        onClick = {
                            viewModel.onEvent(PaymentDetailsEvent.MonthsChanged(months))
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(Spacing.extraLarge))

            // Payment Summary
            if (state.paymentDetails != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = BackgroundWhite
                    ),
                    shape = RoundedCornerShape(CardDimensions.cornerRadius),
                    elevation = CardDefaults.cardElevation(defaultElevation = CardDimensions.elevationSmall)
                ) {
                    Column(
                        modifier = Modifier.padding(Spacing.large)
                    ) {
                        Text(
                            text = StringResources.SECTION_PAYMENT_SUMMARY,
                            fontSize = TextSize.large,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary,
                            modifier = Modifier.padding(bottom = Spacing.medium)
                        )

                        PaymentRow(
                            label = StringResources.LABEL_DOWN_PAYMENT,
                            value = FormatUtils.formatCurrencyDecimal(state.paymentDetails.downPaymentAmount)
                        )
                        Spacer(modifier = Modifier.height(Spacing.small))
                        PaymentRow(
                            label = StringResources.LABEL_MONTHLY_PAYMENT,
                            value = FormatUtils.formatCurrencyDecimal(state.paymentDetails.monthlyPayment),
                            isHighlighted = true
                        )
                        Spacer(modifier = Modifier.height(Spacing.small))
                        PaymentRow(
                            label = StringResources.LABEL_TOTAL_OUTSTANDING,
                            value = FormatUtils.formatCurrencyDecimal(state.paymentDetails.outstandingAmount)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun OptionChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(ButtonSize.optionChipHeight)
            .clickable { onClick() },
        shape = RoundedCornerShape(CardDimensions.buttonCornerRadius),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) PrimaryBlue else BackgroundWhite
        ),
        border = if (!isSelected) BorderStroke(CardDimensions.elevationSmall, BorderLight) else null,
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) CardDimensions.elevationMedium else CardDimensions.elevationSmall
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontSize = TextSize.large,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                color = if (isSelected) BackgroundWhite else TextPrimary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun PaymentRow(
    label: String,
    value: String,
    isHighlighted: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = TextSize.medium,
            color = TextSecondary
        )
        Text(
            text = value,
            fontSize = if (isHighlighted) TextSize.extraLarge else TextSize.large,
            fontWeight = FontWeight.Bold,
            color = if (isHighlighted) PrimaryBlue else TextPrimary
        )
    }
}
