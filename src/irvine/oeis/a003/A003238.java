package irvine.oeis.a003;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A003238 Number of rooted trees with n vertices in which vertices at the same level have the same degree.
 * @author Sean A. Irvine
 */
public class A003238 extends CachedSequence {

  /** Construct the sequence. */
  public A003238() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z s = Z.ZERO;
    for (final Z d : Jaguar.factor(n - 1).divisors()) {
      s = s.add(a(d.intValueExact()));
    }
    return s;
  }
}
