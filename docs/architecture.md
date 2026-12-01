# Architecture & Engineering Design — ShubhrModh Portfolio

## 1. Overview
The `ShubhrModh` repository is engineered as a showcase of modern, production-grade Android and Kotlin Multiplatform (KMP) development. It achieves cross-platform code reuse across Android, WebAssembly, JavaScript, and desktop targets while adhering to clean architecture and reactive UI paradigms.

---

## 2. Architectural Layers

```
┌────────────────────────────────────────────────────────┐
│                   Presentation Layer                   │
│      (Compose Multiplatform UI & Navigation 3)         │
├────────────────────────────────────────────────────────┤
│                     Domain Layer                       │
│           (Portfolio Repository & Models)              │
├────────────────────────────────────────────────────────┤
│                 Data / Network Layer                   │
│          (Ktor Backend REST API & Local State)         │
└────────────────────────────────────────────────────────┘
```

### A. Presentation Layer (Compose Multiplatform)
- **Declarative UI**: Built entirely with Jetpack Compose / Compose Multiplatform (`androidx.compose`).
- **Motion & Custom Layouts**: Employs custom collapsing headers (`MotionCollapsingHeader`), custom drawing scopes, and smooth gesture animations (`hoverScale`, `pressScale`).
- **Navigation 3 Engine**: Custom navigation back-stack state persistence (`rememberNav3BackStack`, `NavDisplay`) supporting deep links and state preservation across configuration changes.

### B. Domain & Repository Layer (`core/` & `app/shared/`)
- Single source of truth via `PortfolioRepository`, structuring projects, work experiences, skills, education, and achievements into immutable data models.
- Reactive state management using Kotlin Coroutines and `StateFlow`.

### C. Backend API Service (`server/`)
- Powered by **Ktor** Netty engine.
- Exposes REST endpoints (`/api/portfolio`, `/api/contact`) with structured JSON serialization (`kotlinx.serialization`).
- Backed by integration tests (`ServerApiTest`) ensuring high availability and contract reliability.

---

## 3. Testing & Quality Assurance
- **Shared Unit Tests**: Verified across JVM host test runners, Kotlin/JS, and Wasm targets (`PortfolioUnitTest`).
- **Server API Tests**: End-to-end routing and response verification (`ServerApiTest`).
- **CI/CD**: Automated builds and test validation on GitHub Actions.
