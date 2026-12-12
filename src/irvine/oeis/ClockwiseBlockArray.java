package irvine.oeis;

/**
 * Counts arrays constrained by strict increases around the edges of 2 by 2 blocks.
 * @author Gregory Morse
 */
public class ClockwiseBlockArray extends BlockProfileArray {

  private enum Local {
    ANY, NONSINGULAR, LE, EQUAL, DIFFERENT, UNEQUAL_EDGES
  }

  /** Conditions on the block counts. */
  public enum Rule {
    /** Equal clockwise counts horizontally and unequal reverse counts vertically. */
    HORIZONTAL_EQUAL(Comparison.SAME, Comparison.REVERSE_DIFFERENT),
    /** Match the clockwise count to the reverse count on the left and above. */
    CROSS_EQUAL(Comparison.CROSS_SAME, Comparison.CROSS_SAME),
    /** Clockwise counts increase weakly and reverse counts decrease weakly. */
    MONOTONE_BOTH(Comparison.BOTH_MONOTONE, Comparison.BOTH_MONOTONE),
    /** Equal clockwise counts horizontally and equal reverse counts vertically. */
    HORIZONTAL_VERTICAL_EQUAL(Comparison.SAME, Comparison.REVERSE_SAME),
    /** Do not match the clockwise count to either reverse count on the left or above. */
    CROSS_DIFFERENT(Comparison.CROSS_DIFFERENT, Comparison.CROSS_DIFFERENT),
    /** Unequal clockwise counts horizontally and unequal reverse counts vertically. */
    HORIZONTAL_VERTICAL_DIFFERENT(Comparison.DIFFERENT, Comparison.REVERSE_DIFFERENT),
    /** Clockwise counts increase weakly to the right and down. */
    MONOTONE(Comparison.INCREASING, Comparison.INCREASING),
    /** All blocks have one common clockwise count and nonzero determinants. */
    CONSTANT_NONSINGULAR(Local.NONSINGULAR, -2),
    /** Neighboring blocks have distinct clockwise counts. */
    NEIGHBOR_DIFFERENT(Comparison.DIFFERENT, Comparison.DIFFERENT),
    /** Every clockwise count is one. */
    ONE(Local.ANY, 1),
    /** Every clockwise count is two, with nonzero determinants. */
    TWO_NONSINGULAR(Local.NONSINGULAR, 2),
    /** All blocks have one common clockwise count. */
    CONSTANT(Local.ANY, -2),
    /** Every clockwise count is at most the reverse count. */
    AT_MOST_REVERSE(Local.LE, -1),
    /** Every clockwise count equals the reverse count. */
    BALANCED(Local.EQUAL, -1),
    /** Every clockwise count is one, with nonzero determinants. */
    ONE_NONSINGULAR(Local.NONSINGULAR, 1),
    /** Every clockwise count differs from the reverse count. */
    UNBALANCED(Local.DIFFERENT, -1),
    /** Every clockwise count is two. */
    TWO(Local.ANY, 2),
    /** Equal clockwise and reverse counts, and no equal adjacent entries. */
    BALANCED_UNEQUAL(Local.UNEQUAL_EDGES, -1);

    private final Local mLocal;
    private final int mClockwise;
    private final Comparison mHorizontal;
    private final Comparison mVertical;

    Rule(final Comparison horizontal, final Comparison vertical) {
      this(Local.ANY, -1, horizontal, vertical);
    }

    Rule(final Local local, final int clockwise) {
      this(local, clockwise, Comparison.NONE, Comparison.NONE);
    }

    Rule(final Local local, final int clockwise, final Comparison horizontal, final Comparison vertical) {
      mLocal = local;
      mClockwise = clockwise;
      mHorizontal = horizontal;
      mVertical = vertical;
    }
  }

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param alphabet number of nonnegative values
   * @param rule block conditions
   */
  public ClockwiseBlockArray(final int alphabet, final Rule rule) {
    // Local rules are invariant under a quarter turn. The other symmetric
    // cases use transposition alone or with complementation of the entries.
    super(alphabet, rule.mHorizontal, rule.mVertical, rule != Rule.HORIZONTAL_EQUAL,
      (a, b, c, d, required) -> signature(rule, a, b, c, d, required),
      rule.mClockwise == -2 ? new int[] {0, 1, 2, 3} : new int[] {rule.mClockwise});
  }

  private static int rise(final int a, final int b) {
    return a < b ? 1 : 0;
  }

  private static int signature(final Rule rule, final int a, final int b, final int c, final int d, final int required) {
    final int cw = rise(a, b) + rise(b, d) + rise(d, c) + rise(c, a);
    final int ccw = rise(a, c) + rise(c, d) + rise(d, b) + rise(b, a);
    if (required >= 0 && cw != required) {
      return -1;
    }
    final boolean allowed;
    switch (rule.mLocal) {
      case NONSINGULAR:
        allowed = a * d != b * c;
        break;
      case LE:
        allowed = cw <= ccw;
        break;
      case EQUAL:
        allowed = cw == ccw;
        break;
      case DIFFERENT:
        allowed = cw != ccw;
        break;
      case UNEQUAL_EDGES:
        allowed = cw == ccw && cw + ccw == 4;
        break;
      default:
        allowed = true;
        break;
    }
    return allowed ? cw | (ccw << 2) : -1;
  }
}
