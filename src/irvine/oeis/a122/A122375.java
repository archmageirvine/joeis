package irvine.oeis.a122;

import irvine.factor.util.DivisorCountMinimum;
import irvine.math.z.Z;
import irvine.oeis.a005.A005179;

/**
 * A122375 Number of distinct prime factors of the smallest number with exactly n divisors.
 * @author Georg Fischer
 */
public class A122375 extends A005179 {

  @Override
  public Z a(final Z n) {
    return Z.valueOf(DivisorCountMinimum.compute(n, start()).exponents().length);
  }
}
