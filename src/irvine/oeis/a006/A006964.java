package irvine.oeis.a006;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006964 Number of directed rooted trees with n nodes.
 * @author Sean A. Irvine
 */
public class A006964 extends CachedSequence {

  /** Construct the sequence. */
  public A006964() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n < 2) {
      return Z.valueOf(n);
    }
    Z sum = Z.ZERO;
    for (int j = 1; j < n; ++j) {
      Z t = Z.ZERO;
      for (final Z d : Jaguar.factor(j).divisors()) {
        t = t.add(d.multiply(a(d.intValueExact())));
      }
      sum = sum.add(t.multiply(a(n - j)).multiply(3));
    }
    return sum.divide(n - 1);
  }
}
