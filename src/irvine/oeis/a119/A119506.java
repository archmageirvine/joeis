package irvine.oeis.a119;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001113;

/**
 * A119506 The e-th digit of e where the digit value of 0 is interpreted as decimal 10.
 * @author Gregory Morse
 */
public class A119506 extends Sequence1 {

  private final A001113 mE = new A001113();
  private final Z[] mDigits = new Z[10];
  private int mN = 0;

  @Override
  public Z next() {
    if (mN == 0) {
      for (int k = 0; k < mDigits.length; ++k) {
        mDigits[k] = mE.next();
      }
    }
    final Z d = mN < mDigits.length ? mDigits[mN++] : mE.next();
    return mDigits[(d.intValue() + 9) % 10];
  }
}
