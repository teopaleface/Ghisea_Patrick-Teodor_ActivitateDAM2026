# Activitate DAM 2026

Ghisea Patrick-Teodor · grupa 1080

Proiect Android în Java, cu interfețe XML Views. Fiecare modul este o aplicație separată în același proiect Gradle.

## Deschidere și rulare

1. Deschide acest director în Android Studio și așteaptă sincronizarea Gradle.
2. Selectează JDK 17 sau 21 pentru Gradle. Versiunea inclusă în unele ediții Android Studio poate fi prea nouă pentru Gradle 8.11.1.
3. Instalează SDK Platform 35 și Build Tools 35.0.0, dacă IDE-ul le solicită.
4. Selectează configurația dorită (`laborator23`, `laborator4`, `challenge02` … `challenge11`), alege emulatorul și apasă Run.

Din terminal, cu JDK 17 sau 21 și Android SDK configurate:

```bash
./gradlew assembleDebug lintDebug
```

Fișierul `local.properties` este specific calculatorului și nu este inclus în Git. Android Studio îl generează local.

## Laboratorul 2–3

`SecondActivity` pornește aplicația, conform cerinței 5. Configurația MAIN/LAUNCHER se află în manifest. `MainActivity` este prima activitate creată și poate fi deschisă cu butonul de demonstrare a lifecycle-ului.

`LifecycleActivity` implementează și explică prin comentarii `onStart`, `onResume`, `onPause` și `onStop`. Toate cele trei activități o moștenesc. Fiecare etapă produce câte un mesaj E, W, D, I și V cu tag-ul `LifecycleDemo`. Mesajele E/W sunt demonstrații ale nivelurilor de log, nu erori ale aplicației.

În activitatea 2 se introduc un mesaj și două numere întregi. Un Intent explicit deschide activitatea 3, iar valorile sunt atașate într-un Bundle. Activitatea 3 le afișează într-un Toast și pe ecran. Butonul de întoarcere calculează suma și trimite mesajul de răspuns și rezultatul prin `setResult`, apoi închide activitatea cu `finish`. Activitatea 2 primește rezultatul în `onActivityResult` și îl afișează într-un Toast și într-un TextView.

Se folosește mecanismul clasic `startActivityForResult` pentru a ilustra laboratorul. În proiecte noi se recomandă Activity Result API. Suma este calculată ca `long`, astfel încât două valori `int` valide să nu producă overflow. Câmpurile goale și numerele din afara intervalului `int` sunt respinse.

### Logcat

În Android Studio: View → Tool Windows → Logcat. Selectează emulatorul și introdu:

```text
tag:LifecycleDemo level:VERBOSE
```

Pentru o singură activitate:

```text
tag:LifecycleDemo level:VERBOSE message:SecondActivity
```

La pornire se observă `onCreate → onStart → onResume`. La trecerea în activitatea 3, activitatea 2 primește `onPause`, iar după ce nu mai este vizibilă primește `onStop`. La întoarcere apar din nou `onStart` și `onResume`. Butonul pentru activitatea 1 permite urmărirea acelorași tranziții pentru clasa inițială.

Captura reală din [Logcat](dovezi/logcat-android-studio.png) arată cele patru etape cerute și toate cele cinci niveluri. Emulatorul fusese închis la salvarea capturii, de aceea apare OFFLINE; mesajele provin din execuția anterioară. [Exportul text](dovezi/lifecycle-logcat.txt) conține logurile filtrate.

## Laboratorul 4

Obiectul ales este `PachetFotografic`, o ofertă de servicii foto. Denumirea conține inițialele G, P și T. Atributele sunt denumire, preț, durată, categorie, locație, includerea unui album, editare profesională și evaluare.

`AddActivity` este varianta de bază a formularului. `AddAiActivity` păstrează funcționalitatea și controalele, cu o prezentare vizuală asistată de AI. Ambele rămân în proiect și sunt accesibile din activitatea principală.

