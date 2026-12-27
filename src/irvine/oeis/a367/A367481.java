package irvine.oeis.a367;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A367481 Primitive practical numbers of the form 2 * 3^i * prime(k).
 * @author Gregory Morse
 */
public class A367481 extends Sequence1 {

  private final Sequence mPrimes = new A000040().skip(2);
  private Z mPower = Z.THREE;

  @Override
  public Z next() {
    final Z twiceP = mPrimes.next().multiply2();
    while (mPower.multiply(9).compareTo(twiceP) <= 0) {
      mPower = mPower.multiply(3);
    }
    return twiceP.multiply(mPower);
  }
}
