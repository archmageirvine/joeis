package irvine.oeis;

import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;

/**
 * Representations by an increasing function and three squares subject to a predicate.
 * @author Gregory Morse
 */
public class RestrictedThreeSquares extends AbstractSequence {

  /** Restriction on the four indices. */
  @FunctionalInterface
  public interface Condition {
    /** Test the indices in the order of the summands. */
    boolean accept(long a, long b, long c, long d);
  }

  private final LongUnaryOperator mFirst;
  private final Condition mCondition;
  private int mN;
  private long[] mCounts = new long[0];

  /**
   * Construct the sequence.
   * @param offset first index
   * @param first strictly increasing first summand, starting at zero
   * @param condition restriction on the indices
   */
  protected RestrictedThreeSquares(final int offset, final LongUnaryOperator first, final Condition condition) {
    super(offset);
    mN = offset;
    mFirst = first;
    mCondition = condition;
  }

  @Override
  public Z next() {
    if (mN >= mCounts.length) {
      // Count a block at once. For fixed n the three square roots determine
      // the first index, so there are at most 46341^3 representations.
      mCounts = new long[Math.multiplyExact(mN + 1, 2)];
      for (long a = 0; ; ++a) {
        final long u = mFirst.applyAsLong(a);
        if (u >= mCounts.length) {
          break;
        }
        for (long b = 0; u + b * b < mCounts.length; ++b) {
          final long v = u + b * b;
          for (long c = 0; v + c * c < mCounts.length; ++c) {
            final long t = v + c * c;
            for (long d = 0; t + d * d < mCounts.length; ++d) {
              if (t + d * d >= mN && mCondition.accept(a, b, c, d)) {
                ++mCounts[(int) (t + d * d)];
              }
            }
          }
        }
      }
    }
    return Z.valueOf(mCounts[mN++]);
  }
}
