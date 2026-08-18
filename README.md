# 💪 Strong-Diet

> **Monitoramento de dieta e treino integrados em um único app mobile.**
> Backend BFF (Spring Boot 4 / Java 21) + Frontend Android nativo (Kotlin / Jetpack Compose / Material 3).

---

## 📐 Arquitetura

```
┌─────────────────────────────────────────────────────────────────┐
│                        MOBILE APP                               │
│              Kotlin · Jetpack Compose · Material 3              │
│                                                                 │
│  ┌──────────┐  ┌──────────────┐  ┌───────────────────────────┐ │
│  │  UI Layer │  │  Domain Layer │  │      Data Layer           │ │
│  │ Screens   │  │ Models       │  │ Repository Impl           │ │
│  │ ViewModels│  │ Repo Interface│  │ Retrofit → BFF API       │ │
│  └──────────┘  └──────────────┘  └───────────────────────────┘ │
└────────────────────────────┬────────────────────────────────────┘
                             │ HTTPS (JSON)
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                      BACKEND BFF API                            │
│            Spring Boot 4.1.0 · Java 21 · Virtual Threads        │
│                                                                 │
│  ┌────────────┐  ┌────────────┐  ┌──────────────────────────┐  │
│  │ Controllers │  │  Services  │  │    Integration Layer     │  │
│  │ REST API    │  │ Biz Logic  │  │ OpenFoodFacts Client     │  │
│  └────────────┘  └────────────┘  └──────────────────────────┘  │
│                         │                                       │
│                         ▼                                       │
│              ┌────────────────────┐                              │
│              │  Cloud Firestore   │                              │
│              │  (Firebase Admin)  │                              │
│              └────────────────────┘                              │
└─────────────────────────────────────────────────────────────────┘
```

---

## 📂 Estrutura do Monorepo

```
Strong-Diet/
├── .gitignore
├── README.md
├── backend-api/                          # Spring Boot BFF
│   ├── pom.xml
│   ├── mvnw / mvnw.cmd
│   └── src/main/
│       ├── java/com/strongdiet/backend/
│       │   ├── config/                   # Firebase, CORS, WebClient
│       │   ├── controller/               # DietController, WorkoutController
│       │   ├── dto/                      # Java 21 Records (Request/Response)
│       │   ├── model/                    # Modelos de domínio
│       │   ├── service/                  # Regras de negócio + Firestore
│       │   └── integration/              # Clientes HTTP externos
│       └── resources/
│           └── application.properties
└── mobile-app/                           # Android Nativo
    ├── build.gradle.kts
    ├── settings.gradle.kts
    └── app/src/main/
        ├── AndroidManifest.xml
        └── java/com/strongdiet/android/
            ├── data/
            │   ├── remote/               # Retrofit + DTOs de rede
            │   └── repository/           # Implementações de Repository
            ├── domain/
            │   ├── model/                # Modelos de UI
            │   └── repository/           # Interfaces de Repository
            ├── ui/
            │   ├── theme/                # Color, Theme (DataStore), Type
            │   ├── components/           # MacroCard, Shimmer, ErrorBanner
            │   ├── diet/                 # DietViewModel, DietScreen
            │   └── workout/              # WorkoutViewModel, WorkoutScreen
            └── util/                     # UiState sealed class
```

---

## 🛠️ Setup do Ambiente

### Pré-requisitos

| Ferramenta | Versão | Nota |
|---|---|---|
| **JDK** | 21 LTS | OpenJDK, Oracle, ou Azul Zulu |
| **Android Studio** | Ladybug+ (2024.x) | Inclui SDK, Gradle, Kotlin |
| **Android SDK** | API 35 | Via SDK Manager |

### 1. Clonar o repositório

```bash
git clone https://github.com/cauagreccodev/Strong-Diet.git
cd Strong-Diet
```

### 2. Configurar Firebase (Backend)

1. Acesse [Firebase Console](https://console.firebase.google.com/)
2. Crie um projeto ou use um existente
3. Vá em **Project Settings → Service Accounts → Generate new private key**
4. Salve o arquivo como `ServiceAccountKey.json` em `backend-api/src/main/resources/`

> ⚠️ **NUNCA commite este arquivo.** Ele já está no `.gitignore`.

### 3. Iniciar o Backend

```bash
cd backend-api
./mvnw spring-boot:run
```

O servidor estará disponível em `http://localhost:8080`.

### 4. Build do Android

1. Abra a pasta `mobile-app/` no Android Studio
2. Aguarde o sync do Gradle
3. Run no emulador ou dispositivo físico

---

## 🔗 Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| `POST` | `/api/v1/diet/{userId}/barcode/{barcode}?date=YYYY-MM-DD` | Scan de código de barras → Open Food Facts → Firestore |
| `POST` | `/api/v1/diet/{userId}/manual` | Registro manual de alimento |
| `GET` | `/api/v1/diet/{userId}/day/{date}` | Refeições e macros do dia |
| `POST` | `/api/v1/workouts/{userId}` | Gravar sessão de treino |
| `GET` | `/api/v1/workouts/{userId}/history` | Histórico de treinos |

---

## 🎨 Design System

- **Tema padrão**: Dark — Roxo Elétrico (`#BB86FC`) sobre fundo escuro (`#120E16`)
- **Tema claro**: Roxo Vibrante (`#7B2CBF`) sobre branco lavanda (`#F8F7FC`)
- **Persistência**: Jetpack DataStore Preferences (salvo em disco)
- **Componentes**: Material 3, Cards 16.dp, Shimmer loading, Bottom Navigation (3 abas)

---

## 🌿 Git Flow

| Branch | Propósito |
|---|---|
| `main` | Código de produção estável |
| `develop` | Branch principal de integração |
| `feature/<nome>` | Desenvolvimento de funcionalidades |
| `bugfix/<nome>` | Correção de bugs |
| `hotfix/<nome>` | Correção crítica em produção |

### Conventional Commits

```
feat: adiciona endpoint de barcode scanner
fix: corrige cálculo de macros no DietService
refactor: extrai lógica de normalização para utils
docs: atualiza README com instruções de setup
```

---

## 📄 Licença

Este projeto é privado e de uso exclusivo dos desenvolvedores listados.
