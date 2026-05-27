package typo;

import java.util.LinkedList;

/**
 * Abstract container that accumulates {@link Box} instances into an ordered list.
 *
 * <p>{@code Group} is the inductive node of the box hierarchy: it holds a
 * {@link LinkedList} of child boxes and aggregates their geometric properties.
 * Concrete sub-classes ({@link Hbox} and {@link Vbox}) decide whether children
 * are stacked horizontally or vertically, and override {@link #add} to update
 * the running totals accordingly.
 *
 * <p>The four aggregate properties follow these rules (specified per sub-class):
 * <ul>
 *   <li>For {@link Hbox}: width = Σ widths; ascent/descent = max over children;
 *       stretchingCapacity = Σ stretchingCapacities</li>
 *   <li>For {@link Vbox}: ascent = height of the topmost line; width = max over
 *       children; stretchingCapacity = max over children</li>
 * </ul>
 */
public abstract class Group extends Box {

    /** Ordered list of child boxes forming this group. */
    protected final LinkedList<Box> list = new LinkedList<>();

    /** Running aggregate of the ascent property. */
    protected double ascent;

    /** Running aggregate of the descent property. */
    protected double descent;

    /** Running aggregate of the width property. */
    protected double width;

    /** Running aggregate of the stretching capacity. */
    protected double stretchingCapacity;

    /**
     * Appends a child box to this group and updates the aggregate properties.
     * Sub-classes must override this method to apply the correct aggregation rule.
     *
     * @param box the child box to add
     */
    public abstract void add(Box box);

    /**
     * Returns the aggregate width of this group.
     *
     * @return width in points
     */
    @Override
    public double getWidth() {
        return width;
    }

    /**
     * Returns the aggregate ascent of this group.
     *
     * @return ascent in points
     */
    @Override
    public double getAscent() {
        return ascent;
    }

    /**
     * Returns the aggregate descent of this group.
     *
     * @return descent in points
     */
    @Override
    public double getDescent() {
        return descent;
    }

    /**
     * Returns the aggregate stretching capacity of this group.
     *
     * @return stretching capacity
     */
    @Override
    public double getStretchingCapacity() {
        return stretchingCapacity;
    }

    /**
     * Returns a multi-line string representation of the group, showing each
     * child box indented by two extra spaces per nesting level.
     *
     * <p>Example output for an {@link Hbox}:
     * <pre>
     * Hbox[w=0.0, a=0.0, d=0.0, sc=0.0]{
     *   Glyph(g)[w=12.0, a=37.125, d=-14.734375, sc=0.0],
     *   ...
     * }
     * </pre>
     *
     * @return indented debug string
     */
    @Override
    public String toString() {
        String s = getClass().getSimpleName() + super.toString() + "{\n";
        for (Box b : list) {
            s += "  " + b.toString().replace("\n", "\n  ") + ",\n";
        }
        s += "}";
        return s;
    }
}
