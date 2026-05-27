import typo.*;

import java.awt.Font;

/**
 * Driver class containing all incremental test methods for the typographic
 * layout engine.
 *
 * <p>Each static {@code testN} method exercises one milestone of the project,
 * from bare glyph metrics (test1) up to full justified paragraphs with drop
 * capitals (test8b). Tests print box representations to standard output and
 * optionally open an AWT {@link Page} window.
 *
 * <p>Invoke from {@code main} by uncommenting or calling the desired test.
 */
public class Test {

    // -------------------------------------------------------------------------
    // test1 – Glyph construction and toString
    // -------------------------------------------------------------------------

    /**
     * Verifies that a {@link Glyph} prints its four properties correctly.
     * Expected output: {@code Glyph(g)[w=12.0, a=37.125, d=-14.734375, sc=0.0]}
     * (values may vary slightly by platform).
     */
    static void test1() {
        Font f = new Font("SansSerif", Font.PLAIN, 70);
        Glyph g = new Glyph(f, 'g');
        System.out.println(g);
    }

    // -------------------------------------------------------------------------
    // test2 – Glyph rendered in a Page window
    // -------------------------------------------------------------------------

    /**
     * Renders a single {@link Glyph} inside a 150×250 {@link Page} window.
     */
    static void test2() {
        Font f = new Font("SansSerif", Font.PLAIN, 70);
        Glyph g = new Glyph(f, 'g');
        System.out.println(g);
        new Page(g, 150, 250);
    }

    // -------------------------------------------------------------------------
    // test3 – Space, FixedSpace, RelativeSpace
    // -------------------------------------------------------------------------

    /**
     * Constructs and prints one {@link Space}, one {@link FixedSpace}, and one
     * {@link RelativeSpace}. Expected:
     * <pre>
     * Space[w=2.0, a=0.0, d=0.0, sc=0.0]
     * Space[w=4.0, a=0.0, d=0.0, sc=0.0]
     * Space[w=35.0, a=0.0, d=0.0, sc=1.0]
     * </pre>
     */
    static void test3() {
        Font f = new Font("SansSerif", Font.PLAIN, 70);
        Space s1 = new FixedSpace(2.0);
        Space s2 = new FixedSpace(4.0);
        Space s3 = new RelativeSpace(1, f);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }

    // -------------------------------------------------------------------------
    // test4 – toString factorisation via Box.toString
    // -------------------------------------------------------------------------

    /**
     * Verifies that all sub-classes share the same bracketed {@code toString}
     * suffix format inherited from {@link Box}.
     */
    static void test4() {
        Font f = new Font("SansSerif", Font.PLAIN, 70);
        Glyph g = new Glyph(f, 'g');
        System.out.println(g);
    }

    // -------------------------------------------------------------------------
    // test5 – TestableGroup construction
    // -------------------------------------------------------------------------

    /**
     * Builds a {@link TestableGroup} containing one Space, one FixedSpace, and
     * one RelativeSpace, and prints the result. Expected output:
     * <pre>
     * [w=0.0, a=0.0, d=0.0, sc=0.0]{
     *   Space[w=2.0, a=0.0, d=0.0, sc=0.0],
     *   Space[w=4.0, a=0.0, d=0.0, sc=0.0],
     *   Space[w=35.0, a=0.0, d=0.0, sc=1.0],
     * }
     * </pre>
     */
    static void test5() {
        Font f = new Font("SansSerif", Font.PLAIN, 70);
        TestableGroup g = new TestableGroup();
        g.add(new FixedSpace(2.0));
        g.add(new FixedSpace(4.0));
        g.add(new RelativeSpace(1, f));
        System.out.println(g);
    }

    // -------------------------------------------------------------------------
    // test6 – Hbox: single justified line
    // -------------------------------------------------------------------------

    /**
     * Constructs a simple {@link Hbox} with two glyphs and a space, then
     * prints it and opens a 500×150 window.
     */
    static void test7a() {
        Hbox h = new Hbox();
        System.out.println(h);
        Font f = new Font("SansSerif", Font.PLAIN, 40);
        h.add(new Glyph(f, 'x'));
        System.out.println(h);
        h.add(new Space(7, 3));
        System.out.println(h);
    }

    // -------------------------------------------------------------------------
    // test7b – lineFromString helper: justified line from a text string
    // -------------------------------------------------------------------------

    /**
     * Builds an {@link Hbox} line from a string using {@link #lineFromString},
     * opens a 500×130 window displaying "Typographie sans peine" justified.
     */
    static void test7b() {
        Font f = new Font("SansSerif", Font.PLAIN, 40);
        Box t = lineFromString(f, "Typographie sans peine");
        System.out.println(t);
        new Page(t, 500, 130);
    }

