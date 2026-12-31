package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A403611 allocated for Buyun Shentu.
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

