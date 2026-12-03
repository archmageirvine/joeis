package irvine.oeis.a122;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.a038.A038547;

/**
 * A122810 Number of distinct prime factors of the smallest odd number with exactly n divisors.
 * @author Georg Fischer
 */
public class A122810 extends A038547 {

  @Override
  public Z a(final Z n) {
    return Z.valueOf(DivisorCountMinimum.compute(n, start()).exponents().length);
  }
}
