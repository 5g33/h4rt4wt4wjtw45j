# JarFileForLOOSESS  (made by 5g33)

Minecraft **1.21.4 / Fabric** icin client-side test modu.
Sadece kendi test dunyanda kullanman icin yazildi.

## Moduller
Combat: KillAura (kamerayi cevirmeden vurur), TbotwithAim, AimAssist, TriggerBot, Criticals, Reach, AutoTotem, AntiKnockback
Movement: Fly, Speed, BoatFly, ElytraFly, Jesus, Spider, HighJump, Scaffold, NoFall, Blink
World: Nuker, FastBreak, FastPlace, AutoTool
Render: X-Ray, ESP, ChestEsp, Fullbright, Freecam
Misc: AntiAFK, LastDrink, Suicide

## Kullanim
- **Sag Shift** -> mavi GUI acilir/kapanir
- Module **sol tik** -> ac/kapat
- Module **sag tik** -> keybind ekrani (Add/Change Key, Remove Key)
- Tuslar `config/jarfileforloosess-keybinds.properties` dosyasina kaydedilir
- Hicbir modulun varsayilan tusu yoktur, hepsini sen atarsin

## Build
GitHub Actions ile otomatik derlenir (`.github/workflows/build.yml`),
ya da lokal: JDK 21 + `gradle build` -> `build/libs/JarFileForLOOSESS-1.0.0.jar`
Mods klasorunde **Fabric API (1.21.4)** de olmali.

## Notlar
- X-Ray, Sodium ile calismaz.
- FastBreak ve NoFall'un guclu hali tek kisilik dunyada (integrated server) calisir.
- Moduller client-side. Sunucularda anti-cheat bunlari yakalar.
