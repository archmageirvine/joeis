package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;

/**
 * A104842 Position of the first sequence of n subsequent digits of Pi which form a prime.
 * @author Gregory Morse
 */
public class A104842 extends Sequence1 {

  private final DirectSequence mPi = DirectSequence.create(1, new A000796());
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final Z modulus = Z.TEN.pow(mN);
    Z t = Z.ZERO;
    for (int k = 1; ; ++k) {
      t = t.multiply(10).add(mPi.a(k)).mod(modulus);
      if (k >= mN && t.isProbablePrime()) {
        return Z.valueOf(k - mN + 1);
      }
    }
  }
}
