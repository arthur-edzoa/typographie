import typo.Box;

import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * AWT window that renders a single {@link Box} (typically a {@link typo.Vbox})
 * as a typographic page.
 *
 * <p>The box is drawn starting at a fixed left margin and a top margin equal to
 * its ascent. The window closes on the standard OS close-button event.
 *
 * <p>This class is the graphical entry point used by the test methods in
 * {@link Test} to visualise the output of the typographic layout engine.
 */
public class Page extends Frame {

    /** The root box to render inside this page. */
    private final Box box;

    /** Horizontal margin between the window border and the box content. */
    private static final int MARGIN = 10;

    /**
     * Creates a window of the given width and height and immediately makes it
     * visible.
     *
     * @param box    the root typographic box to render
     * @param width  window width in pixels
     * @param height window height in pixels
     */
    public Page(Box box, int width, int height) {
        super("Typographie");
        this.box = box;
        setSize(width, height);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    /**
     * Paints the box into the window, stretched to the full inner width of the
     * frame (minus margins).
     *
     * @param g the AWT graphics context provided by the windowing system
     */
    @Override
    public void paint(Graphics g) {
        double innerWidth = getWidth() - 2 * MARGIN;
        double y = getInsets().top + MARGIN + box.getAscent();
        box.draw(g, MARGIN, y, innerWidth);
    }
}
