package irvine.oeis.a108;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A108610 Semiprimes with prime sum of decimal digits and prime sum of prime factors.
 * @author Gregory Morse
 */
public class A108610 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return Predicates.PRIME.is(Functions.DIGIT_SUM.l(n)) && p.add(q).isProbablePrime();
  }
}
