package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A180922 Smallest n-digit number that is divisible by exactly 3 primes (counted with multiplicity).
 * @author Gregory Morse
 */
public class A180922 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    Z k = Z.TEN.pow(mN++);
    while (Functions.BIG_OMEGA.i(k) != 3) {
      k = k.add(1);
    }
    return k;
  }
}
