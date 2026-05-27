package typo;

import java.awt.Graphics;

/**
 * A horizontal box: a left-to-right sequence of child {@link Box} instances
 * that share a common baseline.
 *
 * <p>Aggregate rules:
 * <ul>
 *   <li><b>width</b> – sum of all children's widths</li>
 *   <li><b>ascent</b> – maximum ascent across children</li>
 *   <li><b>descent</b> – maximum descent across children</li>
 *   <li><b>stretchingCapacity</b> – sum of all children's stretching capacities</li>
 * </ul>
 *
 * <p>When {@link #doDraw} is called with a target width {@code w}, any surplus
 * space {@code (w - this.width)} is distributed proportionally among stretchable
 * children (those with {@code stretchingCapacity > 0}). Each such child receives
 * an extra share equal to:
 * <pre>
 *   extra = surplus * child.getStretchingCapacity() / totalStretchingCapacity
 * </pre>
 */
public class Hbox extends Group {

    /**
     * Appends {@code box} to the right end of this horizontal box and updates
     * the four aggregate properties.
     *
     * @param box the child box to append
     */
    @Override
    public void add(Box box) {
        list.add(box);
        width += box.getWidth();
        ascent = Math.max(ascent, box.getAscent());
        descent = Math.max(descent, box.getDescent());
        stretchingCapacity += box.getStretchingCapacity();
    }

    /**
     * Draws all children left-to-right at the shared baseline {@code y}.
     *
     * <p>If {@code w > this.width} and the total stretching capacity is
     * non-zero, the surplus is distributed proportionally among stretchable
     * children. Children with {@code stretchingCapacity == 0} receive exactly
     * their natural width.
     *
     * @param graph the AWT graphics context
     * @param x     x-coordinate of the leftmost child
     * @param y     y-coordinate of the shared baseline
     * @param w     target width; may exceed the natural width of the hbox
     * @return {@code true}
     */
    @Override
    public boolean doDraw(Graphics graph, double x, double y, double w) {
        double surplus = w - this.width;
        double cursor = x;
        for (Box b : list) {
            double bw = b.getWidth();
            if (surplus > 0 && stretchingCapacity > 0) {
                bw += surplus * b.getStretchingCapacity() / stretchingCapacity;
            }
            b.draw(graph, cursor, y, bw);
            cursor += bw;
        }
        return true;
    }

    /**
     * Returns a bracketed string such as {@code Hbox[w=…]{…}}.
     *
     * @return debug string
     */
    @Override
    public String toString() {
        return super.toString();
    }
}
