package irvine.oeis.a038;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A038046 Shifts left under transform T where Ta is (identity) DCONV a.
 * @author Sean A. Irvine
 */
public class A038046 extends CachedSequence {

  /** Construct the sequence. */
  public A038046() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    for (int k = values().size() + 1; k < n; ++k) {
      a(k);
    }
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(n - 1).divisors()) {
      final int d = dd.intValue();
      sum = sum.add(a(d).multiply((n - 1) / d));
    }
    return sum;
  }
}
