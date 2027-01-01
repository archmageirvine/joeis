package irvine.oeis.a231;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A231099 Primes expressible as phi(sigma(n)) + sigma(phi(n)), in order of their occurrence.
 * @author Gregory Morse
 */
public class A231099 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final long phi = Functions.PHI.l(++mN);
      // For n > 1, phi(sigma(n)) is even, so sigma(phi(n)) must be odd.
      if (Predicates.SQUARE.is(phi) || ((phi & 1) == 0 && Predicates.SQUARE.is(phi / 2))) {
        final Z v = Functions.PHI.z(Functions.SIGMA1.z(mN)).add(Functions.SIGMA1.z(phi));
        if (v.isProbablePrime()) {
          return v;
        }
      }
    }
  }
}
