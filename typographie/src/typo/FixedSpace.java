package typo;

/**
 * A fixed-width inter-character space that cannot be stretched.
 *
 * <p>{@code FixedSpace} extends {@link Space} with {@code stretchingCapacity = 0}.
 * It is typically used for the gap between two letters inside a word, where
 * the spacing must remain constant regardless of line justification.
 */
public class FixedSpace extends Space {

    /**
     * Constructs a {@code FixedSpace} of the given width.
     *
     * @param width the fixed width of the space in points
     */
    public FixedSpace(double width) {
        super(width, 0);
    }
}
