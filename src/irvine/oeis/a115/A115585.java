package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A115585 Semiprimes with a semiprime sum of factors.
 * @author Gregory Morse
 */
public class A115585 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return Predicates.SEMIPRIME.is(p.add(q));
  }
}
