# Shubhr Modh — Android & Kotlin Multiplatform Portfolio

A modern portfolio application built with **Kotlin Multiplatform** and **Compose Multiplatform**. It
features a dual-experience interface: an **Editorial Web Portfolio** for desktop and mobile web
visitors, and an interactive **Android OS Simulator Launcher** showcasing native Android engineering
concepts, Navigation 3 architecture, and media engines.

**Canonical Live Web
Portfolio:** [https://portfolio-mshubhr.vercel.app/](https://portfolio-mshubhr.vercel.app/)

---

## 🛠 Tech Stack & Architecture

- **Language:** Kotlin 2.x
- **UI Framework:** Compose Multiplatform (WASM, JS & Android)
- **Design System:** Material 3 with custom dark color tokens
- **Navigation:** Custom Navigation 3-inspired back-stack implementation (`NavDisplay` &
  `rememberNav3BackStack` with `rememberSaveable` state preservation)
- **Data & State Management:** Reactive portfolio repository (`PortfolioRepository` & Kotlin
  Coroutines/Flow)
- **Backend Service:** Production-grade Ktor REST API server module (`server/`)
- **Build System:** Gradle Kotlin DSL with Version Catalogs (`libs.versions.toml`)

### Module Structure

```
├── app/
│   ├── androidApp/   # Native Android Application target
│   ├── shared/       # Shared Compose Multiplatform UI & portfolio domain models
│   └── webApp/       # Web entry point (Kotlin/Wasm & Kotlin/JS)
├── core/             # Shared foundational models, domain interfaces & repository
└── server/           # Ktor REST API backend server
```

---

## 🚀 Building & Testing

### Web Application (Kotlin/Wasm & Kotlin/JS)

Run the WebAssembly target (recommended for modern browsers):

```bash
./gradlew :app:webApp:wasmJsBrowserDevelopmentRun
```

Run the JavaScript target:

```bash
./gradlew :app:webApp:jsBrowserDevelopmentRun
```

### Android Application

Build and assemble the debug APK:

```bash
./gradlew :app:androidApp:assembleDebug
```

### Ktor REST API Server

Run the local Ktor backend server:

```bash
./gradlew :server:run
```

### Automated Testing

Run unit and multiplatform shared tests:

```bash
./gradlew :app:shared:check
```

Run Ktor server API integration tests:

```bash
./gradlew :server:test
```

---

## 📦 CI / CD Pipeline

Continuous integration and deployment is managed via GitHub Actions
([.github/workflows/deploy.yml](.github/workflows/deploy.yml)):

1. **Validation & Testing Job**:
    - Shared multiplatform unit tests (`:app:shared:check`)
    - Server REST API tests (`:server:test`)
    - Android static analysis and lint checks (`lintDebug`)
    - Android application build (`:app:androidApp:assembleDebug`)
2. **Deployment Job**:
    - Builds production WebAssembly bundle (`:app:webApp:wasmJsBrowserDistribution`)
    - Deploys to GitHub Pages & Vercel (`https://portfolio-mshubhr.vercel.app/`)

---

## 👤 Contact & Canonical Links

- **Name:** Shubhr Modh
- **Title:** Android Developer & KMP Specialist
- **Location:** Surat, Gujarat, India
- **Canonical Live
  Portfolio:** [https://portfolio-mshubhr.vercel.app/](https://portfolio-mshubhr.vercel.app/)
- **GitHub:** [https://github.com/mshubhr](https://github.com/mshubhr)
-

**LinkedIn:** [https://www.linkedin.com/in/shubhr-modh-05b232222](https://www.linkedin.com/in/shubhr-modh-05b232222)

- **Email:** [modhshubhr53@gmail.com](mailto:modhshubhr53@gmail.com)
