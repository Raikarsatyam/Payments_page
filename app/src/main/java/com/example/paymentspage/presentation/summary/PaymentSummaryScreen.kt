package com.example.paymentspage.presentation.summary

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.paymentspage.ui.theme.*
import com.example.paymentspage.utils.FormatUtils
import com.example.paymentspage.utils.StringResources

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaymentSummaryScreen(
    viewModel: PaymentSummaryViewModel = hiltViewModel()
) {
    val state = viewModel.state

    Scaffold(
        containerColor = BackgroundWhite,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = StringResources.SCREEN_TITLE_CONFIRM_INFO,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = TextSize.extraLarge
                    )
                },
                actions = {
                    IconButton(onClick = { /* Handle close */ }) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = StringResources.LABEL_CLOSE,
                            tint = IconGray
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundWhite,
                    titleContentColor = TextPrimary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = Spacing.extraLarge),
                contentPadding = PaddingValues(vertical = Spacing.extraLarge)
            ) {
                // Payment Information Rows
                item {
                    InfoRow(
                        label = StringResources.LABEL_PAYMENT_TERM,
                        value = String.format(StringResources.FORMAT_MONTHS, state.months)
                    )
                }
                
                item {
                    Spacer(modifier = Modifier.height(Spacing.extraLarge - Spacing.extraSmall))
                    InfoRow(
                        label = StringResources.LABEL_REPAYMENT_OPTIONS,
                        value = StringResources.LABEL_BY_MONTH
                    )
                }
                
                item {
                    Spacer(modifier = Modifier.height(Spacing.extraLarge - Spacing.extraSmall))
                    InfoRow(
                        label = StringResources.LABEL_TOTAL_PRICE,
                        value = FormatUtils.formatCurrency(state.price)
                    )
                }
                
                item {
                    state.paymentDetails?.let {
                        Spacer(modifier = Modifier.height(Spacing.extraLarge - Spacing.extraSmall))
                        InfoRow(
                            label = StringResources.LABEL_DOWN_PAYMENT,
                            value = FormatUtils.formatCurrency(it.downPaymentAmount),
                            valueColor = PrimaryBlueLight
                        )
                    }
                }
                
                item {
                    state.paymentDetails?.let {
                        Spacer(modifier = Modifier.height(Spacing.extraLarge - Spacing.extraSmall))
                        InfoRow(
                            label = StringResources.LABEL_TOTAL_OUTSTANDING,
                            value = FormatUtils.formatCurrency(it.outstandingAmount),
                            valueColor = PrimaryBlueLight
                        )
                    }
                }

                // Repayment Plan Section
                item {
                    Spacer(modifier = Modifier.height(Spacing.xxxLarge))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = StringResources.SECTION_REPAYMENT_PLAN,
                            fontSize = TextSize.large,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Text(
                            text = String.format(StringResources.FORMAT_TOTAL_TERMS, state.months),
                            fontSize = TextSize.medium,
                            color = TextTertiary
                        )
                    }
                    Spacer(modifier = Modifier.height(Spacing.extraLarge - Spacing.extraSmall))
                }

                // Repayment Schedule Items
                itemsIndexed(state.repaymentPlan) { index, (_, date) ->
                    RepaymentTimelineItem(
                        date = date,
                        amount = state.paymentDetails?.monthlyPayment ?: 0.0,
                        termNumber = index + 1,
                        isLast = index == state.repaymentPlan.lastIndex
                    )
                }
            }

            // Confirm Button
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = CardDimensions.elevationXLarge,
                color = BackgroundWhite
            ) {
                Button(
                    onClick = { /* Handle confirm */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Spacing.extraLarge, vertical = Spacing.large)
                        .height(ButtonSize.height),
                    shape = RoundedCornerShape(CardDimensions.buttonCornerRadius),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryBlue
                    )
                ) {
                    Text(
                        text = StringResources.BUTTON_CONFIRM,
                        fontSize = TextSize.large,
                        fontWeight = FontWeight.SemiBold,
                        color = BackgroundWhite
                    )
                }
            }
        }
    }
}

@Composable
fun InfoRow(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color = TextPrimary
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = TextSize.normal,
            color = TextSecondary,
            fontWeight = FontWeight.Normal
        )
        Text(
            text = value,
            fontSize = TextSize.normal,
            fontWeight = FontWeight.SemiBold,
            color = valueColor
        )
    }
}

@Composable
fun RepaymentTimelineItem(
    date: String,
    amount: Double,
    termNumber: Int,
    isLast: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = if (isLast) Spacing.extraSmall else Spacing.large),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Date (left aligned)
        Text(
            text = date,
            fontSize = TextSize.small,
            color = TextLight,
            modifier = Modifier.weight(1f)
        )

        // Dot indicator
        Box(
            modifier = Modifier
                .size(IconSize.small)
                .clip(CircleShape)
                .background(DividerLight)
        )

        Spacer(modifier = Modifier.width(Spacing.medium))

        // Amount (center)
        Text(
            text = FormatUtils.formatCurrency(amount),
            fontSize = TextSize.medium,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary,
            modifier = Modifier.weight(1f)
        )

        // Term number (right aligned)
        Text(
            text = String.format(
                StringResources.FORMAT_TERM_NUMBER,
                termNumber,
                FormatUtils.getOrdinalSuffix(termNumber)
            ),
            fontSize = TextSize.small,
            color = TextLight,
            textAlign = androidx.compose.ui.text.style.TextAlign.End,
            modifier = Modifier.weight(1f)
        )
    }
}
