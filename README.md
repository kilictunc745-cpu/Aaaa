# Tnc Animals

Forge 1.20.1 icin kisisel hayvan modu (yayinlanmayacak). 10 orijinal mob, 10 item, 10 spawn yumurtasi.
Tum modeller, dokular ve kod sifirdan yazildi (baska modlardan kopya yok).

## Moblar
| Mob | Nerede | Not |
|---|---|---|
| Yengec (crab) | Plajlar | Kiskac birakir, pisirilince yenir |
| Penguen (penguin) | Karli bolgeler | Suya girer, tuy birakir (ok yapilir) |
| Kapibara (capybara) | Bataklik, nehir, jungle | Sakin, suyu sever |
| Rakun (raccoon) | Ormanlar | Kurtlardan kacar |
| Cicek Inek (bloom_cow) | Cicek ormani, meadow | Makasla cicek verir |
| Parilti Guvesi (glowmoth) | Dark forest, bataklik, lush caves | Ucar, parilti tozu birakir |
| Cakil Kaplumbagasi (pebble_tortoise) | Dag/tas bolgeleri | 30 can, zirhli |
| Kum Kostebegi (dune_mole) | Col, badlands | Dusman |
| Magma Semenderi (magma_newt) | Nether | Ates bagisik, vurani yakar |
| Kar Tavsani (snow_hare) | Karli bolgeler | Hizli, urkek |

Tarifler: pismis yengec kiskaci (firin/smoker/kamp atesi), 4 parilti tozu -> glowstone,
4 magma pulu -> magma block, flint+stick+penguen tuyu -> 4 ok.

## Derleme (Codespaces)
```
unzip -o tnc-animals.zip
chmod +x gradlew
./gradlew build
```
Jar: `build/libs/tncanimals-1.0.0.jar` -> mods klasorune at.
Her push'ta GitHub Actions da jar'i derleyip "Artifacts" altina koyar.

## Dokulari/modelleri degistirmek
`tools/gen_assets.py` icinde her mobun kutulari ve renkleri var. Duzenle, sonra:
```
pip install pillow
python3 tools/gen_assets.py
```
Bu, `ModModels.java`, mob dokulari, item dokulari, lang, loot, tarif ve spawn JSON'larini yeniden uretir.
Elle cizdigin dokuyu kullanmak icin `assets/tncanimals/textures/entity/<mob>.png` dosyasini degistir
(UV duzenini bozma) ve bir daha gen_assets calistirma.

## Yeni mob eklemek
1. `gen_assets.py` -> MOBS, MOB_NAMES, LOOT, SPAWNS'a ekle
2. `entity/` altina sinif, `ModEntities`, `ModItems` (spawn yumurtasi), `ModEvents` (nitelik + spawn kurali), `ClientEvents`
