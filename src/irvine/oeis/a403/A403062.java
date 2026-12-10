package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A403062 Lesser of consecutive primes whose sum is of the form k^2 + 1.
 * @author Sean A. Irvine
 */
public class A403062 extends A000040 {

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      final Z q = mPrime.nextPrime(p);
      if (Predicates.SQUARE.is(p.add(q).subtract(1))) {
        return p;
      }
    }
  }
}
