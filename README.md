# SSOT Products

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white)
![Hilt](https://img.shields.io/badge/Hilt-DI-34A853?style=flat-square&logo=google&logoColor=white)
![Coroutines](https://img.shields.io/badge/Coroutines-async%2Fawait-7F52FF?style=flat-square&logo=kotlin&logoColor=white)

Network and local cache combined with the **Single Source of Truth** pattern: the UI observes only the Room database, while a refresh loads products and categories **in parallel** and writes the merged result into Room.

> Lab #8 · Mobile Application Development course. Ukrainian version: [README.uk.md](README.uk.md)

## How it works

```mermaid
sequenceDiagram
  participant UI as Compose UI
  participant VM as ProductViewModel
  participant R as ProductRepository
  participant API as ApiService
  participant DB as Room
  UI->>VM: observe products
  VM->>DB: Flow<List<ProductEntity>>
  UI->>VM: refresh
  VM->>R: refreshProducts()
  par in parallel
    R->>API: getProducts()
  and
    R->>API: getCategories()
  end
  R->>DB: insertAll(products with category names)
  DB-->>UI: new list via Flow
```

- `coroutineScope { async {} }` runs both requests at the same time and waits for both
- Products are joined with category names before saving, so the UI never calls the network directly

## Tech stack

Kotlin · Coroutines & Flow · Jetpack Compose · Hilt · Retrofit · Room

## Run locally

Open in Android Studio (Iguana or newer), let Gradle sync, run on API 26+. Set the API base URL in `di/AppModule.kt`.
