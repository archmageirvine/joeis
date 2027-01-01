package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A164519 Primes p such that p+2 is the square of a product of 3 distinct primes.
 * @author Gregory Morse
 */
public class A164519 extends Sequence1 {

  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      mN += 2;
      if (Functions.OMEGA.i(mN) == 3 && Predicates.SQUARE_FREE.is(mN)) {
        final Z p = Z.valueOf(mN).square().subtract(2);
        if (p.isProbablePrime()) {
          return p;
        }
      }
    }
  }
}
