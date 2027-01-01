package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A110482 Primes p such that 5*p - 6 is square.
 * @author Gregory Morse
 */
public class A110482 extends Sequence1 {

  private Z mRoot = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mRoot = mRoot.add(1);
      final Z t = mRoot.square().add(6);
      if (t.mod(5) == 0 && t.divide(5).isProbablePrime()) {
        return t.divide(5);
      }
    }
  }
}
