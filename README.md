# Payment Page - Android Application

A modern Android application for phone purchase with flexible payment plans, built with Jetpack Compose and following MVVM Clean Architecture principles.

## 📱 Features

### Screen 1: Phone Selection
- Browse available phone models with prices
- Modern card-based UI design
- Visual selection indicators
- Real-time price display in Bangladeshi Taka (TK)

### Screen 2: Payment Plan Configuration
- Select down payment percentage (15%, 20%, 30%, or 50%)
- Choose payment term (4, 6, or 9 months)
- Real-time calculation of monthly payments
- Interactive payment summary with interest calculation

### Screen 3: Payment Confirmation
- Complete payment details overview
- Detailed repayment schedule with due dates
- Timeline-style repayment plan visualization
- Confirmation interface

## 🏗️ Architecture

This project follows **MVVM Clean Architecture** with clear separation of concerns:

```
app/
├── data/
│   └── repository/
│       └── PhoneRepositoryImpl.kt
├── domain/
│   ├── model/
│   │   ├── Phone.kt
│   │   └── PaymentDetails.kt
│   ├── repository/
│   │   └── PhoneRepository.kt
│   └── use_case/
│       ├── CalculatePaymentUseCase.kt
│       └── GetPhonesUseCase.kt
├── presentation/
│   ├── phoneselection/
│   │   ├── PhoneSelectionScreen.kt
│   │   └── PhoneSelectionViewModel.kt
│   ├── paymentplan/
│   │   ├── PaymentDetailsScreen.kt
│   │   └── PaymentDetailsViewModel.kt
│   └── summary/
│       ├── PaymentSummaryScreen.kt
│       └── PaymentSummaryViewModel.kt
├── ui/theme/
│   ├── Color.kt
│   ├── Dimensions.kt
│   └── Theme.kt
├── utils/
│   ├── FormatUtils.kt
│   └── StringResources.kt
├── di/
│   └── AppModule.kt
└── navigation/
    ├── Navigation.kt
    └── Screen.kt
```

### Layers:

#### 📊 Data Layer
- **Repository Implementation**: Provides phone data
- Single source of truth for data operations

#### 🎯 Domain Layer
- **Models**: `Phone`, `PaymentDetails`
- **Repository Interface**: Defines data contracts
- **Use Cases**: Business logic for phone retrieval and payment calculations
  - `GetPhonesUseCase`: Retrieves available phones
  - `CalculatePaymentUseCase`: Calculates payment details with 15% annual interest rate

#### 🎨 Presentation Layer
- **ViewModels**: Manages UI state and business logic
- **Screens**: Jetpack Compose UI components
- **State Management**: Reactive UI updates with Compose State

## 🛠️ Tech Stack

### Core Technologies
- **Kotlin** - Primary programming language
- **Jetpack Compose** - Modern declarative UI toolkit
- **Material Design 3** - UI components and theming

### Architecture Components
- **ViewModel** - UI state management
- **Navigation Component** - Screen navigation
- **Hilt** - Dependency injection
- **KSP** - Kotlin Symbol Processing for annotation processing

### Build Tools
- **Gradle Kotlin DSL** - Build configuration
- **Android Gradle Plugin 8.7.3**
- **Kotlin 2.0.21**

## 📦 Dependencies

```kotlin
// Core Android
implementation("androidx.core:core-ktx:1.15.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.7")
implementation("androidx.activity:activity-compose:1.9.3")

// Jetpack Compose
implementation(platform("androidx.compose:compose-bom:2024.11.00"))
implementation("androidx.compose.ui:ui")
implementation("androidx.compose.ui:ui-graphics")
implementation("androidx.compose.ui:ui-tooling-preview")
implementation("androidx.compose.material3:material3")

// Navigation
implementation("androidx.navigation:navigation-compose:2.8.4")

// Dependency Injection
implementation("com.google.dagger:hilt-android:2.52")
ksp("com.google.dagger:hilt-android-compiler:2.52")
implementation("androidx.hilt:hilt-navigation-compose:1.2.0")
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17 or later
- Android SDK 34
- Minimum SDK 24 (Android 7.0)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Paymentspage
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the project directory

3. **Sync Gradle**
   - Android Studio will automatically sync Gradle
   - Wait for dependencies to download

4. **Run the app**
   - Connect an Android device or start an emulator
   - Click "Run" (▶️) or press `Shift + F10`

### Build from Command Line

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Run linter
./gradlew lint
```

