# Moj IT servis

Preprosta aplikacija za rezervacijo servisnega termina, narejena pri predmetu MOAp (naloga Using Keyboards, Input Controls, Alerts, and Pickers). Uporabnik izbere napravo, vpiše svoje podatke, opiše težavo, izbere datum in uro ter potrdi rezervacijo. Rezervacija je samo demonstracijska, nič se ne pošlje.

## Delovanje

- Na začetnem zaslonu izbereš napravo: **Računalnik**, **Telefon** ali **Tiskalnik**.
- Odpre se obrazec, ki ima v naslovu izbrano napravo.
- Vpišeš ime in priimek, e-pošto, telefon in opis težave. Za vsako polje se odpre primerna tipkovnica.
- V izbirniku izbereš vrsto posega (Diagnostika, Popravilo, Nadgradnja, Drugo).
- S klikom na datum in uro se odpreta izbirnika za datum in uro.
- Izbereš način kontakta (E-pošta, Telefonski klic ali SMS).
- Gumb **Potrdi rezervacijo** preveri podatke. Če kaj manjka ali je termin v preteklosti, se prikaže opozorilo.
- Če je vse v redu, se prikaže povzetek z gumboma **Potrdi** in **Prekliči**.

## Ikona

Bel koledar na zelenem ozadju. Za zamenjavo uredi datoteki `app/src/main/res/drawable/ic_launcher_foreground.xml` in `app/src/main/res/drawable/ic_launcher_background.xml`.

## Posnetki zaslona

| Začetni zaslon | Obrazec | Manjkajoči podatki | Tipkovnica za telefon |
|---|---|---|---|
| ![Začetni zaslon](screenshot_glavni.png) | ![Obrazec](screenshot_izpolnjen.png) | ![Manjkajoči podatki](screenshot_napake.png) | ![Tipkovnica](screenshot_tipkovnica.png) |

| Vrsta posega | Izbira datuma | Izbira ure | Povzetek | Uspešna oddaja |
|---|---|---|---|---|
| ![Vrsta posega](screenshot_spinner.png) | ![Datum](screenshot_datum.png) | ![Ura](screenshot_ura.png) | ![Povzetek](screenshot_povzetek.png) | ![Uspešna oddaja](screenshot_uspeh.png) |

## Vprašanja

**1. V čem se pri EditText razlikujejo vrednosti inputType="textEmailAddress", "phone" in "textMultiLine"?**  
Pri textEmailAddress se odpre tipkovnica z znakom @, pri phone številčnica, pri textMultiLine pa lahko pišeš v več vrsticah.

**2. Kakšna je naloga razredov ArrayAdapter in Spinner ter metode onItemSelected()?**  
Spinner je spustni seznam, ArrayAdapter mu poda vrednosti iz tabele, onItemSelected() pa se pokliče, ko uporabnik izbere možnost.

**3. Zakaj uporabimo RadioGroup, če ponujamo tri medsebojno izključujoče možnosti?**  
Ker RadioGroup poskrbi, da je hkrati izbrana samo ena možnost.

**4. Kakšna je razlika med AlertDialog in DatePickerDialog oziroma TimePickerDialog?**  
AlertDialog prikaže sporočilo z gumbi, DatePickerDialog in TimePickerDialog pa sta namenjena izbiri datuma oziroma ure.

**5. Kako s pomočjo Intent in putExtra prenesemo izbrano napravo v drugo dejavnost?**  
Ustvarimo Intent za RezervacijaActivity, z putExtra dodamo ime naprave, v drugi dejavnosti pa ga preberemo z getStringExtra.

**6. Kdaj se v vaši aplikaciji izvede potrditvena in kdaj preklicna veja dialoga?**  
Potrditvena veja se izvede ob kliku na Potrdi in prikaže Toast o uspešni oddaji, preklicna pa ob kliku na Prekliči, ko se dialog zapre in ostanemo v obrazcu.
