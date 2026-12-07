# Praktiline töö (Java)

Õpilane: Roman Loboda
Õpetaja: Sergei Lobõšev

## Kompileerimine ja käivitamine

Käivita käsud projekti juurkaustas. Kontrollis kasutati VS Code’i Java laiendusega kaasas olevat JDK-d 25.0.4.1. Kui JDK käsud on juba otsinguteel, jäta esimene rida vahele.

```sh
export PATH="$HOME/.vscode/extensions/redhat.java-1.58.0-darwin-arm64/jre/25.0.4.1-macosx-aarch64/bin:$PATH"
javac -version
javac -encoding UTF-8 -Xlint:all -Werror -d out src/Harjutus*.java

for n in 1 2 3 4 5 6 8 9 10 11 12 13; do
    java -cp out "Harjutus$n"
done

printf '4\n' | java -cp out Harjutus7
printf '1\n' | java -cp out Harjutus14
printf '2\n' | java -cp out Harjutus14
```

Klaviatuurilt sisestamiseks käivita `java -cp out Harjutus7` või `java -cp out Harjutus14`.

## Harjutused ja kontrolli tulemused

| Harjutus | Tulemus |
| --- | --- |
| 1. Autonäitus | Lavale sõidab ka teine auto. Viimane rida teatab järgmise sõidu algusest. |
| 2. Autoslaalom | Kolm väravat annavad kuus punkti. Kolm lisapunkti tõstavad summa üheksani. Seejärel kuvatakse `Pit stop: true`. |
| 3. Sõidurežiim | Valitud on `COMFORT`. Võrdlused režiimidega `ECO` ja `SPORT` annavad mõlemad `false`. |
| 4. Garaaži tõkkepuu | Pääsme ja koodiga `4242` avaneb tõkkepuu ning sisse pääseb üks auto. Koodiga `42` küsitakse veel kahte numbrit. Vale koodi või puuduva pääsme korral jääb loendur nulli. |
| 5. Auto juhtpult | `lights` ja `headlights` lülitavad esituled sisse. `horn` annab helisignaali. Töötavad ka parkimiskäsk ja tundmatu käsu teade. |
| 6. Võidusõit | Kuue ringiga koguneb kolm boonuspunkti. Pärast punktisummat kuvatakse `Gold medal!`. |
| 7. Varuosakastid | Neljandas kastis on õlifilter. Iga kehtiva valiku järel jääb suletuks kolm kasti. Vigane sisend annab veateate. |
| 8. Ringiloendurid | Sinisel ja punasel autol on kummalgi kaks ringi. Kolmanda auto loendur algab nullist. |
| 9. Ralli kontrollpunktid | Sinine auto läbib kahe- ja kolmepunktilise kontrollpunkti ning saab viis punkti. Punane auto saab esimesest kontrollpunktist kaks punkti. |
| 10. Parkimisautomaat | Ühe mündiga ost ebaõnnestub. Nelja sisestatud mündi eest saab osta kolme mündi hinnaga pileti. `refund()` tagastab ühe mündi ning saldo on seejärel null. |
| 11. Turvaauto | Mõlemad autod alustavad ringi ja peatuvad. Turvaauto teatab pärast vilkuri sisselülitamist, et rada on vaba. |
| 12. Boksiala | Kolm nummerdatud autot saavad erinevat hooldust. Elektriauto aku laetakse. |
| 13. Autotöökoda | Igal sõidukil on oma kontroll. Kaubikul kontrollitakse kaubaruumi uste lukustumist. Pärast iga kontrolli kuvatakse teade ülevaatuse kleebise kohta. |
| 14. Proovisõit | Valik `1` käivitab linnaauto proovisõidu, tagurpidi parkimise ja helisignaali. Valik `2` käivitab elektriauto proovisõidu ja tulede vilgutamise. Vigane valik annab juhise. |

## Failid ja kontroll

- Loodi 14 lähtefaili `src/Harjutus1.java` kuni `src/Harjutus14.java` ning `README.md`. Ülesande DOCX ja olemasolevad failid jäid muutmata.
- Kõik 14 programmi kompileeriti korraga ülaltoodud `javac` võtmetega ja käivitati käsuga `java -cp`. Kontrollis kasutati väljundkausta `out` ajutises kataloogis. Võrreldi 32 käivituse väljundit oodatud tulemustega. Harjutuste 4 ja 5 lisaharusid kontrolliti ajutistes lähtefailide koopiates. Harjutustes 7 ja 14 kontrolliti kehtivaid valikuid, lubatud vahemikust väljas arve, teksti ning tühja sisendit.
- Kompileerimisel ei olnud vigu ega hoiatusi. Kõik käivitused lõppesid veata ning väljund vastas oodatule.
- Sobivat aruandemalli ei leitud. Tulemused on dokumenteeritud siin.
- Avalik GitHubi repositoorium: https://github.com/gn5sqd99sy-design/Sergey-Lobyshev-Praktiline-Java
