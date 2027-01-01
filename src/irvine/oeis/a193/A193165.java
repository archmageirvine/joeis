package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A193165 Semiprimes m = p*q such that p-1 and q-1 are semiprimes.
 * @author Gregory Morse
 */
public class A193165 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return Predicates.SEMIPRIME.is(p.subtract(1)) && Predicates.SEMIPRIME.is(q.subtract(1));
  }
}
