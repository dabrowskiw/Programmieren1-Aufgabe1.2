In dieser Woche machen wir mit den Array-Fingerübungen weiter. Wir arbeiten diesmal mit dem Caesar-Chiffre.

# Aufgabe 1

Implementieren Sie in der Klasse `ArrayUebungen` eine Methode `public static void printText(char[] text, boolean withNewline)`, die das übergebene `char[]` auf der Konsole als Text ausgibt (also einfach alle Zeichen der Reihe nach). Falls `withNewline` `true` ist, soll am Ende ein Zeilenumbruch ausgegeben werden (wie `System.out.println()`), sonst nicht (wie `System.out.print()`).

# Aufgabe 2

Implementieren Sie in der Klasse `ArrayUebungen` eine Methode `public static char caesarEncode(char c, char min, char max, int offset)`, die das übergebene Zeichen `c` nach dem [Caesar-Chiffre](https://de.wikipedia.org/wiki/Caesar-Verschl%C3%BCsselung) verschlüsselt. Dabei sollen nicht nur Buchstaben von A-Z verschlüsselt werden können, sondern generell beliebige Zeichen. Dafür werden mit den beiden chars `min` und `max` die untere und obere Schranke zur Verschlüsselung in der ASCII-Tabelle angegeben. Sie gehen also bei der Verschlüsselung genau wie auf der verlinkten Wikipedia-Seite beschrieben vor, nur, dass das Anfangszeichen nicht immer A ist, sondern `min`, und das Endzeichen ist `max`. 

Falls das übergebene Zeichen nicht zwischen `min` und `max` liegen sollte, soll wieder `c` unverschlüsselt zurückgegeben werden.

Bei der Verschlüsselung verschieben Sie um `offset` Zeichen. Um eine Entschlüsselung möglich zu machen, soll die Methode auch mit negativen Werten von `offset` umgehen können.

# Aufgabe 3

Implementieren Sie in der Klasse `ArrayUebungen` eine Methode `public static char[] caesarEncode(char[] plaintext, int offset)`, die alle Zeichen aus dem übergebenen Array mit dem übergebenen offset verschlüsselt und das komplette verschlüsselte Array zurückgibt. Dabei soll das übergebene Array `plaintext` nicht verändert werden, sondern ein neues Array erstellt werden, welches die verschlüsselten Zeichen enthält.

Dabei sollen die folgenden min- und max-Werte (siehe Aufgabe 2) verwendet werden:

* Für Kleinbuchstaben: min = 'a', max='z'
* Für Großbuchstaben: min = 'A', max = 'Z'
* Für Sonderzeichen: min = ' ', max = '@'

Zeichen, die in keine dieser drei Kategorien fallen, sollen gar nicht verschlüsselt werden (also unverschlüsselt in das Ergebnis-Array geschrieben werden).

# Aufgabe 4

Implementieren Sie in der Klasse `ArrayUebungen` eine Methode `public static char[][] bruteforceCaesar(char[] chiffretext, int maxoffset)`, die versucht, einen Caesar-Chiffre zu brechen. Dabei soll für alle Entschlüsselungsmöglichkeiten zwischen 0 (also keine Veränderung) und `maxoffset` die Entschlüsselung des übergebenen `chiffretext` berechnet werden. Beachten Sie dabei, dass Entschlüsselung mit einem bestimmten offset das gleiche bedeutet, wie Verschlüsselung mit dem negativen offset.

Die Ergebnisse sollen in dem zweidimensionalen Ergebnisarray zurückgegeben werden, wobei der Index im Ergebnisarray dem entschlüsselten offset entspricht. Nach einem Aufruf:

```java
char[][] decoded = bruteforceCaesar(chiffretext, 5);
```

sollte also `decoded[0]` den Chiffretext selber, `decoded[1]` die Entschlüsselung mit offset 1 (bzw. die Verschlüsselung des Chiffretext mit offset -1), etc. enthalten.

# Aufgabe 5

Implementieren Sie in der Klasse `ArrayUebungen` eine Methode `public static void doBruteforce(char[] chiffretext, int maxoffset)`, die einen bruteforce-Angriff auf einen Chiffretext ausführt und die Ergebnisse auf der Konsole ausgibt. Dabei sollen die probierten Entschlüsselungen zeilenweise ausgegeben werden, mit dem offset am Anfang der Zeile.

Der Code:

```java
char[] ct = new char[] {'O', 'l', 's', 's', 'v', '\'', 'e', 'v', 'y', 's', 'k'} ;
doBruteforce(ct, 8);
```

sollte also ausgeben:

```text
0: Olssv'evysk
-1: Nkrru&duxrj
-2: Mjqqt%ctwqi
-3: Lipps$bsvph
-4: Khoor#aruog
-5: Jgnnq"yqtnf
-6: Ifmmp!xpsme
-7: Hello world
-8: Gdkkn?vnqkc
-9: Fcjjm>umpjb
-10: Ebiil=tloia
```

Versuchen Sie, mit dieser Methode, den folgenden Chiffretext zu entschlüsseln:

Zwjngjjsywfv32Kaw2zstwf2wk2ywkuzsxxl2?2gxxwfkauzldauz2nwjklwzwf2Kaw2bwlrl>2oaw2Sjjsqk2xmfclagfawjwf>2mfv2cöffwf2vseal2fülrdauzw2Vafyw2lmf@2Auz2yjslmdawjw3

Sie können diesen wie folgt in ein `char[]` umwandeln:

```java
String chiffretextString = "Zwjngjjsywfv32Kaw2zstwf2wk2ywkuzsxxl2?2gxxwfkauzldauz2nwjklwzwf2Kaw2bwlrl>2oaw2Sjjsqk2xmfclagfawjwf>2mfv2cöffwf2vseal2fülrdauzw2Vafyw2lmf@2Auz2yjslmdawjw3";
char[] chiffretext = chiffretextString.toCharArray();
```
