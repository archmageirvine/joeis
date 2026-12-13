package irvine.oeis;

import irvine.math.z.Z;

/**
 * Counts zero-sum words on a symmetric integer alphabet with local restrictions.
 * @author Gregory Morse
 */
public class AdjacentZeroSumSequence extends AbstractSequence {

  /** Restrictions on successive letters of the word. */
  public enum Rule {
    /** A zero cannot follow another zero. */
    NO_ADJACENT_ZERO,
    /** Successive letters are distinct. */
    DISTINCT,
    /** An increase is at most one. */
    RISE_AT_MOST_ONE,
    /** Successive nonzero letters cannot have the same sign. */
    NO_SAME_NONZERO_SIGN,
    /** Successive letters have different residues modulo three. */
    DIFFERENT_RESIDUES,
    /** A unit increase or an isolated strict decrease. */
    SAWTOOTH,
    /** Alternate increases and decreases of magnitude at least two. */
    ALTERNATING
  }

  private final int mBound;
  private final int mDigits;
  private final int mStates;
  private final int[][] mTransitions;
  private int mN = 0;
  private Z[][] mCounts;

  /**
   * Construct the counts of nonempty words with sum zero.
   * @param bound magnitude of the largest allowed letter
   * @param rule local restriction
   */
  public AdjacentZeroSumSequence(final int bound, final Rule rule) {
    super(1);
    mBound = bound;
    mDigits = 2 * bound + 1;
    mStates = rule == Rule.SAWTOOTH || rule == Rule.ALTERNATING ? 3 : 1;
    mTransitions = new int[mDigits * mStates][mDigits];
    for (int x = -bound; x <= bound; ++x) {
      for (int s = 0; s < mStates; ++s) {
        for (int y = -bound; y <= bound; ++y) {
          final int direction = Integer.compare(y, x) + 1;
          mTransitions[mStates * (x + bound) + s][y + bound] = allowed(rule, x, y, s)
            ? mStates * (y + bound) + (mStates == 1 ? 0 : direction) : -1;
        }
      }
    }
  }

  private static boolean allowed(final Rule rule, final int x, final int y, final int previous) {
    switch (rule) {
      case NO_ADJACENT_ZERO:
        return x != 0 || y != 0;
      case DISTINCT:
        return x != y;
      case RISE_AT_MOST_ONE:
        return y <= x + 1;
      case NO_SAME_NONZERO_SIGN:
        return x == 0 || y == 0 || Integer.signum(x) != Integer.signum(y);
      case DIFFERENT_RESIDUES:
        return (y - x) % 3 != 0;
      case SAWTOOTH:
        return y == x + 1 || y < x && previous != 0;
      case ALTERNATING:
        return y >= x + 2 && previous != 2 || y <= x - 2 && previous != 0;
      default:
        throw new UnsupportedOperationException();
    }
  }

  @Override
  public Z next() {
    final int shift = ++mN * mBound;
    final Z[][] next = new Z[mTransitions.length][2 * shift + 1];
    if (mCounts == null) {
      for (int d = 0; d < mDigits; ++d) {
        next[mStates * d + (mStates == 1 ? 0 : 1)][d] = Z.ONE;
      }
    } else {
      for (int k = 0; k < mTransitions.length; ++k) {
        final Z[] counts = mCounts[k];
        for (int d = 0; d < mDigits; ++d) {
          final int state = mTransitions[k][d];
          if (state >= 0) {
            final Z[] target = next[state];
            // Shifted sum grows by the index of the new alphabet letter.
            for (int j = 0; j < counts.length; ++j) {
              if (counts[j] != null) {
                target[j + d] = target[j + d] == null ? counts[j] : target[j + d].add(counts[j]);
              }
            }
          }
        }
      }
    }
    mCounts = next;
    Z total = Z.ZERO;
    for (final Z[] row : next) {
      if (row[shift] != null) {
        total = total.add(row[shift]);
      }
    }
    return total;
  }
}
