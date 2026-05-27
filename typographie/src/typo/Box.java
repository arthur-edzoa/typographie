package typo;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Abstract base class for all typographic elements in the layout system.
 *
 * <p>A Box is characterised by four geometric properties:
 * <ul>
 *   <li>{@code width}  – horizontal extent of the box (in points)</li>
 *   <li>{@code ascent} – height above the baseline (in points)</li>
 *   <li>{@code descent} – depth below the baseline (in points)</li>
 *   <li>{@code stretchingCapacity} – coefficient expressing how much the box
 *       may be horizontally stretched; 0 for fixed-width boxes</li>
 * </ul>
 * All values are {@code double}.
 *
 * <p>Concrete sub-classes implement {@link #doDraw} to paint themselves and
 * {@link #toString} to produce a bracketed debug representation.
 */
public abstract class Box {

    // vide pour l'instant

    /**
     * Draws a red debug rectangle around the box, then delegates to
     * {@link #doDraw(Graphics, double, double, double)}.
     *
     * @param graph the AWT graphics context
     * @param x     x-coordinate of the top-left corner
     * @param y     y-coordinate of the baseline
     * @param w     target width into which the box must fit
     * @return {@code true} if drawing succeeded (always, for non-DEBUG mode)
     */
    public final boolean draw(Graphics graph, double x, double y, double w) {
        final static boolean DEBUG = false;
        if (DEBUG) {
            graph.setColor(Color.red);
            graph.drawRect((int) x, (int) y, (int) w, (int) (getAscent() + getDescent()));
            graph.setColor(Color.black);
        }
        return doDraw(graph, x, y, w);
    }

    /**
     * Returns the width of the box in points.
     *
     * @return box width
     */
    public abstract double getWidth();

    /**
     * Returns the ascent of the box (height above the baseline) in points.
     *
     * @return box ascent
     */
    public abstract double getAscent();

    /**
     * Returns the descent of the box (depth below the baseline) in points.
     *
     * @return box descent
     */
    public abstract double getDescent();

    /**
     * Returns the stretching capacity of the box.
     * A value of 0 means the box is fixed-width.
     *
     * @return stretching capacity coefficient
     */
    public abstract double getStretchingCapacity();

    /**
     * Performs the actual drawing of the box at position ({@code x}, {@code y})
     * within a horizontal space of {@code w} points.
     *
     * @param graph the AWT graphics context
     * @param x     x-coordinate of the drawing origin
     * @param y     y-coordinate of the baseline
     * @param w     available horizontal width
     * @return {@code true} if drawing completed without issues
     */
    public abstract boolean doDraw(Graphics graph, double x, double y, double w);

    /**
     * Returns a bracketed string representation of the box's four properties,
     * to be used as a suffix by sub-classes.
     *
     * @return formatted string {@code [w=…, a=…, d=…, sc=…]}
     */
    @Override
    public String toString() {
        return String.format("[w=%.1f, a=%.6f, d=%.6f, sc=%.1f]",
                getWidth(), getAscent(), getDescent(), getStretchingCapacity());
    }
}
