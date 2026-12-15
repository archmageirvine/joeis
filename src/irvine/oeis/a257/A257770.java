package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.BelgianNumbers;

/**
 * A257770
 * @author Gregory Morse
 */
public class A257770 extends Sequence0 {

  private long mN = 0;
  private int mMask = 0;

  @Override
  public Z next() {
    if (mMask == 0) {
      mMask = BelgianNumbers.starts(mN++);
    }
    final int k = Integer.numberOfTrailingZeros(mMask);
    mMask &= mMask - 1;
    return Z.valueOf(k);
  }
}
