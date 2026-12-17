package irvine.oeis.a038;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A038045 Shifts left under transform T where Ta is phi DCONV a.
 * @author Sean A. Irvine
 */
public class A038045 extends CachedSequence {

  /** Construct the sequence. */
  public A038045() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (final Z dd : Jaguar.factor(n - 1).divisors()) {
      final int d = dd.intValue();
      sum = sum.add(a(d).multiply(Functions.PHI.l((n - 1) / d)));
    }
    return sum;

  }
}
