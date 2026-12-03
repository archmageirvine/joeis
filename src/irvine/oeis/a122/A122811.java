package irvine.oeis.a122;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.a038.A038547;

/**
 * A122811 Number of prime factors (counted with multiplicity) of the smallest odd number with exactly n divisors.
 * @author Georg Fischer
 */
public class A122811 extends A038547 {

  @Override
  public Z a(final Z n) {
    Z total = Z.ZERO;
    for (final Z e : DivisorCountMinimum.compute(n, start()).exponents()) {
      total = total.add(e);
    }
    return total;
  }
}
