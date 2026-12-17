package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A089784 A nonsense sequence.
 * @author Gregory Morse
 */
public class A089784 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private long mTens;
  private int mUnits = 9;

  @Override
  public Z next() {
    if (mUnits == 9) {
      mTens = 10 * mPrimes.next().subtract(10).abs().mod(10);
      mUnits = 1;
    } else {
      mUnits += mUnits == 3 ? 4 : 2;
    }
    return Z.valueOf(mTens + mUnits);
  }
}
