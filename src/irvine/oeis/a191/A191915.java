package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A191915 Semiprimes p*q with p &lt; q such that the concatenation p||q is again a product of two distinct primes.
 * @author Gregory Morse
 */
public class A191915 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    final Z t = new Z(p.toString() + q);
    return x < y && !t.isSquare() && Predicates.SEMIPRIME.is(t);
  }
}
