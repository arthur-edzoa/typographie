package typo;

import java.awt.Graphics;

/**
 * Abstract base class for horizontal spacing elements.
 *
 * <p>A {@code Space} sits between glyphs and contributes a horizontal gap
 * without any visible ink. It has a {@code width} and a {@code stretchingCapacity}
 * (both {@code double}); its ascent and descent are always 0.
 *
 * <p>Two concrete sub-classes specialise this class:
 * <ul>
 *   <li>{@link FixedSpace} – a space whose width is absolutely fixed
 *       ({@code stretchingCapacity = 0})</li>
 *   <li>{@link RelativeSpace} – a space proportional to a font size that
 *       can be stretched ({@code stretchingCapacity = 1})</li>
 * </ul>
 */
public abstract class Space extends Box {

    /** Horizontal width of the space in points. */
    private final double width;

    /** Coefficient expressing how much this space can be stretched. */
    private final double stretchingCapacity;

    /**
     * Constructs a {@code Space} with the given fixed width and stretching
     * capacity.
     *
     * @param width              width in points
     * @param stretchingCapacity stretching coefficient (0 for fixed spaces)
     */
    public Space(double width, double stretchingCapacity) {
        this.width = width;
        this.stretchingCapacity = stretchingCapacity;
    }

    /**
     * Returns the width of this space.
     *
     * @return width in points
     */
    @Override
    public double getWidth() {
        return width;
    }

    /**
     * Returns 0: spaces have no ascent.
     *
     * @return {@code 0.0}
     */
    @Override
    public double getAscent() {
        return 0;
    }

    /**
     * Returns 0: spaces have no descent.
     *
     * @return {@code 0.0}
     */
    @Override
    public double getDescent() {
        return 0;
    }

    /**
     * Returns the stretching capacity of this space.
     *
     * @return stretching coefficient
     */
    @Override
    public double getStretchingCapacity() {
        return stretchingCapacity;
    }

    /**
     * Draws nothing: a space is invisible.
     *
     * @param graph the AWT graphics context (unused)
     * @param x     x-coordinate (unused)
     * @param y     y-coordinate (unused)
     * @param w     available width (unused)
     * @return {@code true}
     */
    @Override
    public boolean doDraw(Graphics graph, double x, double y, double w) {
        return true;
    }

    /**
     * Returns a bracketed representation such as
     * {@code Space[w=2.0, a=0.0, d=0.0, sc=0.0]}.
     *
     * @return debug string
     */
    @Override
    public String toString() {
        return "Space" + super.toString();
    }
}
