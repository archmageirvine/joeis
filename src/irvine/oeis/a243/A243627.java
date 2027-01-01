package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.a005.A005117;

/**
 * A243627 Primes which are the sum of two consecutive squarefree numbers.
 * @author Gregory Morse
 */
public class A243627 extends A005117 {

  private Z mPrev = super.next();

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrev;
      mPrev = super.next();
      final Z sum = p.add(mPrev);
      if (sum.isProbablePrime()) {
        return sum;
      }
    }
  }
}
