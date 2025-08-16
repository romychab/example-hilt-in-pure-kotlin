# Experiment: How to use Hilt in pure Kotlin modules?

## The Problem

Consider a typical Android project following clean architecture principles with 
multiple modules:

```
📁 HiltApp/
├── 📁 app/ (Android application module)
├── 📁 presentation/ (Android library module)
├── 📁 data/ (Android library module)
└── 📁 domain/ (Pure Kotlin module)
```

In this demo project, the domain module contains:
- **Entities**: `Item` data class representing business objects
- **Repository interfaces**: `ItemsRepository` defining data access contracts
- **Use cases**: `GetItemsUseCase` interface and `GetItemsUseCaseImpl` implementation

The domain module follows clean architecture principles by being completely 
independent of Android frameworks. It's a pure Kotlin module:

```
// Domain module structure
├── entities/
│   └── Item.kt
├── repositories/
│   └── ItemsRepository.kt
├── GetItemsUseCase.kt
└── GetItemsUseCaseImpl.kt
```

The problem arises when we want to configure dependency injection for our use cases. 
Since the domain module is pure Kotlin, we can't use Hilt's Android-specific
annotations and modules directly.

## An Experimental Solution

The solution lies in using `hilt-core` dependency instead of `hilt-android` in pure 
Kotlin modules. The `hilt-core` artifact actually provides the essential Hilt annotations 
without Android-specific dependencies.

- Add an additional dependency: `hilt-core`:

  ```toml
  [libraries]
  hilt-core = { group = "com.google.dagger", name = "hilt-core", version.ref = "hilt" }
  ```

- Update your domain module to use Hilt:

   ```kotlin
   // domain/build.gradle.kts:
   plugins {
       alias(libs.plugins.jetbrains.kotlin.jvm)
       alias(libs.plugins.ksp)  // Add KSP for annotation processing
   }
    
   dependencies {
       implementation(libs.hilt.core)     // Add hilt-core
       ksp(libs.hilt.compiler)            // Add compiler for code generation
   }
   ```

- Create Hilt module directly in Domain:

  ```kotlin
  @Module
  @InstallIn(SingletonComponent::class)
  interface DomainModule {
      @Binds
      fun bindGetItemsUseCase(
          getItemsUseCaseImpl: GetItemsUseCaseImpl
      ): GetItemsUseCase
  }
  ```

Now, your use case implementation can be internal:

```kotlin
internal class GetItemsUseCaseImpl @Inject constructor(
    private val itemsRepository: ItemsRepository
) : GetItemsUseCase {
    override suspend fun invoke(): List<Item> {
        return itemsRepository.getItems()
    }
}
```

As a result, when you build the final Android Application, Hilt/Dagger generates a unified dependency graph that 
includes bindings from all modules, regardless of whether they're Android libraries 
or pure Kotlin modules.
