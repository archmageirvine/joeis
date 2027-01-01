package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A191912 Semiprimes p*q such that the concatenation p||q or q||p is again a semiprime.
 * @author Gregory Morse
 */
public class A191912 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return Predicates.SEMIPRIME.is(new Z(p.toString() + q)) || Predicates.SEMIPRIME.is(new Z(q.toString() + p));
  }
}
