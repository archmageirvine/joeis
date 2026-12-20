package irvine.oeis.a045;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A045648 Number of chiral n-ominoes in (n-1)-space, one cell labeled.
 * @author Sean A. Irvine
 */
public class A045648 extends CachedSequence {

  // After Alois P. Heinz

  /** Construct the sequence. */
  public A045648() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact() - 1;
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      Z s = Z.ZERO;
      for (final Z dd : Jaguar.factor(j).divisors()) {
        final int d = dd.intValue();
        s = s.add(a(d).multiply(d));
        if ((d & 3) == 2) {
          s = s.subtract(a(d / 2).multiply(d));
        }
      }
      sum = sum.add(s.multiply(a(n - j + 1)));
    }
    return sum.divide(n);
  }
}
