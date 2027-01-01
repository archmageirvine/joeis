package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000796;

/**
 * A089024 1's separated by d(n) 0's, where d(n) = n-th digit of decimal expansion of Pi.
 * @author Gregory Morse
 */
public class A089024 extends Sequence1 {

  private final A000796 mPi = new A000796();
  private int mZeros;

  @Override
  public Z next() {
    if (mZeros == 0) {
      mZeros = mPi.next().intValue();
      return Z.ONE;
    }
    --mZeros;
    return Z.ZERO;
  }
}
