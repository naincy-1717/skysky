# SkySky ☀️🌧️❄️

**SkySky** is a modern Android Weather Application built with **Kotlin** and **Jetpack Compose**. It provides real-time weather conditions, search auto-completion for cities worldwide, and a 5-day weather forecast using the OpenWeatherMap API.

---

## 🌟 Features

- 🔍 **City Search & Auto-complete**: Search for any city worldwide with instant auto-suggestions as you type.
- 🌡️ **Real-Time Weather Details**: View current temperature (°C), weather description, dynamic weather icons, humidity percentage, and wind speed.
- 📅 **5-Day Weather Forecast**: Multi-day forecast breakdown with daily temperature estimates and weather icons.
- 🎨 **Adaptive Light & Dark Themes**: Interactive Canvas background animation featuring starry night effects and decorative clouds tailored for dark and light mode preferences.
- 🚀 **Modern MVVM Architecture**: Reactive UI driven by `ViewModel` and `StateFlow`.

---

## 🛠️ Tech Stack & Architecture

- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3)
- **Networking:** [Retrofit 2](https://square.github.io/retrofit/) & [Gson Converter](https://github.com/google/gson)
- **Image Loading:** [Coil](https://coil-kt.github.io/coil/compose/)
- **API Provider:** [OpenWeatherMap API](https://openweathermap.org/api)
- **Architecture:** Model-View-ViewModel (MVVM) + Kotlin Coroutines & `StateFlow`

---

## 📱 Screenshots & UI Highlights

- **Dynamic Backgrounds**: Custom Canvas grid with animated twinkling stars and decorative cloud layers.
- **Search Popup**: Interactive `AlertDialog` with direct search and auto-complete dropdown list.

---

## 🚀 Getting Started

### Prerequisites

1. **Android Studio**: Android Studio Ladybug (or newer recommended).
2. **JDK**: Java 11 or higher.
3. **OpenWeatherMap API Key**: Free API Key from [OpenWeatherMap](https://home.openweathermap.org/users/sign_up).

### Installation & Setup

1. **Clone the Repository**
   ```bash
   git clone https://github.com/naincy-1717/skysky.git
   cd skysky
   ```

2. **Open in Android Studio**
   Open the cloned project folder in Android Studio and wait for Gradle sync to complete.

3. **API Key Setup** (Optional update)
   The project connects to OpenWeatherMap API via `WeatherViewModel.kt`.

4. **Build & Run**
   Connect your physical Android device or start an Android Virtual Device (AVD) and click **Run (Shift + F10)**.

---

## 📁 Project Structure

```
skysky/
├── app/
│   └── src/
│       └── main/
│           └── java/com/example/skysky/
│               ├── MainActivity.kt        # Main Composable UI (WeatherScreen)
│               ├── WeatherViewModel.kt    # State management & coroutines
│               ├── RetrofitClient.kt      # Retrofit singleton instance
│               ├── weatherAPI.kt          # Retrofit endpoints (weather, search, forecast)
│               └── Weathermodel.kt        # Data transfer objects (DTOs)
```

---

## 📝 License

This project is open source and available under the [MIT License](LICENSE).
