# Typographie — Moteur de composition typographique en Java

> **Auteur :** [Arthur EDZOA] — [github.com/arthur-edzoa]  
> **Contexte :** Projet académique (INF371 – TD05, 2025)

---

## Présentation

Ce projet construit un petit moteur de composition typographique depuis les fondations, en utilisant la bibliothèque AWT de Java pour le rendu graphique. L'idée directrice est qu'un élément typographique quelconque — une lettre, un mot, une ligne, un paragraphe — peut être modélisé comme une **Boîte** (`Box`) : un rectangle caractérisé par une largeur, une hauteur au-dessus de la ligne de base (*ascent*), une profondeur en dessous (*descent*), et une capacité d'étirement. Les boîtes se composent récursivement en arbres, et le moteur parcourt ces arbres pour mesurer et rendre du texte justifié.

La conception est une application canonique de **l'héritage et du polymorphisme** : une racine abstraite `Box` définit l'interface ; les classes feuilles (`Glyph`, sous-classes de `Space`) implémentent les éléments atomiques ; les classes conteneurs (`Group` → `Hbox`, `Vbox`) agrègent les enfants et mettent en œuvre les algorithmes de mise en page. Le résultat est un petit compositeur à la TeX, construit progressivement en huit questions.

---

## Concepts clés

| Concept | Classe(s) | Complexité |
|---|---|---|
| Métriques de glyphe via `TextLayout` AWT | `Glyph` | O(1) par caractère |
| Espaces fixes / proportionnels | `FixedSpace`, `RelativeSpace` | O(1) |
| Justification horizontale (répartition du surplus) | `Hbox.doDraw` | O(n) par ligne |
| Empilement vertical avec interligne | `Vbox.doDraw` | O(n) par paragraphe |
| Factorisation de `toString` via `super.toString()` | `Box` | O(profondeur) |

La justification dans `Hbox` s'effectue en un seul passage : le surplus `(w − largeurNaturelle)` est réparti entre les enfants étirables proportionnellement à leur `stretchingCapacity`, en miroir du modèle de glue de TeX.

---

## Hiérarchie d'héritage

```
Box (abstraite)
├── Glyph
├── Space (abstraite)
│   ├── FixedSpace
│   └── RelativeSpace
└── Group (abstraite)
    ├── TestableGroup
    ├── Hbox
    └── Vbox
```

Toutes les classes se trouvent dans le paquet `typo`, à l'exception de `Page` et `Test` qui appartiennent au paquet par défaut.

---

## Structure des fichiers

```
typographie/
├── src/
│   ├── Page.java               # Fenêtre AWT qui affiche une Box comme une page
│   ├── Test.java               # Tous les tests (test1 … test8b)
│   └── typo/
│       ├── Box.java            # Racine abstraite : largeur, ascent, descent, stretchingCapacity
│       ├── Glyph.java          # Caractère unique, mesuré via TextLayout
│       ├── Space.java          # Espace typographique abstrait
│       ├── FixedSpace.java     # Espace fixe, non étirable
│       ├── RelativeSpace.java  # Espace proportionnel à la police, étirable
│       ├── Group.java          # Conteneur abstrait avec LinkedList<Box>
│       ├── TestableGroup.java  # Groupe test pour vérifier la structure
│       ├── Hbox.java           # Groupe horizontal (ligne) avec justification
│       └── Vbox.java           # Groupe vertical (paragraphe) avec interligne
├── README.md
├── README.fr.md
└── LICENSE
```

---

## Prérequis

- **Java 8+** (utilise `java.awt`, `java.awt.font`, `java.awt.geom`)
- Aucune bibliothèque externe requise

---

## Compilation et exécution

```bash
# Depuis la racine du projet
javac -d out -sourcepath src src/Test.java

# Lancement (ouvre une fenêtre AWT)
java -cp out Test
```

Sur Java ≥ 9 avec restriction des modules, ajouter :

```bash
--add-opens java.desktop/java.awt=ALL-UNNAMED
```

Pour choisir un test particulier, éditer la méthode `main` dans `Test.java` et décommenter l'appel `testN()` souhaité avant de recompiler.

---

## Exemples de sortie

Tous les exemples ci-dessous ont été produits avec des polices **SansSerif** et la citation de Blaise Pascal comme corpus d'entrée (aucun jeu de données externe n'est nécessaire — le texte est intégré dans `Test.java`).

**Console (test1)**
```
Glyph(g)[w=12.0, a=37.125, d=-14.734375, sc=0.0]
```
*(les valeurs exactes peuvent varier selon la JVM et la plateforme)*

**Console (test3 – espaces)**
```
Space[w=2.0, a=0.0, d=0.0, sc=0.0]
Space[w=4.0, a=0.0, d=0.0, sc=0.0]
Space[w=35.0, a=0.0, d=0.0, sc=1.0]
```

**Console (test7b – ligne justifiée)**
```
Hbox[w=418.359375, a=28.640625, d=8.421875, sc=2.8]{
  Space(T)[w=22.703125, a=28.640625, d=8.421875, sc=0.0],
  Space[w=2.0, a=0.0, d=0.0, sc=0.0],
  ...
}
```

**Sortie graphique (test8a)** — une fenêtre de 450 px de large affiche la citation Pascal sur quatre lignes, justifiée à la largeur de la fenêtre.

**Sortie graphique (test8b)** — une fenêtre de 500 px affiche la même citation avec une lettrine de 120 pt, suivie du texte en 30 pt.

---

## Licence

MIT — voir [`LICENSE`](LICENSE).