    /**
     * Constructs a justified {@link Hbox} from a string.
     *
     * <p>Each non-space character becomes a {@link Glyph}; each space character
     * becomes a {@link RelativeSpace}. Adjacent glyphs within a word are
     * separated by a {@link FixedSpace} of 0.5 points. A trailing
     * {@link FixedSpace} is appended after the last word.
     *
     * @param f the font to use for glyph metrics
     * @param s the input string
     * @return an {@link Hbox} representing the line
     */
    static Hbox lineFromString(Font f, String s) {
        Hbox line = new Hbox();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') {
                line.add(new RelativeSpace(0.5, f));
            } else {
                line.add(new Glyph(f, c));
                if (i < s.length() - 1 && s.charAt(i + 1) != ' ')
                    line.add(new FixedSpace(2));
            }
        }
        return line;
    }

    // -------------------------------------------------------------------------
    // test7c – arithmetic edge case
    // -------------------------------------------------------------------------

    /**
     * Tests {@link #lineFromString} with a string that may trigger
     * floating-point edge cases.
     */
    static void test7c() {
        Font f = new Font("SansSerif", Font.PLAIN, 40);
        Box t = lineFromString(f, "Test");
        System.out.println(t);
        new Page(t, 400, 100);
    }

    // -------------------------------------------------------------------------
    // test8a – Vbox: multi-line paragraph
    // -------------------------------------------------------------------------

    /**
     * Builds a {@link Vbox} from a multi-line string using {@link #fromString}
     * and opens a 450×450 window rendering the Pascal quote as a paragraph.
     */
    static void test8a() {
        Font f = new Font("SansSerif", Font.PLAIN, 40);
        Box t = fromString(f,
                "L'homme n'est qu'un\n" +
                "roseau, le plus faible\n" +
                "de la nature ; mais\n" +
                "c'est un roseau pensant.");
        new Page(t, 450);
    }

    /**
     * Builds a {@link Vbox} from a multi-line string, splitting on {@code \n}.
     *
     * <p>Each line is turned into an {@link Hbox} via {@link #lineFromString}.
     * An infinite filler {@link FixedSpace} ({@code Double.POSITIVE_INFINITY})
     * is appended after the last line to prevent the last line from being
     * stretched to full width.
     *
     * @param f    the font to use
     * @param text the multi-line input string
     * @return a {@link Vbox} representing the paragraph
     */
    static Box fromString(Font f, String text) {
        Vbox vbox = new Vbox(5);
        String[] lines = text.split("\n");
        final Box hfill = new FixedSpace(Double.POSITIVE_INFINITY);
        for (int i = 0; i <= lines.length - 1; i++) {
            Hbox line = lineFromString(f, lines[i]);
            if (i == lines.length - 1)
                line.add(hfill);
            vbox.add(line);
        }
        return vbox;
    }

    // -------------------------------------------------------------------------
    // test8b – drop capital (lettrine)
    // -------------------------------------------------------------------------

    /**
     * Constructs a complex layout combining a large drop-capital letter with a
     * multi-line paragraph beside it, then opens a 500×500 window.
     *
     * <p>Expected output resembles a classical lettrine layout as seen in
     * printed books.
     */
    static void test8b() {
        Font f = new Font("SansSerif", Font.PLAIN, 30);
        Font lettrinef = new Font("SansSerif", Font.PLAIN, 120);
        Vbox t = new Vbox(5);
        Hbox h = new Hbox();
        h.add(new Glyph(lettrinef, 'L'));
        h.add(new Space(3, 1));
        Vbox l = new Vbox(5);
        l.add(lineFromString(f, "'homme n'est qu'un roseau, le"));
        l.add(lineFromString(f, "plus faible de la nature ; mais"));
        l.add(lineFromString(f, "c'est un roseau pensant. Il ne"));
        h.add(l);
        t.add(h);
        t.add(lineFromString(f, "faut pas que l'univers entier s'arme"));
        t.add(lineFromString(f, "pour l'écraser : une vapeur, une"));
        t.add(fromString(f, "goutte d'eau, suffit pour le tuer."));
        new Page(t, 500);
    }

    // -------------------------------------------------------------------------
    // main
    // -------------------------------------------------------------------------

    /**
     * Entry point. Uncomment the desired test to run it.
     *
     * @param args command-line arguments (ignored)
     */
    public static void main(String[] args) {
        // test1();
        // test2();
        // test3();
        // test5();
        // test7a();
        // test7b();
        // test7c();
        // test8a();
        test8b();
    }
}
