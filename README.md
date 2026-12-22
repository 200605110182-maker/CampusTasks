# CampusTasks — Kotlin Domain Model

NIM: 200605110182  
Branch: `assignment/kotlin-domain-200605110182`

## Aturan Domain
1. Setiap `Task` mengimplementasikan `Identifiable` dengan `id: String` unik.
2. `title`: wajib setelah di-*trim* memiliki panjang **3 sampai 80 karakter**.
3. `description`: opsional (`String?`); jika kosong atau hanya spasi, dinormalisasi menjadi `null`.
4. `estimatedMinutes`: wajib berada pada rentang **5 sampai 480 menit**.
5. `tags`: berupa `Set<String>`; setiap tag wajib non-blank, dinormalisasi (*trim* + huruf kecil), dan duplikat otomatis hilang.
6. Perubahan status dilakukan secara *immutable* melalui `markInProgress()` dan `markDone()`.
7. Pembuatan task menggunakan `CreateTaskResult` (`Success` atau `Invalid`) tanpa operator `!!`.
8. Query domain tersedia pada `TaskQueries`: `openTasks`, `tasksByPriority`, `searchByKeyword`, `groupByStatus`, dan generic `findById`.

## Menjalankan Unit Test
```bash
./gradlew testDebugUnitTest
```
Di Windows PowerShell / CMD:
```bat
gradlew.bat testDebugUnitTest
```
