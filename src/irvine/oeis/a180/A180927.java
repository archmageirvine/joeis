package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A180927 Largest n-digit number that is divisible by exactly 3 primes (counted with multiplicity).
 * @author Gregory Morse
 */
public class A180927 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    Z k = Z.TEN.pow(++mN).subtract(1);
    while (Functions.BIG_OMEGA.i(k) != 3) {
      k = k.subtract(1);
    }
    return k;
  }
}
