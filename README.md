# Star Wars App

A modern Android application that provides comprehensive information about the Star Wars universe, utilizing the [SWAPI](https://swapi.dev/) (Star Wars API). This project demonstrates the implementation of Clean Architecture, MVVM, and the latest Android Jetpack libraries.

<img width="360" height="780" alt="image" src="https://github.com/user-attachments/assets/7f3b700e-e12e-4323-809f-2ce73efe195b"/>
<img width="360" height="780" alt="image" src="https://github.com/user-attachments/assets/1e5be2c7-ea12-4a46-be54-7b021638ffcd" />
<img width="360" height="780" alt="image" src="https://github.com/user-attachments/assets/37eebe2f-469f-4349-b0ab-6a0753c27f9b" />




## 🚀 Features

- **Character Explorer**: Browse a list of Star Wars characters with efficient pagination powered by Paging 3.
- **Search & Filter**: Filter characters based on various criteria using the `CharacterFilterBottomSheet`.
- **Detailed Insights**: View details for specific characters and the movies (`MovieFragment`) they appear in.
- **Offline Support**: Local caching of data using Room to ensure the app works even without an active internet connection.
- **Responsive UI**: A clean, modern interface built with `ConstraintLayout`, `RecyclerView` (with `GridLayoutManager`), and Material Design components.

## 🏗 Architecture

The project follows **Clean Architecture** principles and the **MVVM (Model-View-ViewModel)** design pattern to ensure a scalable, testable, and maintainable codebase.

- **Presentation Layer (`ui`)**: 
    - Organized by feature (e.g., `ui.home`, `ui.movie`).
    - Uses **Fragments** for UI components.
    - **ViewBinding** (`FragmentHomeBinding`) for type-safe interaction with layouts.
    - **ViewModel** (`HomeViewModel`) to manage UI-related data and handle configuration changes.
    - **StateFlow** and `flowWithLifecycle` to emit and collect UI states safely.
- **Domain Layer (`domain`)**: 
    - Contains **Entities** (e.g., `StarWarCharacter`) and **Repository Interfaces**.
    - Pure Kotlin layer with no Android dependencies.
- **Data Layer (`data`)**: 
    - **Repository Implementation** (`StarWarsRepositoryImpl`): Coordinates between data sources.
    - **Remote Data Source** (`StarWarsDataSource`): Retrofit for API calls.
    - **Local Data Source** (`StarWarsDataStore`, `CharacterDao`, `FilmDao`): Room database for persistent storage.
    - **Paging 3 & RemoteMediator**: `CharacterRemoteMediator` and `FilmRemoteMediator` manage seamless data loading from the network into the local database.

## 🛠 Tech Stack

- **Kotlin**: Primary language with Coroutines and Flow for reactive programming.
- **Hilt**: Dependency injection for Android (`@HiltAndroidApp`, `@AndroidEntryPoint`).
- **Retrofit & GSON**: For network requests and JSON parsing.
- **Room**: For local database management with Paging support.
- **Paging 3**: For efficient data loading and pagination.
- **Navigation Component**: For managing app navigation and passing data via Safe Args (`HomeFragmentDirections`).
- **Jetpack Lifecycle**: Lifecycle-aware data observation.
- **ViewBinding**: For type-safe view access.

## 🔄 App Flow

1. **Launch**: The app starts at `MainActivity`, which hosts the `NavHostFragment`.
2. **Navigation**: `nav_graph.xml` defines the flow, starting at `HomeFragment`.
3. **Data Fetching**: 
    - `HomeViewModel` exposes a state containing a `PagingData` flow.
    - `CharacterRemoteMediator` manages the "Single Source of Truth" by fetching data from the API and caching it in `Room`.
4. **UI Update**: `HomeFragment` collects the paging data and submits it to `CharactersAdapter`.
5. **Interaction**: 
    - Tapping a character navigates to `MovieFragment` using Safe Args (`it.id`, `it.name`).
    - The filter icon opens `CharacterFilterBottomSheet` to refine the character list.

## 🛠 Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/StarWarsApp.git
   ```
2. Open the project in Android Studio.
3. Build the project and run it on an emulator or physical device.

---
