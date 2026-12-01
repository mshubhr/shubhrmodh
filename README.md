# Shubhr Modh — Android & Kotlin Multiplatform (KMP) Engineer

[![CI Pipeline](https://github.com/mshubhr/shubhrmodh/actions/workflows/ci.yml/badge.svg)](https://github.com/mshubhr/shubhrmodh/actions/workflows/ci.yml)
[![Live Demo](https://img.shields.io/badge/Live-Portfolio%20(Vercel)-00E676?style=flat-square&logo=vercel)](https://portfolio-mshubhr.vercel.app/)
[![Kotlin Multiplatform](https://img.shields.io/badge/Kotlin-Multiplatform-7F52FF?style=flat-square&logo=kotlin)](https://kotlinlang.org/docs/multiplatform.html)
[![Compose Multiplatform](https://img.shields.io/badge/Compose-Multiplatform-4285F4?style=flat-square&logo=jetpackcompose)](https://www.jetbrains.com/lp/compose-multiplatform/)

Production-grade portfolio application engineered with **Kotlin Multiplatform** and **Compose Multiplatform**. It features a dual-experience interface: an **Editorial Web Portfolio** for desktop and mobile web visitors, and an interactive **Android OS Simulator Launcher** showcasing native Android engineering patterns, Navigation 3 architecture, motion-collapsing headers, and interactive assistant engines.

**Canonical Live Web Portfolio:** [https://portfolio-mshubhr.vercel.app/](https://portfolio-mshubhr.vercel.app/)

---

## 🏗 Architecture & Engineering Highlights

- **Kotlin Multiplatform (KMP):** Code sharing across Android (`:app:androidApp`), WebAssembly/JavaScript (`:app:webApp`), and Shared UI/Domain logic (`:app:shared`).
- **Declarative UI:** Compose Multiplatform with custom motion collapsing headers, fluid touch/hover animations, and Material 3 design system tokens.
- **Custom Navigation 3 Engine:** Custom back-stack and `NavDisplay` mechanism with `rememberSaveable` state preservation and deep-link routing.
- **Reactive Architecture:** Unidirectional data flow using Kotlin Coroutines & `StateFlow` coupled with domain repositories.
- **Backend Service:** Production-ready Ktor REST API backend server module (`server/`) with robust input validation and integration test suites.
- **Robust Quality Assurance:** Unit tests across shared common code (`PortfolioUnitTest`), server API tests (`ServerApiTest`), and automated GitHub Actions CI pipelines.

### Module Structure

```
├── app/
│   ├── androidApp/   # Native Android Application target
│   ├── shared/       # Shared Compose Multiplatform UI & portfolio domain models
│   └── webApp/       # Web entry point (Kotlin/Wasm & Kotlin/JS)
├── core/             # Shared foundational models, domain interfaces & repository
└── server/           # Ktor REST API backend server module
```

---

## 🚀 Getting Started & Local Development

### Prerequisites
- JDK 17+
- Android Studio / IntelliJ IDEA
- Gradle (managed via included wrapper)

### Build & Run Web Application (Wasm / JS)
```bash
./gradlew :app:webApp:wasmJsBrowserDevelopmentRun
```

### Build Android Application
```bash
./gradlew :app:androidApp:assembleDebug
```

### Run Ktor REST API Backend Server
```bash
./gradlew :server:run
```

### Run Multiplatform & Server Test Suites
```bash
./gradlew :app:shared:check
./gradlew :server:test
```

---

## 📦 CI / CD & Automation
Automated builds and tests run on every pull request and push to `main` via GitHub Actions ([.github/workflows/ci.yml](.github/workflows/ci.yml)):
1. **Multiplatform Check & Unit Tests** (`:app:shared:check`)
2. **Server API Integration Tests** (`:server:test`)
3. **Android Debug APK Assembly** (`:app:androidApp:assembleDebug`)
4. **Wasm Distribution Build** (`:app:webApp:wasmJsBrowserDistribution`)

---

## 👤 Contact & Professional Links

- **Name:** Shubhr Modh
- **Title:** Android Engineer & Kotlin Multiplatform Specialist
- **Location:** Surat, Gujarat, India
- **Live Portfolio:** [https://portfolio-mshubhr.vercel.app/](https://portfolio-mshubhr.vercel.app/)
- **GitHub:** [https://github.com/mshubhr](https://github.com/mshubhr)
- **LinkedIn:** [https://www.linkedin.com/in/shubhr-modh-05b232222](https://www.linkedin.com/in/shubhr-modh-05b232222)
- **Email:** [modhshubhr53@gmail.com](mailto:modhshubhr53@gmail.com)
