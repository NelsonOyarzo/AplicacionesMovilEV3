📘 TCG Tracker – Gestión de Cartas TCG (Android App)

TCG Tracker es una aplicación Android desarrollada en Kotlin utilizando Jetpack Compose, Room Database, Retrofit y arquitectura MVVM, que permite a los usuarios gestionar y consultar cartas de juegos TCG (Trading Card Games), incluyendo la obtención de cartas reales desde la API de Pokémon TCG.

La aplicación funciona tanto con almacenamiento local como con datos obtenidos desde una API externa, ofreciendo una experiencia moderna, fluida y escalable.

🚀 Características principales
🟦 Gestión Local (CRUD)

Crear nuevas cartas TCG

Editar cartas existentes

Eliminar registros

Listar todas las cartas almacenadas
✔ Guardado persistente con Room Database

🟧 Consumo de API Pokémon TCG

Obtención de cartas reales desde Internet
✔ Implementado con Retrofit + Coroutines

🟩 Interfaz moderna con Jetpack Compose

Diseño declarativo

Navegación fluida con Navigation Compose

Pantallas limpias, modulares y extensibles

🟨 Arquitectura MVVM

ViewModels con StateFlow

Repository como fuente única de datos

Separación completa entre UI, lógica y datos

📂 Estructura del Proyecto
/data
   /local
      - CardEntity.kt
      - CardDao.kt
      - AppDatabase.kt
   /remote
      - ApiService.kt
      - RetrofitClient.kt
      - ApiModels.kt
/repository
   - CardRepository.kt
/ui
   /screens
      - CardListScreen.kt
      - AddCardScreen.kt
      - EditCardScreen.kt
   /viewmodel
      - CardListViewModel.kt
      - CardViewModel.kt
/navigation
   - AppNavigation.kt

🔧 Tecnologías utilizadas
Categoría	Tecnologías
Lenguaje	Kotlin
UI	Jetpack Compose, Material 3
Arquitectura	MVVM, StateFlow
Persistencia	Room Database
Networking	Retrofit, Gson
Navegación	Navigation Compose
Otros	Coroutines, ViewModel
🖼 Pantallas principales

CardListScreen: Lista todas las cartas del usuario o de la API.

AddCardScreen: Formulario para crear una carta.

EditCardScreen: Formulario para editar una carta existente.

CardLogScreen (opcional): Registro completo de cartas.

🏛 Arquitectura (MVVM + Repository)
UI (Compose)

↓

ViewModel (StateFlow)

↓

Repository (Room + Retrofit)

↓

Data Sources

Local: Room

Remoto: Pokémon TCG API

Esto asegura:

Código escalable

Fácil testeo

Separación clara por responsabilidades
