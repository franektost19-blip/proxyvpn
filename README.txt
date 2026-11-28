ProxyVPN - Fabric 1.21.4 (klient)

BUDOWANIE (Java 21 + Gradle):
  gradle wrapper --gradle-version 8.12
  ./gradlew build
  Gotowy mod: build/libs/proxyvpn-1.0.0.jar -> do folderu mods (razem z Fabric API)

UZYCIE W GRZE:
  /vpn set 1.2.3.4:1080                 - proxy bez hasla
  /vpn set 1.2.3.4:1080 login haslo     - proxy z logowaniem
  /vpn off                              - wylacz
  /vpn status                           - sprawdz
Po zmianie wejdz ponownie na serwer. Singleplayer nie jest przez proxy.
Potrzebujesz dzialajacego proxy SOCKS5 (adres:port) - mod nie "tworzy" IP.

BEZ INSTALOWANIA NICZEGO (GitHub):
  1. Wrzuc caly ten folder (razem z ukrytym .github) do nowego repozytorium na GitHubie.
  2. Zakladka Actions -> workflow "build" -> po zakonczeniu pobierz Artifacts -> proxyvpn-jar.
  3. W srodku jest proxyvpn-1.0.0.jar - wrzuc do mods razem z Fabric API 0.119.2+1.21.4.
