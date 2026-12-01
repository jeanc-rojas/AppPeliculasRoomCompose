# App "Mis Películas"

Aplicación Android para registrar y administrar películas, desarrollada como Práctica Calificada. Implementa un CRUD completo con **Room**, arquitectura **MVVM** e interfaz con **Jetpack Compose**.

## Funcionalidades

- Registrar películas (título, género y año) con validación de campos.
- Listar las películas, de la más reciente a la más antigua.
- Editar y eliminar películas, con confirmación mediante `AlertDialog`.
- Buscar películas por año, ordenadas por título.
- Navegación con menú lateral (Drawer).

## Tecnologías

- Kotlin y Jetpack Compose (Material 3)
- Room 2.8.5 con KSP 2.3.12
- Lifecycle y ViewModel 2.11.0
- Navigation Compose 2.10.1
- Android Gradle Plugin 9.5.3 y Kotlin 2.2.10

## Estructura del proyecto

Paquete base: `com.example.apppeliculasroomcompose`

```
├── MainActivity.kt
├── data/
│   ├── Pelicula.kt
│   ├── PeliculaDao.kt
│   └── PeliculaDatabase.kt
├── viewmodel/
│   ├── PeliculaViewModel.kt
│   └── PeliculaViewModelFactory.kt
└── presentacion/
    ├── AppNavigation.kt
    ├── MenuPrincipal.kt
    ├── PantallaPeliculas.kt
    ├── PantallaEditarPelicula.kt
    └── PantallaBuscarPorAnio.kt
```

## Cómo ejecutarlo

1. Clona el repositorio y ábrelo en Android Studio.
2. Espera a que Gradle sincronice las dependencias.
3. Conecta un celular con la depuración por USB activada, o usa un emulador.
4. Pulsa **Run**.

