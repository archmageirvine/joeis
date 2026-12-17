package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A401154 Binary sequence starting with a(0) = 0. For k = 1, 2, 3, ..., append a copy of the first k terms of the sequence with the last bit of the copy complemented.
 * @author Sean A. Irvine
 */
public class A401154 extends Sequence0 {

  private final LongDynamicBooleanArray mA = new LongDynamicBooleanArray();
  private long mN = -1;
  private long mM = -1;
  private long mK = 1;

  @Override
  public Z next() {
    if (mN == -1) {
      mN = 0;
      return Z.ZERO;
    }
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    if (mM == mN) {
      if (!mA.isSet(mM)) {
        mA.set(mK);
      }
    } else {
      if (mA.isSet(mM)) {
        mA.set(mK);
      }
    }
    return mA.isSet(mK++) ? Z.ONE : Z.ZERO;
  }
}

