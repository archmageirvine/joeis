package irvine.oeis.a057;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A057280 Coefficient triangle of polynomials (rising powers) related to Fibonacci convolutions. Companion triangle to A057995.
 * @author Gregory Morse
 */
public class A057280 extends AbstractSequence {

  private final boolean mFirst;
  private final boolean mReverse;
  private Z[] mRow = new Z[0];
  private int mK = -1;

  A057280(final int offset, final boolean first, final boolean reverse) {
    super(offset);
    mFirst = first;
    mReverse = reverse;
  }

  /** Construct the sequence. */
  public A057280() {
    this(0, false, false);
  }

  private Z[] row(final int n) {
    // At either pole 1/r of 1/(1-x-x^2), r^2=r+1, the scaled
    // partial fractions give the coefficients of 1 and r in
    // n! Sum_h binomial(2n-h,n) (2+r)^h binomial(x+h,h).
    final Z[] res = new Z[n];
    Arrays.fill(res, Z.ZERO);
    Z a = Z.ONE;
    Z b = Z.ZERO;
    Z fac = Functions.FACTORIAL.z(n);
    for (int h = 1; h <= n; ++h) {
      final Z t = a.multiply2().add(b);
      b = a.add(b.multiply(3));
      a = t;
      fac = fac.divide(h);
      final Z weight = fac.multiply(Binomial.binomial(2L * n - h, n)).multiply(mFirst ? b : a);
      for (int k = 1; k <= h; ++k) {
        res[k - 1] = res[k - 1].add(weight.multiply(Functions.STIRLING1.z(h + 1, k + 1).abs()));
      }
    }
    // Synthetic division by x+1 or x+2. The constant term is not needed.
    for (int k = n - 2; k >= 0; --k) {
      res[k] = res[k].subtract(res[k + 1].multiply(mFirst ? 1 : 2));
    }
    return res;
  }

  @Override
  public Z next() {
    if (++mK >= mRow.length) {
      mRow = row(mRow.length + 1);
      mK = 0;
    }
    return mRow[mReverse ? mRow.length - 1 - mK : mK];
  }
}
