package irvine.oeis.a102;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A102712 Sum of largest parts of all compositions of n.
 * @author Gregory Morse
 */
public class A102712 extends AbstractSequence {

  private final boolean mDistinct;
  private Z[] mSums = {Z.ZERO};
  private int mN;

  protected A102712(final int offset, final boolean distinct) {
    super(offset);
    mN = offset - 1;
    mDistinct = distinct;
  }

  /** Construct the sequence. */
  public A102712() {
    this(1, false);
  }

  protected long weight(final int k) {
    return k;
  }

  private void extend() {
    final int size = 2 * mSums.length;
    mSums = new Z[size];
    Arrays.fill(mSums, Z.ZERO);
    final Z[] counts = new Z[size];
    counts[0] = Z.ONE;
    // For the maximum, sum differences of weights over all attained thresholds.
    // Compositions with parts < k have g.f. (1-x)/(1-2x+x^k).
    // For distinct parts, count compositions avoiding k instead (extra -x^(k+1) in denominator).
    final Z[] totals = new Z[size];
    for (int n = 1; n < size; ++n) {
      totals[n] = Z.ONE.shiftLeft(n - 1);
    }
    for (int k = 1; k < size; ++k) {
      final long delta = weight(k) - (mDistinct || k == 1 ? 0 : weight(k - 1));
      for (int n = k; n < size; ++n) {
        counts[n] = (n == 1 ? Z.ONE : counts[n - 1].multiply2()).subtract(counts[n - k]);
        if (mDistinct && n > k) {
          counts[n] = counts[n].add(counts[n - k - 1]);
        }
        mSums[n] = mSums[n].add(totals[n].subtract(counts[n]).multiply(delta));
      }
      counts[k] = totals[k];
    }
  }

  @Override
  public Z next() {
    if (++mN == mSums.length) {
      extend();
    }
    return mSums[mN];
  }
}