Formularele includ TextView, EditText, Button, CheckBox, RadioButton, Spinner, RatingBar și Switch. `FormActivity` centralizează validarea și citirea controalelor. La salvare se construiește o instanță `PachetFotografic`; atributele ei sunt serializate într-un Bundle și returnate activității principale, care reconstruiește obiectul și îl afișează în TextView.

Prețul și durata trebuie să fie pozitive, iar denumirea este obligatorie. Butonul Renunță revine fără a înlocui obiectul afișat. Datele sunt păstrate în memoria activității și prin starea salvată pentru recrearea ecranului; laboratorul nu cere o bază de date sau persistență după închiderea aplicației.

## Challenge-uri din laboratoarele cu slide-uri (Sava Iulian)

Fiecare challenge este un modul separat, cu aplicația lui. În Android Studio se alege `challenge02` … `challenge11` din lista de configurații.

Slide-ul 4 cere „obiectul primit” din listă. Nu am găsit o alocare pe nume, așa că am ales numărul 2, `Ceas`.

| Modul | Laborator | Ce face | minSdk |
| --- | --- | --- | --- |
| `challenge02` | 02, App Lifecycle | Loguri E/W/D/I/V în `onStart`, `onResume`, `onPause`, `onStop` (tag `CicluViata`). Activitatea 1 trimite un string activității 2 prin Intent, activitatea 3 întoarce un mesaj afișat în Toast. | 27 |
| `challenge03` | 03, Views | Layout pe două coloane, cu ConstraintLayout și LinearLayout, texte în `strings.xml`. Butonul devine activ doar cu Switch-ul pornit. EditText gol primește eroare, altfel textul ajunge în TextView, cu Toast de confirmare. | 27 |
| `challenge04` | 04, Obiecte | Clasa `Ceas` implementează Parcelable și are 7 atribute: String, int, boolean, enum, float, String și String[]. Formularul se deschide cu „Adaugă obiect”, iar obiectul revine prin Activity Result API și se afișează în TextView. | 24 |
| `challenge05` | 05, View-uri complexe | `Ceas` primește data de expirare a garanției, aleasă din DatePicker. Obiectele intră într-un ListView prin `toString`. Click deschide o activitate de vizualizare, click lung cere confirmare și șterge. | 23 |
| `challenge06` | 06, Custom Adapter | Pornește de la `challenge05`. Lista folosește `CeasAdapter` (BaseAdapter cu ViewHolder) și un rând propriu, `item_ceas.xml`, cu marca, prețul, tipul, rezistența la apă și garanția. Click pe un ceas deschide formularul completat cu datele lui; la salvare se modifică același obiect, nu se adaugă altul. Obiectele circulă prin Parcelable. | 23 |
| `challenge06fragmente` | 06, Fragmente și navigație (varianta veche a laboratorului) | Navigation Drawer cu două opțiuni. Fragmentul 1 afișează Toast-ul „Ați scris: …”, trimite textul activității prin `setFragmentResult` și se închide, iar fragmentul 2 afișează textul primit prin argumente. | 27 |
| `challenge07` | 07, Conexiuni la rețea | LinearLayout vertical cu TextView sus, buton și ImageView jos. Butonul descarcă un text și o imagine pe un thread de fundal (`ExecutorService`), iar rezultatul ajunge în interfață prin `Handler` pe thread-ul principal. | 23 |
| `challenge09` | 09, Fișiere JSON | Clasa `Ceas` (marcă, preț, rezistent la apă, tip) cu constructor gol și getteri/setteri. Lista de ceasuri se descarcă în fundal din [`date/ceasuri.json`](date/ceasuri.json), se parsează cu `JSONArray` și se afișează într-un ListView, cu Toast pentru numărul de elemente. | 23 |
| `challenge11` | 11, Stocare | Pornește de la `challenge06`. Un ceas nou se adaugă în fișierul intern `ceasuri.dat` (ObjectOutputStream, `Ceas` e și Serializable). După modificarea din click sau după ștergere, lista din fișier se rescrie, iar la pornire se citește din fișier. Activitatea Setări alege dimensiunea (SeekBar) și culoarea textului (RadioGroup) și le salvează în SharedPreferences; formularul de adăugare le aplică la fiecare deschidere. | 23 |

