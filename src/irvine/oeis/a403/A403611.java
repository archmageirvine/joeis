package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A403611 Binary sequence starting with a(0)..a(3) = 0, 1, 0, 1. For k = 3, 4, 5, ..., append a copy of the first k terms of the sequence, with the last bit of the copy complemented if a(k) = 1.
 * @author Sean A. Irvine
 */
public class A403611 extends Sequence0 {

  private final LongDynamicBooleanArray mA = new LongDynamicBooleanArray();
  private long mN = 3;
  private long mM = -1;
  private long mK = 1;
  {
    mA.set(1);
    mA.set(3);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mK;
      for (long j = 0; j < mK; ++j) {
        ++mN;
        if (mA.isSet(j)) {
          mA.set(mN);
        }
      }
      ++mN;
      if (mA.isSet(mK) ^ mA.isSet(mK - 1)) {
        mA.set(mN);
      }
    }
    return mA.isSet(mM) ? Z.ONE : Z.ZERO;
  }
}

