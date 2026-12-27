package irvine.oeis.a000;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A000544 One-half of the number of permutations p of [n] having exactly two runs of adjacent entries differing by 1.
 * @author Sean A. Irvine
 */
public class A000544 extends AbstractSequence {

  /** Construct the sequence. */
  public A000544() {
    super(4);
  }

  private int mN = 1;
  private int mLimit = 0;
  private Z[] mCounts;

  private void compute(final int n) {
    mCounts = new Z[n + 1];
    final Z[] power = new Z[n + 1];
    Arrays.fill(mCounts, Z.ZERO);
    Arrays.fill(power, Z.ZERO);
    power[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      // Multiply by x*(1-x)/(1+x), then accumulate k*k!*(k-1-x+x^2) times this power.
      for (int j = n; j >= k; --j) {
        power[j] = j == k ? power[j - 1] : power[j - 1].subtract(power[j - 2]);
      }
      power[k - 1] = Z.ZERO;
      final Z scale = Functions.FACTORIAL.z(k).multiply(k);
      for (int j = k; j <= n; ++j) {
        power[j] = power[j].subtract(power[j - 1]);
        final Z t = power[j].multiply(k - 1).subtract(power[j - 1]);
        mCounts[j] = mCounts[j].add(scale.multiply(j > k ? t.add(power[j - 2]) : t));
      }
    }
    final int[] den = {1, -2, -1, 4, -1, -2, 1};
    for (int j = 1; j <= n; ++j) {
      for (int k = 1; k < den.length && k <= j; ++k) {
        mCounts[j] = mCounts[j].subtract(mCounts[j - k].multiply(den[k]));
      }
    }
  }

  @Override
  public Z next() {
    if (++mN > mLimit) {
      mLimit = 2 * mN;
      compute(mLimit);
    }
    return mCounts[mN];
  }
}
