package typo;

import java.awt.Font;
import java.awt.FontRenderContext;
import java.awt.Graphics;
import java.awt.font.TextLayout;
import java.awt.geom.Rectangle2D;

/**
 * Represents a single typographic character (glyph) – the atomic leaf of the
 * box hierarchy.
 *
 * <p>A {@code Glyph} wraps one {@code char} rendered in a given {@link Font}.
 * Its geometric properties (width, ascent, descent) are derived from the font
 * metrics computed via {@link TextLayout}. Its stretching capacity is always 0:
 * a glyph is a fixed-width element that cannot be stretched.
 *
 * <p>When drawn, the glyph paints itself at the given baseline coordinates
 * using {@link Graphics#drawChars}.
 */
public class Glyph extends Box {

    /** Shared font-rendering context used to measure glyphs. */
    final private FontRenderContext frc
            = new FontRenderContext(null, false, false);

    /** The font in which this glyph is rendered. */
    final private Font font;

    /** The single character represented by this glyph. */
    final private char[] chars;

    /** Bounding rectangle computed from the font metrics. */
    final private Rectangle2D bounds;

    /**
     * Constructs a {@code Glyph} for the given character in the given font.
     *
     * <p>The bounding box is computed once at construction time via
     * {@link TextLayout#getBounds()}.
     *
     * @param font the {@link Font} used to render the character
     * @param c    the character to represent
     */
    public Glyph(Font font, char c) {
        this.font = font;
        this.chars = new char[]{c};
        TextLayout layout = new TextLayout("" + chars[0], font, frc);
        bounds = layout.getBounds();
    }

    /**
     * Returns the width of this glyph as measured by the font metrics.
     *
     * @return glyph width in points
     */
    @Override
    public double getWidth() {
        return bounds.getWidth();
    }

    /**
     * Returns the ascent of this glyph (distance from baseline to top).
     *
     * @return glyph ascent in points (positive value)
     */
    @Override
    public double getAscent() {
        return -bounds.getY();
    }

    /**
     * Returns the descent of this glyph (distance from baseline to bottom).
     *
     * @return glyph descent in points (positive value)
     */
    @Override
    public double getDescent() {
        return bounds.getHeight() + bounds.getY();
    }

    /**
     * Returns 0: glyphs have no stretching capacity.
     *
     * @return {@code 0.0}
     */
    @Override
    public double getStretchingCapacity() {
        return 0;
    }

    /**
     * Draws this glyph at baseline position ({@code x}, {@code y}).
     *
     * <p>The font is applied to the graphics context, and the character is
     * placed so that its top-left corner aligns with the bounding-box origin
     * via {@link Graphics#setFont} / {@link Graphics#drawChars}.
     *
     * @param graph the AWT graphics context
     * @param x     x-coordinate of the drawing origin
     * @param y     y-coordinate of the baseline
     * @param w     available width (ignored for a fixed glyph)
     * @return {@code true}
     */
    @Override
    public boolean doDraw(Graphics graph, double x, double y, double w) {
        graph.setFont(font);
        graph.drawChars(chars, 0, chars.length,
                (int) (x - bounds.getX()),
                (int) (y - bounds.getY() + getAscent()));
        return true;
    }

    /**
     * Returns a human-readable representation such as
     * {@code Glyph(g)[w=12.0, a=37.125, d=-14.734375, sc=0.0]}.
     *
     * @return debug string
     */
    @Override
    public String toString() {
        return "Glyph(" + chars[0] + ")" + super.toString();
    }
}
