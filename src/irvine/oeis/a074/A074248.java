package irvine.oeis.a074;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A074248 Triangle of coefficients, read by rows of (2n+1) terms, where the n-th row forms a polynomial in x, P(n,x), of degree 2n and satisfies: P(n,x) = [Sum_{k=1..n} 1/(k + x + x^2)]*[Product_{k=1..n} (k + x + x^2)].
 * @author Sean A. Irvine
 */
public class A074248 extends Sequence1 {

  private final A074246 mSeq = new A074246();
  private Z[] mRow = new Z[0];
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK >= 2 * mRow.length - 1) {
      mRow = new Z[mRow.length + 1];
      for (int j = 0; j < mRow.length; ++j) {
        mRow[j] = mSeq.next();
      }
      mK = 0;
    }
    // Substitute x + x^2 in the corresponding row of A074246.
    Z sum = Z.ZERO;
    for (int j = (mK + 1) / 2; j <= mK && j < mRow.length; ++j) {
      sum = sum.add(mRow[j].multiply(Binomial.binomial(j, mK - j)));
    }
    return sum;
  }
}
