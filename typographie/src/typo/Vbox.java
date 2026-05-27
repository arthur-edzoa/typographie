package typo;

import java.awt.Graphics;

/**
 * A vertical box: a top-to-bottom sequence of child {@link Box} instances
 * (typically {@link Hbox} lines) separated by a fixed interline skip.
 *
 * <p>Aggregate rules:
 * <ul>
 *   <li><b>width</b> – maximum width across children</li>
 *   <li><b>ascent</b> – ascent of the first child only (the top baseline)</li>
 *   <li><b>descent</b> – total height below the first baseline, i.e.
 *       the sum of all line heights plus interline skips, minus the first
 *       ascent</li>
 *   <li><b>stretchingCapacity</b> – maximum stretchingCapacity across children</li>
 * </ul>
 *
 * <p>Children are drawn top-to-bottom. The baseline of each child advances by
 * {@code child_ascent + previous_descent + lineSkip} from the previous one.
 */
public class Vbox extends Group {

    /** Fixed vertical spacing between consecutive baselines (in points). */
    private final double lineSkip;

    /**
     * Constructs a {@code Vbox} with the given interline skip.
     *
     * @param lineSkip vertical gap between consecutive baselines
     */
    public Vbox(double lineSkip) {
        this.lineSkip = lineSkip;
    }

    /**
     * Appends {@code box} as the next line of this vertical box and updates
     * the aggregate properties.
     *
     * @param box the child box (typically an {@link Hbox}) to append
     */
    @Override
    public void add(Box box) {
        list.add(box);
        width = Math.max(width, box.getWidth());
        stretchingCapacity = Math.max(stretchingCapacity, box.getStretchingCapacity());

        if (list.size() == 1) {
            // First child defines the top baseline
            ascent = box.getAscent();
            descent = box.getDescent();
        } else {
            descent += lineSkip + box.getAscent() + box.getDescent();
        }
    }

    /**
     * Draws all child lines top-to-bottom.
     *
     * <p>Each line is drawn at full width {@code w}; the baseline cursor
     * advances by {@code lineSkip + line.ascent + line.descent} after each line.
     *
     * @param graph the AWT graphics context
     * @param x     x-coordinate of the left edge
     * @param y     y-coordinate of the first baseline
     * @param w     target width passed to each child line
     * @return {@code true}
     */
    @Override
    public boolean doDraw(Graphics graph, double x, double y, double w) {
        double cursor = y;
        Box prev = null;
        for (Box b : list) {
            if (prev != null) {
                cursor += prev.getDescent() + lineSkip + b.getAscent();
            }
            b.draw(graph, x, cursor, w);
            prev = b;
        }
        return true;
    }

    /**
     * Returns a bracketed string such as {@code Vbox[w=…]{…}}.
     *
     * @return debug string
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
