package irvine.oeis.a059;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A059819 Expansion of series related to Liouville's Last Theorem: g.f. Sum_{t&gt;0} (-1)^(t+1) *x^(t*(t+1)/2) / ( (1-x^t)^2 *Product_{i=1..t} (1-x^i) ).
 * @author Sean A. Irvine
 */
public class A059819 extends Sequence0 {

  private final int mM;

  protected A059819(final int m) {
    mM = m;
  }

  /** Construct the sequence. */
  public A059819() {
    this(2);
  }

  private int mN = -1;
  private Z[] mCounts = new Z[0];

  private void compute(final int n) {
    mCounts = new Z[n + 1];
    Arrays.fill(mCounts, Z.ZERO);
    final Z[] prod = new Z[n + 1];
    Arrays.fill(prod, Z.ZERO);
    prod[0] = Z.ONE;
    for (int k = 1; (long) k * (k + 1) / 2 <= n; ++k) {
      final int shift = k * (k + 1) / 2;
      for (int j = k; j <= n - shift; ++j) {
        prod[j] = prod[j].add(prod[j - k]);
      }
      // The k-th summand has m additional copies of 1/(1-x^k).
      final Z[] t = Arrays.copyOf(prod, n - shift + 1);
      for (int i = 0; i < mM; ++i) {
        for (int j = k; j < t.length; ++j) {
          t[j] = t[j].add(t[j - k]);
        }
      }
      for (int j = 0; j < t.length; ++j) {
        mCounts[shift + j] = mCounts[shift + j].signedAdd((k & 1) == 1, t[j]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      compute(2 * mN);
    }
    return mCounts[mN];
  }
}
