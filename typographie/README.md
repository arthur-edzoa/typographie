# Typographie — A Java Typographic Layout Engine

> **Author:** [Arthur EDZOA] — [github.com/arthur-edzoa]  
> **Context:** Academic project (INF371 – TD05, 2025)

---

## Overview

This project builds a small but complete typographic layout engine from first principles, using Java's AWT for rendering. The central idea is that any printed text — a letter, a word, a line, a paragraph — can be modelled as a **Box**: a rectangle characterised by a width, an ascent (height above the baseline), a descent (depth below it), and a stretching capacity. Boxes compose recursively into trees, and the engine traverses those trees to measure and render justified text.

The design is a textbook application of **inheritance and polymorphism**: an abstract `Box` root defines the interface; leaf classes (`Glyph`, `Space` sub-classes) implement atomic elements; container classes (`Group` → `Hbox`, `Vbox`) aggregate children and implement layout algorithms. The result is a miniature TeX-style compositor, progressively assembled across eight questions.

---

## Key Concepts

| Concept | Class(es) | Complexity |
|---|---|---|
| Glyph metrics from AWT `TextLayout` | `Glyph` | O(1) per character |
| Fixed / proportional spacing | `FixedSpace`, `RelativeSpace` | O(1) |
| Horizontal justification (stretch surplus distribution) | `Hbox.doDraw` | O(n) per line |
| Vertical stacking with interline skip | `Vbox.doDraw` | O(n) per paragraph |
| `toString` factorisation via `super.toString()` | `Box` | O(depth) |

Justification in `Hbox` works in a single pass: the surplus width `(w − naturalWidth)` is distributed among stretchable children proportionally to their `stretchingCapacity`, mirroring the TeX glue model.

---

## Inheritance Hierarchy

```
Box (abstract)
├── Glyph
├── Space (abstract)
│   ├── FixedSpace
│   └── RelativeSpace
└── Group (abstract)
    ├── TestableGroup
    ├── Hbox
    └── Vbox
```

All classes live in the `typo` package, except `Page` and `Test` which sit in the default package.

---

## File Structure

```
typographie/
├── src/
│   ├── Page.java               # AWT Frame that renders a Box as a page
│   ├── Test.java               # All test methods (test1 … test8b)
│   └── typo/
│       ├── Box.java            # Abstract root: width, ascent, descent, stretchingCapacity
│       ├── Glyph.java          # Single character, measured via TextLayout
│       ├── Space.java          # Abstract spacing element
│       ├── FixedSpace.java     # Fixed-width, non-stretchable space
│       ├── RelativeSpace.java  # Font-proportional, stretchable space
│       ├── Group.java          # Abstract container with LinkedList<Box>
│       ├── TestableGroup.java  # Stub group for structural tests
│       ├── Hbox.java           # Horizontal (line) group with justification
│       └── Vbox.java           # Vertical (paragraph) group with interline skip
├── README.md
├── README.fr.md
└── LICENSE
```

---

## Requirements

- **Java 8+** (uses `java.awt`, `java.awt.font`, `java.awt.geom`)
- No external libraries required

---

## Compilation & Execution

```bash
# From the project root
javac -d out -sourcepath src src/Test.java

# Run (opens an AWT window)
java -cp out Test
```

If you are on a module-path Java (≥ 9) and AWT is restricted, add:

```bash
--add-opens java.desktop/java.awt=ALL-UNNAMED
```

To select a specific test, edit the `main` method in `Test.java` and uncomment the desired `testN()` call before compiling.

---

## Example Output

All examples below were produced using **SansSerif** fonts and the Pascal / Blaise Pascal quote as input corpus (no external dataset is required — all text is embedded in `Test.java`).

**Console (test1)**
```
Glyph(g)[w=12.0, a=37.125, d=-14.734375, sc=0.0]
```
*(exact values may vary by JVM / platform)*

**Console (test3 – spaces)**
```
Space[w=2.0, a=0.0, d=0.0, sc=0.0]
Space[w=4.0, a=0.0, d=0.0, sc=0.0]
Space[w=35.0, a=0.0, d=0.0, sc=1.0]
```

**Console (test7b – justified line)**
```
Hbox[w=418.359375, a=28.640625, d=8.421875, sc=2.8]{
  Space(T)[w=22.703125, a=28.640625, d=8.421875, sc=0.0],
  Space[w=2.0, a=0.0, d=0.0, sc=0.0],
  ...
}
```

**Graphical output (test8a)** — a 450 px-wide window renders the four-line Pascal quote with full justification.

**Graphical output (test8b)** — a 500 px-wide window renders the same quote with a 120 pt drop capital followed by the continuation of the text in 30 pt.

---

## License

MIT — see [`LICENSE`](LICENSE).
