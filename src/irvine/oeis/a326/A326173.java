package irvine.oeis.a326;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A326173 Number of maximal subsets of {1..n} whose sum is less than or equal to the sum of their complement.
 * @author Gregory Morse
 */
public class A326173 extends AbstractSequence {

  private final boolean mRequireLast;
  private final boolean mMinimal;
  private int mN;

  protected A326173(final int offset, final boolean requireLast, final boolean minimal) {
    super(offset);
    mRequireLast = requireLast;
    mMinimal = minimal;
    mN = offset - 1;
  }

  /** Construct the sequence. */
  public A326173() {
    this(0, false, true);
  }

  @Override
  public Z next() {
    // Complementation turns maximal sets of weight at most half
    // into minimal sets of weight at least half.
    if (++mN == 0) {
      return Z.ONE;
    }
    final int target = (mN * (mN + 1) + 3) / 4;
    final Z[] counts = new Z[target + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    Z total = Z.ZERO;
    for (int k = mN; k >= 1; --k) {
      // k is the smallest chosen element. Minimality means the
      // previous sum was below target before k was included.
      for (int j = Math.max(0, target - k); j < target; ++j) {
        total = total.add(counts[j]);
      }
      if (!mMinimal) {
        total = total.add(counts[target]);
      }
      for (int j = target; j >= 0; --j) {
        final int s = Math.min(target, j + k);
        counts[s] = counts[s].add(counts[j]);
      }
      if (mRequireLast && k == mN) {
        counts[0] = Z.ZERO;
      }
    }
    return total;
  }
}
