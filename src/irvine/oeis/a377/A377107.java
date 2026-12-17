package irvine.oeis.a377;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A377107 G.f.: Sum_{k&gt;=1} x^(7*k-1) * Product_{j=1..k-1} (1-x^(6*k+j-1))/(1-x^j).
 * @author Gregory Morse
 */
public class A377107 extends Sequence0 {

  private final int mM;
  private int mN = -1;
  private Z[] mCoeffs = new Z[0];

  /**
   * Construct the series.
   * @param m step size
   */
  protected A377107(final int m) {
    mM = m;
  }

  /** Construct the sequence. */
  public A377107() {
    this(7);
  }

  private void divide(final Z[] p, final int d, final int limit) {
    for (int i = d; i <= limit; ++i) {
      p[i] = p[i].add(p[i - d]);
    }
  }

  private void expand(final int n) {
    mCoeffs = new Z[n + 1];
    Arrays.fill(mCoeffs, Z.ZERO);
    final Z[] p = mCoeffs.clone();
    p[0] = Z.ONE;
    // Update the Gaussian binomial [m*k-2 choose k-1] by its ratio to the preceding one.
    for (int k = 1; k <= (n + 1) / mM; ++k) {
      final int shift = mM * k - 1;
      final int limit = n - shift;
      if (k > 1) {
        for (int d = shift - mM; d < shift; ++d) {
          for (int i = limit; i >= d; --i) {
            p[i] = p[i].subtract(p[i - d]);
          }
        }
        divide(p, k - 1, limit);
        for (int d = (mM - 1) * (k - 1); d < (mM - 1) * k; ++d) {
          divide(p, d, limit);
        }
      }
      for (int i = 0; i <= limit; ++i) {
        mCoeffs[shift + i] = mCoeffs[shift + i].add(p[i]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCoeffs.length) {
      expand(mN + mN / 2 + 1);
    }
    return mCoeffs[mN];
  }
}
