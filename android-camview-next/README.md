# AIO CamView NEXT 2.0.0-beta2

Nowa aplikacja Android, osobny identyfikator `pl.aiotunerhub.camviewnext.stable`. Nie jest modyfikacją DEX ani poprzedniego APK. Może działać obok poprzednich wersji. Brak automatycznej migracji konfiguracji. Android 8+ (minSdk 26, targetSdk 34; dystrybucja poza Google Play), LibVLC 3.6.0 z Maven Central, kod Java 17. ARM64, ARMv7, x86_64 (emulator). Brak analityki, reklam i zewnętrznego backendu.

## Funkcje w kodzie
- Pionowa lista i edycja kamer, oddzielny proces `:player` z własnym Activity, bez AlertDialog jako odtwarzacza. Normalny podgląd 16:9. Przycisk pełnego ekranu przełącza WYŁĄCZNIE ekran odtwarzacza w poziom, chowa systemowe paski i cały interfejs. Dotknięcie wyświetla sterowanie; Wstecz wraca do pionowego podglądu, kolejne Wstecz do listy. Dopasuj / Wypełnij, zoom cyfrowy do 4x i przesuwanie. Gesty i zachowanie na urządzeniu wymagają testu.
- RTSP, HD/SD, TCP, dźwięk, SW/HW, jedna automatyczna próba SD/SW i ręczne ponowienie. Brak przechwytywania obrazu w tle. Działanie zależy od LibVLC i parametrów kamery.
- Wykrywanie WS-Discovery oraz odpowiedzi RTSP OPTIONS na porcie 554 w podsieci Wi-Fi (ograniczenie do maksymalnie 254 hostów). Wyniki są kandydatami, a nie automatycznie zapisanymi kamerami. Ignorowanie i przywracanie po IP, nie po MAC/UID.
- ONVIF GetCapabilities, GetProfiles, GetDeviceInformation, ContinuousMove z krótkim limitem i Stop. WS-Security UsernameToken Digest oraz HTTP Basic/Digest. HiChip CGI: próba dwóch ścieżek `param.cgi`, potwierdzanie struktury odpowiedzi, krokowe PTZ, pobranie ustawień i zapis bitrate/FPS/jakości po ponownym odczycie. Obsługa JPEG przez URI ONVIF lub kilka typowych ścieżek CGI. To alternatywne protokoły, nie gwarancja obsługi wszystkich urządzeń.
- Raport diagnostyczny z informacją o 404, timeoutach, ścieżce CGI i parametrach. Kopiowanie raportu. Wartości pól wyglądających na dane logowania są pomijane, przed udostępnieniem sprawdź raport.
- Zaszyfrowany magazyn konfiguracji AES-GCM / Android Keystore. Uwierzytelnianie HTTP/RTSP jest zależne od możliwości urządzenia; stare kamery mogą przesyłać ruch bez szyfrowania. Używaj zaufanego Wi-Fi lub VPN. Nie wystawiaj portów do internetu.

## Testy na urządzeniu

Dodaj profil własnej kamery. Sprawdź odtwarzanie, obrót ekranu, sterowanie PTZ, nagrywanie i przeglądanie archiwum SD. Obsługa tych funkcji zależy od kamery i jej oprogramowania.

## Budowa

Użyj JDK 17, Gradle 8.9 i Android SDK 35. Z katalogu aplikacji uruchom `gradle :app:lintDebug :app:assembleDebug :app:assembleDebugAndroidTest :app:assembleRelease`.

W gałęzi `android-camview-next` plik `.github/workflows/android-camview-next.yml` uruchamia testy JVM, lint i test na emulatorze API 34. APK debug służy wyłącznie do testów. Oddzielny pakiet release wymaga podpisania kluczem wydawcy przed dystrybucją. Ten proces nie publikuje APK.

## Dokumentacja protokołów
- https://www.onvif.org/profiles/ (ONVIF)
- https://www.onvif.org/ver20/ptz/wsdl/ptz.wsdl (PTZ)
- https://wiki.instar.com/en/720p_Series_CGI_List/ (wariant Hi3510 CGI)
- https://github.com/spagonic/ha-hi3510 (informacja o kompatybilnych kamerach; nie kopiowano kodu)
- https://central.sonatype.com/artifact/org.videolan.android/libvlc-all/3.6.0 (zależność)
