package irvine.oeis.a110;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A110537 Symmetric number square associated to ceiling(k^n/n^k), read by antidiagonals.
 * @author Gregory Morse
 */
public class A110537 extends Sequence1 {

  private final List<Z[]> mVectors = new ArrayList<>();
  private int mN;
  private int mK;

  private Z[] vector(final int n) {
    final Z[] row = new Z[n];
    final Z base = Z.valueOf(n);
    Z den = Z.ONE;
    for (int j = 1; j <= n; ++j) {
      den = den.multiply(base);
      row[j - 1] = Z.valueOf(j).pow(n).subtract(1).divide(den).add(1);
    }
    return row;
  }

  @Override
  public Z next() {
    if (mK == mN) {
      mVectors.add(vector(++mN));
      mK = 0;
    }
    final Z[] a = mVectors.get(mK);
    final Z[] b = mVectors.get(mN - 1 - mK++);
    Z sum = Z.ZERO;
    for (int j = 0; j < Math.min(a.length, b.length); ++j) {
      sum = sum.add(a[j].multiply(b[j]));
    }
    return sum;
  }
}
