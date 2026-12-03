package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts compositions with a bounded difference between the largest and smallest parts.
 * @author Gregory Morse
 */
public class CompositionSpanSequence extends Sequence1 {

  private static final class Minimum {
    private final List<Z> mInclusive = new ArrayList<>();
    private final List<Z> mExclusive = new ArrayList<>();

    private Minimum() {
      mInclusive.add(Z.ONE);
      mExclusive.add(Z.ONE);
    }

    private Z append(final int n, final int low, final int high) {
      Z inclusive = Z.ZERO;
      Z exclusive = Z.ZERO;
      for (int j = low; j <= Math.min(high, n); ++j) {
        inclusive = inclusive.add(mInclusive.get(n - j));
        if (j > low) {
          exclusive = exclusive.add(mExclusive.get(n - j));
        }
      }
      mInclusive.add(inclusive);
      mExclusive.add(exclusive);
      return inclusive.subtract(exclusive);
    }
  }

  private final int mWidth;
  private final boolean mComplement;
  private final List<Minimum> mMinima = new ArrayList<>();
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param width maximum allowed difference
   * @param complement count compositions outside, instead of inside, this bound
   */
  public CompositionSpanSequence(final int width, final boolean complement) {
    mWidth = width;
    mComplement = complement;
  }

  @Override
  public Z next() {
    ++mN;
    final Minimum next = new Minimum();
    while (next.mInclusive.size() < mN) {
      next.mInclusive.add(Z.ZERO);
      next.mExclusive.add(Z.ZERO);
    }
    mMinima.add(next);
    Z total = Z.ZERO;
    for (int low = 1; low <= mN; ++low) {
      // Subtract those which omit the least part, so each composition has
      // exactly one entry in this sum.
      total = total.add(mMinima.get(low - 1).append(mN, low, low + mWidth));
    }
    return mComplement ? Z.ONE.shiftLeft(mN - 1).subtract(total) : total;
  }
}
