# ReceptBox

Android aplikace pro objevování receptů, ukládání oblíbených a správu nákupního seznamu. Recepty se načítají z veřejného API [TheMealDB](https://www.themealdb.com/api.php).

Závěrečný projekt z předmětu Mobilní technologie, UTB Zlín.

## Obsah

- [Funkce](#funkce)
- [Návrh obrazovek](#návrh-obrazovek)
- [Spuštění](#spuštění)

## Funkce

Funkce podle návrhu aplikace:

- **Recepty:** náhodný recept dne, vyhledávání a kategorie
- **Filtry:** kategorie, kuchyně a hlavní surovina
- **Oblíbené:** recepty uložené v telefonu, dostupné i bez internetu
- **Nákupní seznam:** suroviny přidané z receptu, seskupené podle receptů
- **Připomínka nákupu:** oznámení ve vybrané dny a čas
- **Skenování:** rozpoznání suroviny nebo čárového kódu kamerou a vyhledání receptů

## Návrh obrazovek

### Objevování receptů

<table>
  <tr>
    <th>1 Recepty (domů)</th>
    <th>2 Filtry</th>
  </tr>
  <tr>
    <td valign="top"><img src="docs/screens/01-recepty.png" width="240" alt="Domovská obrazovka s receptem dne a dalšími recepty"></td>
    <td valign="top"><img src="docs/screens/02-filtry.png" width="240" alt="Panel s filtry receptů"></td>
  </tr>
  <tr>
    <td valign="top">Vyhledávání, kategorie, recept dne a další recepty.</td>
    <td valign="top">Výběr kategorie, kuchyně a hlavní suroviny.</td>
  </tr>
</table>

### Detail receptu

<table>
  <tr>
    <th>3 Detail receptu</th>
  </tr>
  <tr>
    <td><img src="docs/screens/03-detail-receptu.png" width="240" alt="Detail receptu se surovinami a postupem"></td>
  </tr>
  <tr>
    <td>Celá rolovaná stránka: suroviny s množstvím, přidání do nákupního seznamu a postup.</td>
  </tr>
</table>

### Oblíbené

<table>
  <tr>
    <th>4 Oblíbené</th>
    <th>4b Oblíbené – prázdný stav</th>
  </tr>
  <tr>
    <td valign="top"><img src="docs/screens/04-oblibene.png" width="240" alt="Seznam oblíbených receptů"></td>
    <td valign="top"><img src="docs/screens/04b-oblibene-prazdne.png" width="240" alt="Prázdné oblíbené"></td>
  </tr>
  <tr>
    <td valign="top">Uložené recepty dostupné offline.</td>
    <td valign="top">Návod, jak přidat první recept.</td>
  </tr>
</table>

### Nákup

<table>
  <tr>
    <th>5 Nákupní seznam</th>
    <th>5b Nákupní seznam – prázdný stav</th>
    <th>6 Připomínka nákupu</th>
  </tr>
  <tr>
    <td valign="top"><img src="docs/screens/05-nakupni-seznam.png" width="240" alt="Nákupní seznam seskupený podle receptů"></td>
    <td valign="top"><img src="docs/screens/05b-nakupni-seznam-prazdny.png" width="240" alt="Prázdný nákupní seznam"></td>
    <td valign="top"><img src="docs/screens/06-pripominka-nakupu.png" width="240" alt="Nastavení připomínky nákupu"></td>
  </tr>
  <tr>
    <td valign="top">Odškrtávání koupených položek, mazání přejetím.</td>
    <td valign="top">Návod, jak přidat suroviny z receptu.</td>
    <td valign="top">Čas, dny opakování a náhled oznámení.</td>
  </tr>
</table>

### Skenování

<table>
  <tr>
    <th>7 Skenování</th>
    <th>8 Výsledky skenu</th>
  </tr>
  <tr>
    <td valign="top"><img src="docs/screens/07-skenovani.png" width="240" alt="Skenování suroviny kamerou"></td>
    <td valign="top"><img src="docs/screens/08-vysledky-skenu.png" width="240" alt="Recepty s naskenovanou surovinou"></td>
  </tr>
  <tr>
    <td valign="top">Režim čárového kódu nebo suroviny.</td>
    <td valign="top">Recepty, které obsahují naskenovanou surovinu.</td>
  </tr>
</table>

### Stavy aplikace

<table>
  <tr>
    <th>9a Chyba – bez internetu</th>
    <th>9b Nic nenalezeno</th>
    <th>9c Načítání</th>
  </tr>
  <tr>
    <td valign="top"><img src="docs/screens/09a-bez-internetu.png" width="240" alt="Chybový stav bez internetu"></td>
    <td valign="top"><img src="docs/screens/09b-nic-nenalezeno.png" width="240" alt="Vyhledávání bez výsledků"></td>
    <td valign="top"><img src="docs/screens/09c-nacitani.png" width="240" alt="Načítání receptů"></td>
  </tr>
  <tr>
    <td valign="top">Opakování pokusu nebo přechod do oblíbených.</td>
    <td valign="top">Možnost zrušit filtry.</td>
    <td valign="top">Zástupné prvky během načítání.</td>
  </tr>
</table>

## Spuštění

1. Otevřete složku projektu v Android Studiu.
2. Počkejte na dokončení Gradle Sync.
3. Vyberte emulátor nebo připojené zařízení a klikněte na **Run**.

Pro načítání nových receptů je potřeba připojení k internetu.
