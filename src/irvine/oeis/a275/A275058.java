package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A275058 Primes p for which floor(p/10) is a perfect square.
 * @author Gregory Morse
 */
public class A275058 extends Sequence1 {

  private Z mRoot = Z.ZERO;
  private int mDigit = 9;

  @Override
  public Z next() {
    while (true) {
      if (mDigit == 9) {
        mRoot = mRoot.add(1);
        mDigit = 1;
      } else {
        mDigit += 2;
      }
      final Z p = mRoot.square().multiply(10).add(mDigit);
      if (p.isProbablePrime()) {
        return p;
      }
    }
  }
}
