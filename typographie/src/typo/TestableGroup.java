package typo;

import java.awt.Graphics;

/**
 * A concrete {@link Group} stub used to validate the structural properties of
 * groups before graphical rendering is implemented.
 *
 * <p>{@code TestableGroup} provides a no-op {@link #doDraw} implementation so
 * that group topology and metric aggregation can be tested independently of any
 * AWT drawing infrastructure. It is not intended for production use.
 */
public class TestableGroup extends Group {

    /**
     * Adds a child box and updates aggregate metrics exactly as {@link Hbox}
     * would (horizontal stacking). Override in sub-tests if a different rule
     * is needed.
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
     * Does nothing and returns {@code true}.
     *
     * @param graph unused
     * @param x     unused
     * @param y     unused
     * @param w     unused
     * @return {@code true}
     */
    @Override
    public boolean doDraw(Graphics graph, double x, double y, double w) {
        return true;
    }
}
