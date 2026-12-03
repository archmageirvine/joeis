package irvine.oeis.a122;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.a005.A005179;

/**
 * A122376 Number of prime factors (counted with multiplicity) of the smallest number with exactly n divisors.
 * @author Georg Fischer
 */
public class A122376 extends A005179 {

  @Override
  public Z a(final Z n) {
    Z total = Z.ZERO;
    for (final Z e : DivisorCountMinimum.compute(n, start()).exponents()) {
      total = total.add(e);
    }
    return total;
  }
}
