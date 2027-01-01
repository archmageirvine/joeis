package irvine.oeis.a187;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A187400 Semiprimes with a semiprime average of the two factors.
 * @author Gregory Morse
 */
public class A187400 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return p.isOdd() && Predicates.SEMIPRIME.is(p.add(q).divide2());
  }
}
