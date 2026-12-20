package irvine.oeis.a008;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A008555 Primitive parts of Pell numbers.
 * @author Sean A. Irvine
 */
public class A008555 extends CachedSequence {

  /** Construct the sequence. */
  public A008555() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    Z pell = Functions.PELL.z(n);
    for (final Z dd : Jaguar.factor(n).divisors()) {
      final int d = dd.intValue();
      if (d < n) {
        pell = pell.divide(a(d));
      }
    }
    return pell;
  }
}
