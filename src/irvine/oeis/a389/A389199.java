package irvine.oeis.a389;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A389199 Numbers whose sum of squarefree divisors (A048250) is congruent to 2 modulo 4.
 * @author Gregory Morse
 */
public class A389199 extends Sequence1 {

  private Z mN = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final Z odd = mN.shiftRight(mN.getLowestSetBit());
      if (odd.mod(4) == 1 && !odd.isOne()) {
        final Z[] primes = Jaguar.factor(odd).toZArray();
        if (primes.length == 1 && primes[0].mod(4) == 1) {
          return mN;
        }
      }
    }
  }
}
