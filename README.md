# MovieLibrary

Proyecto Android Studio (Kotlin) — Taller 4. MVVM + Room + Navigation + Safe Args + LiveData.

## Cómo abrirlo
1. Abre Android Studio (Hedgehog o superior).
2. File → Open → selecciona la carpeta `MovieLibrary`.
3. Espera a que Gradle sincronice (descargará Gradle 8.4 y dependencias).
4. Ejecuta en un emulador o dispositivo (minSdk 24).

## Estructura
```
app/src/main/java/com/example/movielibrary/
 ├── model/        → Movie (dominio)
 ├── db/           → MovieEntity, MovieDao, AppDatabase (Room)
 ├── data/         → MovieRepository
 ├── viewmodel/    → MovieViewModel (LiveData + viewModelScope)
 └── ui/           → MovieListFragment, MovieDetailFragment, MovieEditFragment, MovieAdapter
res/navigation/nav_graph.xml → Navigation Graph + Safe Args
```

## Casos de uso cubiertos
- Lista de películas con mensaje de vacío.
- Agregar película (FAB → MovieEditFragment).
- Ver detalle (Safe Args: movieId).
- Marcar/desmarcar vista.
- Editar película.
- Eliminar película.

## Bundle vs Safe Args
En `MovieListFragment` se deja comentado el bloque con `Bundle` manual, justo encima del uso de Safe Args, para que muestres ambos enfoques en el video.
