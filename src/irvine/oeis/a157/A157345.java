package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A157345 Semiprimes that are the product of two distinct non-Sophie Germain primes.
 * @author Gregory Morse
 */
public class A157345 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return x < y && !Predicates.SOPHIE_GERMAIN.is(p) && !Predicates.SOPHIE_GERMAIN.is(q);
  }
}