## 📱 Available Phones

The app includes the following phone models:

| Phone Model | RAM + Storage | Price (TK) |
|------------|---------------|------------|
| Infinix Smart 9 | 3+64 GB | 9,999 |
| Infinix Smart 9 HD | 4+64 GB | 10,299 |
| Infinix Smart 9 | 4+128 GB | 11,999 |
| Infinix Smart 8 | 4+64 GB | 10,499 |
| Infinix Hot 30i | 4+64 GB | 10,499 |

## 💰 Payment Calculation

The app uses the following formula for monthly payment calculation:

```
Monthly Payment = P × (r(1+r)^n) / ((1+r)^n - 1)

Where:
- P = Loan Amount (Price - Down Payment)
- r = Monthly Interest Rate (15% annual / 12 months = 0.0125)
- n = Number of months
```

### Down Payment Options
- 15% of phone price
- 20% of phone price
- 30% of phone price
- 50% of phone price

### Payment Terms
- 4 months
- 6 months
- 9 months

## 🎨 Design System

### Colors
- **Primary Blue**: `#3D4C96` - Main brand color
- **Primary Blue Light**: `#5B67CA` - Accent color
- **Background Light**: `#F5F5F5` - Page background
- **Background White**: `#FFFFFF` - Card background
- **Text Primary**: `#1A1A1A` - Main text
- **Text Secondary**: `#757575` - Secondary text

### Typography
- **Titles**: 18-20sp, SemiBold/Bold
- **Body**: 14-16sp, Normal/Medium
- **Labels**: 13-15sp, Normal

### Spacing
- Extra Small: 4dp
- Small: 8dp
- Medium: 12dp
- Large: 16dp
- Extra Large: 24dp

## 🔧 Code Quality Features

### ✅ Implemented Best Practices

1. **Centralized Theme System**
   - All colors in `Color.kt`
   - All dimensions in `Dimensions.kt`
   - Consistent design across screens

2. **Utility Classes**
   - `FormatUtils`: Currency and date formatting
   - `StringResources`: Centralized string constants

3. **Input Validation**
   - Use cases validate all inputs
   - Clear error messages
   - Fail-fast approach

4. **Documentation**
   - KDoc comments on all public APIs
   - Clear parameter descriptions
   - Usage examples

5. **Clean Architecture**
   - Clear separation of concerns
   - Testable components
   - Dependency inversion

## 🧪 Testing

### Unit Tests (Recommended)
```kotlin
// Example test for CalculatePaymentUseCase
@Test
fun `calculate payment with valid inputs returns correct details`() {
    val useCase = CalculatePaymentUseCase()
    val result = useCase(10000.0, 20, 6)
    
    assertEquals(2000.0, result.downPaymentAmount, 0.01)
    assertTrue(result.monthlyPayment > 0)
}
```

### UI Tests (Recommended)
```kotlin
// Example UI test for PhoneSelectionScreen
@Test
fun `selecting a phone enables continue button`() {
    composeTestRule.onNodeWithText("Infinix Smart 9").performClick()
    composeTestRule.onNodeWithText("Continue").assertIsEnabled()
}
```

## 📝 Future Enhancements

### Recommended Improvements

1. **Internationalization**
   - Move strings to `strings.xml`
   - Add multiple language support
   - RTL layout support

2. **Persistence**
   - Save user selections with Room Database
   - Implement data caching
   - Offline support

3. **Enhanced Features**
   - User authentication
   - Payment gateway integration
   - Order history
   - Push notifications

4. **Testing**
   - Unit tests for use cases
   - UI tests for screens
   - Integration tests
   - Test coverage reports

5. **Performance**
   - Image optimization
   - Lazy loading
   - Memory profiling
   - Performance monitoring

## 📄 License

This project is created for educational purposes.

## 👥 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📞 Support

For questions or issues, please open an issue on the GitHub repository.

---

**Built with ❤️ using Jetpack Compose and Clean Architecture**

