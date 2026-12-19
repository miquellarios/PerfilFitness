# Proves unitàries de la calculadora d’IMC

**Miquel Larios · PMDM · 19 de desembre de 2026**

[PerfilFitness](https://github.com/miquellarios/PerfilFitness) · [Branca `practica-tests-unitaris`](https://github.com/miquellarios/PerfilFitness/tree/practica-tests-unitaris) · [CalculadoraIMC.kt](app/src/main/java/org/insbaixcamp/appfitnessa/utils/CalculadoraIMC.kt) · [CalculadoraIMCUnitTest.kt](app/src/test/java/org/insbaixcamp/appfitnessa/CalculadoraIMCUnitTest.kt)

**Resultat final.** Han passat els 15 mètodes de la calculadora i la prova d’exemple del projecte. Durant la pràctica, cinc mètodes han detectat la pèrdua de decimals i dos han detectat que la funció acceptava pesos no finits.

| Execució | Executades | Correctes | Fallides | Captura de Gradle |
|---|---:|---:|---:|---|
| 1. Casos inicials | 7 | 7 | 0 | [Inicial](docs/proves/01-inicial.png) |
| 2. Exemple guiat i U01–U05 | 13 | 13 | 0 | [Ampliació](docs/proves/02-ampliacio.png) |
| 3. Arrodoniment a enters | 13 | 8 | 5 | [Regressió](docs/proves/03-regressio.png) |
| 3. Arrodoniment restaurat | 13 | 13 | 0 | [Restauració](docs/proves/04-restauracio.png) |
| 4. Abans de validar els pesos no finits | 15 | 13 | 2 | [Red](docs/proves/05-red.png) |
| 4. Després de la correcció | 15 | 15 | 0 | [Green](docs/proves/06-final.png) |
| Mòdul complet, inclòs `ExampleUnitTest` | 16 | 16 | 0 | [Mòdul](docs/proves/07-modul.png) |

No s’ha omès cap prova. Cada fila correspon a una execució independent.

## 1. Anàlisi de les proves inicials

La [pràctica de Notion](https://bolder-equipment-678.notion.site/Practica-Proves-Unitaries-6eba95a620de825db865013acb74c46a) parteix de FitnessAppB. El projecte PerfilFitness només incloïa una prova local d’exemple. Per reproduir el punt de partida, he adaptat la funció dels [apunts de testing](https://bolder-equipment-678.notion.site/Teoria-Testing-Android-5efa95a620de83a2954f01c40e119b96) i els [set mètodes inicials de FitnessAppB](https://github.com/enginedilema/FitnessAppB/blob/8f1156723784aee736315b19309247259abf65cc/app/src/test/java/org/insbaixcamp/fitnessappb/CalculadoraIMCUnitTest.kt) al paquet `org.insbaixcamp.appfitnessa`. He mantingut els noms, les entrades, els resultats esperats i les toleràncies originals.

| Mètode | Entrades (kg, cm) | IMC esperat | Tipus de cas | Resultat |
|---|---|---|---|---|
| `testCalcularIMC_ValorsStandard` | (70, 170) | 24.22 | Normal | Passa |
| `testCalcularIMC_AlçadaBaixa` | (70, 100) | 70.0 | Alçada baixa vàlida | Passa |
| `testCalcularIMC_AlçadaAlta` | (70, 250) | 11.2 | Alçada alta vàlida | Passa |
| `testCalcularIMC_PesVariat` | (60, 170) i (85, 180) | 20.76 i 26.23 | Normal | Passa |
| `testCalcularIMC_PesZero` | (0, 170) | 0.0 | Límit | Passa |
| `testCalcularIMC_AlçadaZeroOInvalida` | (70, 0) i (70, −170) | 0.0 en tots dos | Límit i invàlid | Passa |
| `testCalcularIMC_PesNegatiu` | (−70, 170) | 0.0 | Invàlid | Passa |

**Per què hi ha set mètodes i nou combinacions?** JUnit compta els mètodes amb `@Test`. Cinc mètodes proven una sola entrada i dos en proven dues cadascun. Si falla la primera asserció d’un mètode, JUnit interromp aquell mètode abans de la segona.

**Què indica el tercer paràmetre d’`assertEquals`?** És la diferència absoluta màxima admesa entre els valors esperat i obtingut. Amb `0.000001` es pot tolerar una petita diferència de representació d’un `Double` i detectar un error d’una centèsima.

**Per què no cal un emulador?** La funció només fa operacions matemàtiques de Kotlin. JUnit 4.13.2 executa les proves de `src/test` a la JVM de l’ordinador sense cap pantalla, context ni servei d’Android.

## 2. Ampliació amb el patró AAA

He calculat els valors de referència per separat amb `pes × 10000 / alçada²`, amb l’alçada en centímetres. A cada mètode he preparat les dues entrades (*Arrange*), he cridat la funció una vegada (*Act*) i he comparat el resultat amb una constant (*Assert*).

| Cas | Pes (kg) | Alçada (cm) | Què comprova | Càlcul o regla | Esperat | Obtingut |
|---|---:|---:|---|---|---:|---:|
| Guiat | 80.0 | 200 | Resultat enter exacte | 80 / 2² | 20.0 | 20.0 |
| U01 | 72.5 | 175 | Pes decimal | 72.5 / 1.75² ≈ 23.673469 | 23.67 | 23.67 |
| U02 | 65.0 | 173 | Arrodoniment a l’alça | 65 / 1.73² ≈ 21.718066 | 21.72 | 21.72 |
| U03 | 1.0 | 1 | Límit positiu tècnic | 1 / 0.01² | 10000.0 | 10000.0 |
| U04 | 0.0 | 0 | Dues entrades a zero | L’alçada zero impedeix dividir | 0.0 | 0.0 |
| U05 | −0.01 | 180 | Pes negatiu proper a zero | Es rebutja el pes abans del càlcul | 0.0 | 0.0 |

U03 comprova la conversió d’un centímetre a metres. U05 té una limitació interessant. Si s’ometés la validació del pes, el resultat també s’arrodoniria a zero. La prova original amb −70 kg permet detectar aquest error.

## 3. Detecció i correcció d’una regressió

Després de desar la versió correcta amb 13 proves, he substituït temporalment `round(imc * 100) / 100` per `round(imc)`. Gradle ha registrat aquestes cinc fallades.

| Mètode | Esperat | Amb el defecte | Després de restaurar |
|---|---:|---:|---|
| `testCalcularIMC_ValorsStandard` | 24.22 | 24.0 | 24.22 · Passa |
| `testCalcularIMC_AlçadaAlta` | 11.2 | 11.0 | 11.2 · Passa |
| `testCalcularIMC_PesVariat` (60 kg, 170 cm) | 20.76 | 21.0 | 20.76 · Passa |
| `calcularIMC_pesDecimal72_5Alcada175_retorna23_67` | 23.67 | 24.0 | 23.67 · Passa |
| `calcularIMC_pes65Alcada173_arrodoneixA21_72` | 21.72 | 22.0 | 21.72 · Passa |

**Per què encara passen vuit proves?** Els resultats enters, com el 20.0 de l’exemple guiat, es mantenen iguals. Les entrades rebutjades retornen zero abans d’arribar a l’arrodoniment. A `PesVariat`, la primera asserció ha fallat i ha impedit comprovar el segon pes durant aquella execució.

He restaurat l’arrodoniment a dues xifres decimals. Les [13 proves han tornat a passar](docs/proves/04-restauracio.png).

![Cinc mètodes detecten la regressió de l’arrodoniment](docs/proves/03-regressio.png)

## 4. Pesos no finits

**Red.** He afegit dues proves independents amb una alçada de 170 cm. Les dues han [fallat abans del canvi](docs/proves/05-red.png).

| Pes | Esperat | Abans | Després |
|---|---:|---|---:|
| `Double.NaN` | 0.0 | `NaN` | 0.0 |
| `Double.POSITIVE_INFINITY` | 0.0 | `Infinity` | 0.0 |

**Green.** La comparació `pes < 0` dona fals tant per a `NaN` com per a l’infinit positiu. El primer no admet una comparació d’ordre i el segon és superior a zero. La condició nova els rebutja abans de fer la divisió.

```kotlin
if (alçada <= 0 || pes < 0 || !pes.isFinite()) return 0.0
```

**Refactor.** He mantingut una sola validació al principi de la funció i he documentat les unitats i el valor de retorn per a entrades invàlides. La fórmula conserva els dos decimals. Han passat les 15 proves de la classe.

![Execució final dels quinze mètodes de CalculadoraIMCUnitTest](docs/proves/06-final.png)

## Cobertura i límits

He mesurat la cobertura de `CalculadoraIMC` amb JaCoCo 0.8.14 durant l’execució del mòdul. L’[informe de cobertura](docs/proves/cobertura.csv) registra **4 de 4 línies executables i 8 de 8 branques**. Aquest percentatge correspon únicament a la calculadora.

Executar una línia no garanteix que se’n comprovi el resultat amb prou precisió. Per exemple, el cas guiat passa per la línia d’arrodoniment i continua passant quan es perden els decimals. Els casos U01 i U02 sí que detecten el defecte. Tampoc s’ha verificat la introducció de dades des d’una pantalla de l’aplicació.

## Com reproduir el resultat

Entorn utilitzat a Windows amb JDK 25, Gradle 9.6.0 i Android SDK 37.0. Des de l’arrel del projecte, la primera ordre executa només la classe d’IMC i la segona executa totes les proves locals del mòdul.

```powershell
.\gradlew.bat :app:testDebugUnitTest --tests org.insbaixcamp.appfitnessa.CalculadoraIMCUnitTest
.\gradlew.bat :app:testDebugUnitTest
```

A Linux o macOS es pot substituir `.\gradlew.bat` per `sh ./gradlew`. Gradle genera l’informe a `app/build/reports/tests/testDebugUnitTest/index.html`. Les captures de la taula inicial conserven els resultats de cada fase abans de l’execució següent.
