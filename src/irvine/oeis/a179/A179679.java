package irvine.oeis.a179;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A179679 Smaller of each pair of consecutive primes which sum to a practical number.
 * @author Gregory Morse
 */
public class A179679 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private Z mP = mPrimes.next();

  @Override
  public Z next() {
    while (true) {
      final Z p = mP;
      mP = mPrimes.next();
      if (Predicates.PRACTICAL.is(p.add(mP))) {
        return p;
      }
    }
  }
}
