package irvine.oeis.transform;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;

/**
 * Arrange distinct parts from an arithmetic progression in a line or on an unoriented circle.
 * @author Gregory Morse
 */
public abstract class DistinctPartArrangements extends Sequence0 implements DirectSequence {

  private final int mFirst;
  private final int mStep;
  private final boolean mCircular;
  private int mN = -1;
  private Z[] mCounts = {Z.ONE};

  /**
   * Construct the sequence.
   * @param first least part
   * @param step difference between consecutive allowed parts
   * @param circular count up to rotations and reflections instead of linear orders
   */
  protected DistinctPartArrangements(final int first, final int step, final boolean circular) {
    mFirst = first;
    mStep = step;
    mCircular = circular;
  }

  private void expand(final int limit) {
    final Z[] counts = new Z[limit + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    final Z[] p = new Z[limit / mStep + 1];
    Arrays.fill(p, Z.ZERO);
    p[0] = Z.ONE;
    Z factorial = Z.ONE;
    // Subtract the k smallest parts in order. The remaining increments,
    // in units of the step, form a partition into at most k parts.
    for (int k = 1, min = mFirst; min <= limit; min += mFirst + k * mStep, ++k) {
      factorial = factorial.multiply(k);
      final Z weight = mCircular ? (k < 3 ? Z.ONE : factorial.divide(2L * k)) : factorial;
      for (int j = 0, n = min; n <= limit; ++j, n += mStep) {
        if (j >= k) {
          p[j] = p[j].add(p[j - k]);
        }
        counts[n] = counts[n].add(p[j].multiply(weight));
      }
    }
    mCounts = counts;
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    if (index >= mCounts.length) {
      expand(Math.max(index, 2 * mCounts.length - 1));
    }
    return mCounts[index];
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
