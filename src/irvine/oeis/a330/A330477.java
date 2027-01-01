package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A330477 Semiprimes (A001358) p*q such that p*q+p+q is also a semiprime.
 * @author Gregory Morse
 */
public class A330477 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return Predicates.SEMIPRIME.is(n.add(p).add(q));
  }
}
