package typo;

import java.awt.Font;
import java.awt.FontRenderContext;
import java.awt.font.TextLayout;

/**
 * A stretchable inter-word space whose natural width is proportional to the
 * size of a reference font.
 *
 * <p>The natural width is derived from the width of a space character ({@code ' '})
 * scaled by a coefficient {@code c}. The stretching capacity is fixed at 1,
 * meaning the space participates in line justification alongside other stretchable
 * elements.
 *
 * <p>Example: {@code new RelativeSpace(1.5, font)} creates a space 1.5× wider
 * than a standard space in the given font.
 */
public class RelativeSpace extends Space {

    /**
     * Constructs a {@code RelativeSpace} with width {@code c * spaceWidth(font)}.
     *
     * @param c    scaling coefficient applied to the reference space width
     * @param font the font used to measure the reference space character
     */
    public RelativeSpace(double c, Font font) {
        super(c * spaceWidth(font), 1);
    }

    /**
     * Measures the width of a single space character in the given font.
     *
     * @param font the font to measure
     * @return width of {@code ' '} in points
     */
    private static double spaceWidth(Font font) {
        FontRenderContext frc = new FontRenderContext(null, false, false);
        TextLayout layout = new TextLayout(" ", font, frc);
        return layout.getBounds().getWidth();
    }
}