În `challenge06fragmente`, activitatea deschide fragmentul 2 din `OnBackStackChangedListener`, după ce `popBackStack` a terminat. Dacă l-ar deschide direct din listenerul rezultatului, tranzacția ar porni înainte ca fragmentul 1 să fie scos din stivă.

Logcat pentru `challenge02`:

```text
tag:CicluViata level:VERBOSE
```

Testare pe emulator Pixel 7, Android 15 / API 35, prin apăsări reale în aplicații: adăugarea și modificarea unui ceas în `challenge06`, descărcarea textului și a imaginii în `challenge07`, încărcarea celor 5 ceasuri din JSON în `challenge09`, păstrarea ceasului adăugat și a prețului modificat după repornirea aplicației și aplicarea setărilor de text în `challenge11`, mesajele, erorile la câmpuri goale, activarea butonului, obiectele returnate, data aleasă în DatePicker, ștergerea cu Da și Nu, păstrarea datelor la rotire și navigarea din meniu. Compilare și Lint reușite. Capturile sunt în `dovezi` (`c2-…` până la `c11-…`; `c6-…` sunt de la varianta cu fragmente, `c6adapter-…` de la Custom Adapter), iar logurile în `dovezi/c2-logcat.txt`. Valorile minSdk sunt declarate și verificate de Lint, dar aplicațiile au rulat doar pe API 35.

## Verificări efectuate

Compilare `assembleDebug` și Android Lint: reușite pentru ambele module. Lint păstrează avertismente de stil, internaționalizare și API-uri vechi; nu există erori blocante.

Testare efectivă pe emulator ARM64 Pixel 7, Android 15 / API 35:

- activitatea 2 este lansată la pornire;
- mesajul și valorile 10 și 20 ajung în activitatea 3, iar rezultatul 30 revine;
- 2147483647 + 2147483647 produce 4294967294 și se întoarce corect;
- un câmp numeric gol nu deschide activitatea 3;
- navigarea la activitatea 1 și revenirea funcționează;
- formularul de bază returnează „Portret de toamna”, 350 lei, 60 minute;
- formularul AI returnează „Eveniment de seara”, 500 lei, 90 minute, Exterior, album inclus;
- Logcat conține nivelurile E/W/D/I/V și tranzițiile lifecycle.

Capturile sunt în directorul `dovezi`. Compatibilitatea API 24 este declarată în proiect și verificată de Lint; rularea efectivă a fost verificată pe API 35.

## Repere pentru explicarea codului

- Intent descrie activitatea care trebuie deschisă; Bundle transportă valorile asociate cheilor.
- `setResult(RESULT_OK, intent)` pregătește răspunsul; `finish()` revine la activitatea precedentă.
- `onPause` indică pierderea prim-planului; `onStop` indică faptul că activitatea nu mai este vizibilă.
- Un control de UI se citește prin ID-ul său din XML; câmpurile se validează înainte de construirea obiectului.
- Cele două formulare folosesc același model și același contract de returnare, chiar dacă arată diferit.

Codul și varianta vizuală AI au fost realizate cu asistență AI și sunt comentate pentru parcurgere și explicare.

## Documentație

- [Ciclul de viață al activităților](https://developer.android.com/guide/components/activities/activity-lifecycle)
- [Primirea unui rezultat de la o activitate](https://developer.android.com/training/basics/intents/result)
- [Logcat în Android Studio](https://developer.android.com/studio/debug/logcat)
