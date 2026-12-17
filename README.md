# PlantaCare 🌱

App Android de **cuidado de plantas** (tabla de la ES3, app N° 11), hecha con Kotlin y Firebase.
Evaluación Sumativa N°3: *App con datos en la nube e IA*. Asignatura Aplicaciones Móviles para IoT (TI3V42).

| Colección | Campos de texto | Campo numérico | Valor inicial | Pregunta a la IA |
|---|---|---|---|---|
| `plantas` | `nombre`, `especie` | `riegos` | Parte en 0 | ¿Cuáles riego hoy? |

## Cómo ejecutar la app

1. Clonar el repositorio y abrirlo en **Android Studio**.
2. Hacer **Sync Project with Gradle Files**.
3. Ejecutar (**Run**) en un emulador con Google Play Services. La app abre en el **Login**.
4. Ingresar con la **cuenta de prueba**. El correo y la clave están en la entrega del AAI, como pide la pauta: *"nunca en el repositorio"*.

No hay que configurar nada más. El archivo `app/google-services.json` ya conecta la app al proyecto de Firebase `plantacare-82cbd`, donde están activos:

- **Authentication**: correo electrónico y contraseña.
- **Cloud Firestore**: creado en **modo de producción**, con las reglas de abajo publicadas.
- **Firebase AI Logic**: API de Gemini Developer, con App Check de AI Logic **sin aplicar**.

La cuenta de prueba tiene **5 plantas** guardadas desde la propia app, no desde la consola.

## Tecnologías

- Kotlin, Views/XML, `RecyclerView`. `minSdk 24`, `targetSdk 34`.
- Firebase BoM **34.12.0**: `firebase-auth`, `firebase-firestore`, `firebase-ai`.
- Modelo de Gemini: `gemini-3.5-flash-lite`, definido en `strings.xml` con `translatable="false"`.

## Estructura de los datos

Cada registro se guarda en la cuenta de quien lo creó:

```
usuarios / {UID} / plantas / {ID automático}
    nombre:  String
    especie: String
    riegos:  Number   (parte en 0)
```

`data class Planta(val id: String, val nombre: String, val especie: String, var riegos: Int)`: el `id` es el ID del documento y lo usan el botón de la fila y Eliminar.

## Reglas de Firestore (publicadas)

```
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    match /usuarios/{uid}/plantas/{plantaId} {
      allow read, write: if request.auth != null && request.auth.uid == uid;
    }
    match /{document=**} {
      allow read, write: if false;
    }
  }
}
```

## Pantallas

| Pantalla | Archivo | Qué hace |
|---|---|---|
| Login | `LoginActivity.kt` | Valida el correo y la clave e ingresa con Firebase Auth. Si ya hay sesión, va directo a la Lista. |
| Registro | `RegistroActivity.kt` | Crea una cuenta nueva con Firebase Auth. |
| Lista | `ListaActivity.kt` | Lee en `onResume` con `get()` y `orderBy("nombre")`. El botón **+1 RIEGO** hace `update("riegos", valor)`. La **X** cierra la sesión. |
| Nueva planta | `AgregarActivity.kt` | Valida cada campo con `.error`, `requestFocus()` y `return`. Guarda con `add()` y `addOnCompleteListener`: Toast y `finish()` solo si Firestore confirma. |
| Detalle | `DetalleActivity.kt` | Recibe el `id` por `putExtra`. **Eliminar** usa `delete()` con `addOnCompleteListener`, muestra un Toast y hace `finish()`. |
| Asistente IA | `IaActivity.kt` | Lee las plantas con `get()` y `addOnCompleteListener`, arma una línea por planta y consulta a Gemini con `generateContent` dentro de `lifecycleScope.launch` y `try / catch`. |

## Asistente IA

- La instrucción está en `strings.xml` (`prompt_instruccion`) con dos huecos: `%1$s` es la consulta y `%2$s` la lista de plantas. Pide responder en español, con lenguaje respetuoso, sin Markdown y usando solo los registros.
- **No envía** el correo, el UID ni datos personales. Solo nombre, especie y riegos.
- Con el campo vacío muestra un error en el campo y no consulta.
- Sin plantas muestra `ai_sin_registros` y **no llama a Gemini**.
- Sin conexión (modo avión) muestra el error en el área de respuesta y la app no se cierra.
- El texto de ejemplo del área de respuesta usa `tools:text`: se ve en el diseño, no en la app.

## Verificación (17-12-2026)

Probado en el emulador siguiendo el guion de la escala de apreciación, con la app recién instalada:

| # | Indicador | Resultado |
|---|---|---|
| 1 | Compila y abre en el Login | ✅ |
| 2 | Sin claves ni registros escritos en el código | ✅ |
| 3 | Lista con 5 plantas de Firestore, ordenadas por nombre | ✅ |
| 4 | El formulario no guarda con campos vacíos | ✅ |
| 5 | Agregar: aparece al volver, sin reiniciar | ✅ |
| 6 | El +1 se mantiene al cerrar y reabrir la app | ✅ |
| 7 | El Detalle muestra la planta tocada y Eliminar la borra | ✅ |
| 8 | Una cuenta nueva parte vacía y no ve las plantas de otra | ✅ |
| 9 | Reglas en modo producción, solo el dueño | ✅ |
| 10 | La IA no consulta con el campo vacío ni sin plantas | ✅ |
| 11 | La IA responde en español nombrando las plantas | ✅ |
| 12 | La IA lee datos frescos al agregar o eliminar | ✅ |
| 13 | En modo avión muestra el error y la app no se cierra | ✅ |
| 14 | Código de la IA según la pauta | ✅ |