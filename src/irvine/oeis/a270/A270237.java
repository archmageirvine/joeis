package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A270237 Primes which are the decimal concatenation of 1, a prime, and 1.
 * @author Gregory Morse
 */
public class A270237 extends Sequence1 {

  private Z mP = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      mP = Functions.NEXT_PRIME.z(mP);
      final Z t = new Z('1' + mP.toString() + '1');
      if (t.isProbablePrime()) {
        return t;
      }
    }
  }
}
